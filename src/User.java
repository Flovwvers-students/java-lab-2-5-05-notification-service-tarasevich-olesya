import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class User {
    private final String id;
    private final String name;
    private final String email;
    private final String phoneNumber;
    private final Set<String> enabledChannels;

    public User(String id, String name, String email, String phoneNumber, Set<String> enabledChannels) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;

        if (enabledChannels == null) {
            this.enabledChannels = Collections.emptySet();
        } else {
            this.enabledChannels = Collections.unmodifiableSet(new HashSet<>(enabledChannels));
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public boolean isNotificationEnabled(String channelId) {
        if (channelId == null) {
            return false;
        }

        return enabledChannels.contains(channelId);
    }
}