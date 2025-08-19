package com.bytedance.unbridge;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.utils.LogUtil;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes35.dex */
public class c {
    public static Object a(Method method, Object obj, List<Object> list) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, list.toArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.unbridge.c", "a", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("callMethod", e);
            return null;
        }
    }
}
