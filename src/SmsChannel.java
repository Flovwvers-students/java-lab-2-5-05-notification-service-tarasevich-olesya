public class SmsChannel implements NotificationChannel {
    private static final String MISSING_PHONE_FORMAT = "%s, %s - ошибка доставки из-за отсутствующего номера.";
    public static final String CHANNEL_ID = "SMS";

    @Override
    public String id() {
        return CHANNEL_ID;
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String phoneNumber = user.getPhoneNumber();

        if (phoneNumber == null || phoneNumber.isBlank()) {
            String errorMessage = String.format(MISSING_PHONE_FORMAT, user.getName(), CHANNEL_ID);
            throw new NotificationDeliveryException(errorMessage);
        }

        String formattedMessage = String.format(
                ChannelConstants.DELIVERY_FORMAT,
                user.getName(),
                CHANNEL_ID,
                phoneNumber,
                message);
        System.out.println(formattedMessage);
    }
}
