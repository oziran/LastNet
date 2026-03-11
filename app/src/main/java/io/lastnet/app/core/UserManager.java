package io.lastnet.app.core;

import android.content.Context;
import android.content.SharedPreferences;

import java.security.SecureRandom;

public class UserManager {

    private static final String PREF_NAME = "lastnet_prefs";
    private static final String KEY_USER_ID = "user_id";

    public static String getUserId(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        String userId = prefs.getString(KEY_USER_ID, null);

        if (userId == null) {
            userId = generateUserId();

            prefs.edit()
                    .putString(KEY_USER_ID, userId)
                    .apply();
        }

        return userId;
    }

    private static String generateUserId() {

        SecureRandom random = new SecureRandom();
        int value = random.nextInt();

        String hex = Integer.toHexString(value).toUpperCase();

        if (hex.length() > 8) {
            hex = hex.substring(0,8);
        }

        return "LN-" + hex;
    }
}