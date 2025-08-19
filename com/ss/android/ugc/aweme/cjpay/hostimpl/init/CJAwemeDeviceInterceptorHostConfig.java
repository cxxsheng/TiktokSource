package com.ss.android.ugc.aweme.cjpay.hostimpl.init;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.config.AppConfig;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class CJAwemeDeviceInterceptorHostConfig {
    public static final CJAwemeDeviceInterceptorHostConfig LIZ = new CJAwemeDeviceInterceptorHostConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(403));

    public final boolean LIZ(String str) {
        boolean z = false;
        try {
            String host = new URL(str).getHost();
            if (host == null) {
                return false;
            }
            List<String> listLIZJ = ((AppConfig) LIZIZ.getValue()).LIZJ(host);
            if (listLIZJ == null || ((CopyOnWriteArrayList) listLIZJ).isEmpty()) {
                z = true;
            }
            return !z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.ini.cja", "all", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }
}
