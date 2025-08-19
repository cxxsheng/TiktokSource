package com.bytedance.common.utility.device;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public final class SystemPropertiesUtils {
    public static volatile boolean hasProxy = true;
    public static SystemPropertiesProxy proxy = new SystemPropertiesProxy();

    public static String getSystemProperty(String str) {
        if (hasProxy) {
            try {
                return proxy.get(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.dev.SystemPropertiesUtils", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                return CmdSystemProperties.getSystemProperty(str);
            }
        }
        return CmdSystemProperties.getSystemProperty(str);
    }
}
