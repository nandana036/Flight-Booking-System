package jsp.airline.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.airline.entity.ModeOfTransaction;
import jsp.airline.entity.Payment;
import jsp.airline.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer>
{
	public List<Payment> findByStatus(PaymentStatus status);
	
	public List<Payment> findByModeOfTransaction(ModeOfTransaction modeOfTransaction);
	
	@Query("SELECT p FROM Payment p WHERE p.booking.id = :id")
	public List<Payment> findByBooking(Integer id);
	
	public List<Payment> findByAmountGreaterThan(Double amount);

}
