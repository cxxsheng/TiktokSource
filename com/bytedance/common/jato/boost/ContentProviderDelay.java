package com.bytedance.common.jato.boost;

import android.app.ActivityThreadCompat;
import android.content.pm.ProviderInfo;
import android.os.Process;
import com.bytedance.common.jato.util.EmptyList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* loaded from: classes3.dex */
public class ContentProviderDelay {
    public static boolean executor() {
        if (Process.is64Bit()) {
            try {
                return ActivityThreadCompat.installProviders(ActivityThreadCompat.getProviders());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.ContentProviderDelay", "executor", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean init() {
        if (Process.is64Bit()) {
            try {
                List<ProviderInfo> providers = ActivityThreadCompat.getProviders();
                if (providers == null) {
                    return false;
                }
                return ActivityThreadCompat.setProviders(new EmptyList(providers));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.boo3.ContentProviderDelay", "in", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
