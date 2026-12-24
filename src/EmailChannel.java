public class EmailChannel implements NotificationChannel {
    public static final String CHANNEL_ID = "Email";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new NotificationDeliveryException(String.format(
                    "%s, %s - ошибка доставки из-за отсутствующего адреса.",
                    user.getName(),
                    CHANNEL_ID));
        }

        System.out.println(String.format(
                "%s, %s - доставлено на %s:\n%s",
                user.getName(),
                CHANNEL_ID,
                user.getEmail(),
                message));
    }
}