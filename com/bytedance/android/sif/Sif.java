package com.bytedance.android.sif;

import X.InterfaceC1542420q8D;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class Sif {
    public static final Lazy<Sif> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(79));
    public final InterfaceC1542420q8D LIZ;

    public Sif() {
        InterfaceC1542420q8D interfaceC1542420q8D;
        SifLogger.d("sif", "createSifService");
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.sif.SifService");
            SifLogger.d("sif", "Class com.bytedance.android.sif.SifService is not null");
            try {
                Constructor declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.sif.ISifService");
                interfaceC1542420q8D = (InterfaceC1542420q8D) objNewInstance;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sif.Sif", "createSifService", "java/lang/Throwable", ProfileManager.VERSION);
                SifLogger.e("sif", "getSifService instance failed", th);
                interfaceC1542420q8D = null;
                this.LIZ = interfaceC1542420q8D;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sif.Sif", "createSifService", "java/lang/Throwable", ProfileManager.VERSION);
            SifLogger.e("sif", "getSifService class for name failed", th2);
            interfaceC1542420q8D = null;
            this.LIZ = interfaceC1542420q8D;
        }
        this.LIZ = interfaceC1542420q8D;
    }
}
