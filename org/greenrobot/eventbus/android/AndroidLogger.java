package org.greenrobot.eventbus.android;

import com.GlobalProxyLancet;
import java.util.logging.Level;
import org.greenrobot.eventbus.Logger;

/* loaded from: classes38.dex */
public class AndroidLogger implements Logger {
    public static final boolean ANDROID_LOG_AVAILABLE;
    public final String tag;

    public static boolean isAndroidLogAvailable() {
        return ANDROID_LOG_AVAILABLE;
    }

    static {
        boolean z = false;
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Log") != null) {
                z = true;
            }
        } catch (ClassNotFoundException unused) {
        }
        ANDROID_LOG_AVAILABLE = z;
    }

    public AndroidLogger(String str) {
        this.tag = str;
    }

    private int mapLevel(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            if (iIntValue < 500) {
                return 2;
            }
            return 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        if (iIntValue < 1000) {
            return 5;
        }
        return 6;
    }

    @Override // org.greenrobot.eventbus.Logger
    public void log(Level level, String str) {
    }

    @Override // org.greenrobot.eventbus.Logger
    public void log(Level level, String str, Throwable th) {
    }
}
