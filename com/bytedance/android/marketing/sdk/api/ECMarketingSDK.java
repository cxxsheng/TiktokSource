package com.bytedance.android.marketing.sdk.api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECMarketingSDK {
    public static final ECMarketingSDK LIZ = new ECMarketingSDK();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(205));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(206));

    public static final IMarketingServiceV2 LIZIZ() {
        return (IMarketingServiceV2) LIZJ.getValue();
    }

    public static final IMarketingService getService() {
        return (IMarketingService) LIZIZ.getValue();
    }

    public static Object LIZ(String str) {
        try {
            try {
                Constructor declaredConstructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(new Object[0]);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.api.ecm12", "cser", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.mar.sd.api.ecm12", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
