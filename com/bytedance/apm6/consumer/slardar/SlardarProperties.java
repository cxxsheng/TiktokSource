package com.bytedance.apm6.consumer.slardar;

import X.C1284350jPy;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Properties;

/* loaded from: classes3.dex */
public class SlardarProperties {
    public static Properties mProperties;

    public static String getReleaseBuild() {
        return String.valueOf(readKey("release_build"));
    }

    public static void tryLoadPropertiesFromApk() {
        Application application = C1284350jPy.LIZIZ;
        if (mProperties == null) {
            Properties properties = new Properties();
            mProperties = properties;
            try {
                properties.load(application.getApplicationContext().getAssets().open("slardar.properties"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.SlardarProperties", "trlopro10fapk", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static Object readKey(String str) {
        tryLoadPropertiesFromApk();
        Object obj = null;
        try {
            if (!mProperties.containsKey(str)) {
                return null;
            }
            obj = mProperties.get(str);
            return obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.SlardarProperties", "reak", "java/lang/Exception", ProfileManager.VERSION);
            return obj;
        }
    }
}
