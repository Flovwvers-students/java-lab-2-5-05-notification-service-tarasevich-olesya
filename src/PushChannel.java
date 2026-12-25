public class PushChannel implements NotificationChannel {
    public static final String CHANNEL_ID = "Push";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        if (user.getId() == null || user.getId().isBlank()) {
            throw new NotificationDeliveryException(String.format(
                    "%s, %s - ошибка доставки из-за отсутствующего ID.",
                    user.getName(),
                    CHANNEL_ID));
        }

        System.out.println(String.format(
                "%s, %s - доставлено на ID %s:\n%s",
                user.getName(),
                CHANNEL_ID,
                user.getId(),
                message));
    }
}