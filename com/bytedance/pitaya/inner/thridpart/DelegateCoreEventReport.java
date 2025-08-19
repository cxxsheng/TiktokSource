package com.bytedance.pitaya.inner.thridpart;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.bean.PTYErrorCode;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DelegateCoreEventReport implements ReflectionCall {
    public static final DelegateCoreEventReport INSTANCE = new DelegateCoreEventReport();
    public static String appVer = "No Version";
    public static Method method;

    static {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getDeclaredMethod("onEventV3", String.class, JSONObject.class);
            method = declaredMethod;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pit.inn1.thridpart.DelegateCoreEventReport", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void notReadyCall$pitayacore_release(String aid, String businessName) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Method method2 = method;
        if (method2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{"pitaya22_task", new JSONObject().put("app_ver", appVer).put("sdk_ver", "2.13.0").put("sdk_build_ver", "2.13.62-kt2").put("nm", businessName).put("call", "api").put("aid", aid).put("rst", PTYErrorCode.PITAYA_IMPL_NOT_READY.getCode())});
        }
    }
}
