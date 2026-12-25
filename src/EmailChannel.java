public class EmailChannel implements NotificationChannel {
    private static final String MISSING_EMAIL_FORMAT = "%s, %s - ошибка доставки из-за отсутствующего адреса.";
    public static final String CHANNEL_ID = "Email";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String email = user.getEmail();

        if (email == null || email.isBlank()) {
            String errorMessage = String.format(MISSING_EMAIL_FORMAT, user.getName(), CHANNEL_ID);
            throw new NotificationDeliveryException(errorMessage);
        }

        String formattedMessage = String.format(
                ChannelConstants.DELIVERY_FORMAT,
                user.getName(),
                CHANNEL_ID,
                email,
                message);
        System.out.println(formattedMessage);
    }
}
