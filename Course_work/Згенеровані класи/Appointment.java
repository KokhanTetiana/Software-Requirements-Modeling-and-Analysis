public class Appointment {
	private int _appointmentID;
	private Date _dateTime;
	private AppointmentStatus _status;
	private int _patientID;
	private int _staffID;
	private ServiceType _serviceType;
	public Patient _unnamed_Patient_;
	public MedicalStaff _unnamed_MedicalStaff_;
	public Service _unnamed_Service_;
	public Schedule _unnamed_Schedule_;
	public Reminder _unnamed_Reminder_;
	public Notification _unnamed_Notification_;

	public void confirm() {
		throw new UnsupportedOperationException();
	}

	public void cancel() {
		throw new UnsupportedOperationException();
	}

	public void complete() {
		throw new UnsupportedOperationException();
	}
}