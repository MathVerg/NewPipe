package org.schabi.newpipe.util;

import java.util.Calendar;
import java.util.Date;

public class Restriction {

    private static final String defaultUrl = "https://www.youtube.com/watch?v=3xYXUeSmb-Y";

    public static Boolean isPlayingNewVidAllowed() {
        Date currentTime = Calendar.getInstance().getTime();
        Integer hours = currentTime.getHours();
        Boolean allowed = (hours < 21) && (hours < 14 || hours >= 16);
        return allowed;
    }

    public static String maybeAcceptUrl(final String url) {
        if (isPlayingNewVidAllowed()) {
            return url;
        }
        else {
            return defaultUrl;
        }
    }
}
