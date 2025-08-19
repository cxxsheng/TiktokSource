package com.ss.android.ugc.aweme.playkit.common;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ServiceManager {
    public static final Map<String, Object> sCompatServices = new ConcurrentHashMap();

    public static String dump() {
        StringBuilder sb = new StringBuilder("services:{");
        for (String str : sCompatServices.keySet()) {
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(sCompatServices.get(str));
        }
        sb.append("}");
        return sb.toString();
    }

    public static <T> T getCompatService(String str) {
        T t2;
        try {
            Map<String, Object> map = sCompatServices;
            T t3 = (T) map.get(str);
            if (t3 == null) {
                synchronized (ServiceManager.class) {
                    t2 = (T) map.get(str);
                    if (t2 == null) {
                        t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
                        map.put(str, t2);
                    }
                }
                return t2;
            }
            return t3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.playkit.com.ser5", "getCompatService", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
