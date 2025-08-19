package com.ss.android.socialbase.appdownloader.constants;

import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class Constants {
    public static final String AUTO_INSTALL_WITH_NOTIFICATION = "auto_install_with_notification";
    public static final String DEFAULT_USER_AGENT;

    public interface AhConstants {
    }

    public interface NotificationAction {
    }

    static {
        StringBuilder sb = new StringBuilder("AppDownloader");
        String str = Build.VERSION.RELEASE;
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(str);
        boolean z3 = !TextUtils.isEmpty(Build.ID);
        if (!"REL".equals(Build.VERSION.CODENAME) || TextUtils.isEmpty(Build.MODEL)) {
            z = false;
        }
        if (z2) {
            sb.append("/");
            sb.append(str);
        }
        sb.append(" (Linux; U; Android");
        if (z2) {
            sb.append(" ");
            sb.append(str);
        }
        if (z || z3) {
            sb.append(";");
            if (z) {
                sb.append(" ");
                sb.append(Build.MODEL);
            }
            if (z3) {
                sb.append(" Build/");
                sb.append(Build.ID);
            }
        }
        sb.append(")");
        DEFAULT_USER_AGENT = sb.toString();
    }
}
