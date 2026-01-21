package jsp.airline.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import jsp.airline.entity.ModeOfTransaction;
import jsp.airline.entity.Payment;
import jsp.airline.entity.PaymentStatus;
import jsp.airline.exception.NoRecordAvailableException;
import jsp.airline.repository.PaymentRepository;

@Repository

public class PaymentDao {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	public Payment recordPayment(Payment payment)
	{
		return paymentRepository.save(payment);
	}
	public Optional<Payment> getPaymentById(Integer id)
	{
		return paymentRepository.findById(id);
	}
	public List<Payment> getAllPAyment()
	{
		List<Payment> payments=paymentRepository.findAll();
		if(payments.isEmpty())
		{
			throw new NoRecordAvailableException("No record in the database");
		}
		else
		{
			return payments;
		}
	}
	
	public List<Payment> getPaymentByStatus(PaymentStatus status)
	{
		List<Payment> payments=paymentRepository.findByStatus(status);
		if(!payments.isEmpty())
		{
			return payments;
		}
		else
		{
			throw new NoRecordAvailableException("No Payments available with status : "+status);
		}
	}
	
	public List<Payment> getPaymentByModeOfTransaction(ModeOfTransaction mode)
	{
		List<Payment> payments=paymentRepository.findByModeOfTransaction(mode);
		if(!payments.isEmpty())
		{
			return payments;
		}
		else
		{
			throw new NoRecordAvailableException("No Payments available with mode of transcation : "+mode);
		}
	}
	
	public List<Payment> getPaymentByBooking(Integer id)
	{
		List<Payment> payments=paymentRepository.findByBooking(id);
		if(!payments.isEmpty())
		{
			return payments;
		}
		else
		{
			throw new NoRecordAvailableException("No Payments available for thsi booking ");
		}
	}
	
	public Payment updatePaymentStatus(Integer id,PaymentStatus status)
	{
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isEmpty())
		{
			throw new NoRecordAvailableException("No record in db");
		}
		Payment payment=opt.get();
		payment.setStatus(status);
		return paymentRepository.save(payment);
	}
	
	public List<Payment> getPaymentGreaterThan(Double amount)
	{
		List<Payment> payment=paymentRepository.findByAmountGreaterThan(amount);
		if(payment.isEmpty())
		{
			throw new NoRecordAvailableException("No record in db");
		}
		else
		{
			return payment;
		}
	}
	
	public Page<Payment> getPaymentsByPaginationAndSorting(int pn,int ps,String field)
	{
		Page<Payment> payments=paymentRepository.findAll(PageRequest.of(pn, ps, Sort.by(field).ascending()));
		if(!payments.isEmpty())
		{
			return payments;
		}
		else
		{
			throw new NoRecordAvailableException("No record in db");
		}
	}
}
