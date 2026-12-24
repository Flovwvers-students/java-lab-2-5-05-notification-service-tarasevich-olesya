public class SmsChannel implements NotificationChannel {
    public static final String CHANNEL_ID = "SMS";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getPhoneNumber() == null || user.getPhoneNumber().isBlank()) {
            throw new NotificationDeliveryException(String.format(
                    "%s, %s - ошибка доставки из-за отсутствующего номера.",
                    user.getName(),
                    CHANNEL_ID));
        }

        System.out.println(String.format(
                "%s, %s - доставлено на %s:\n%s",
                user.getName(),
                CHANNEL_ID,
                user.getPhoneNumber(),
                message));
    }
}