package com.bytedance.tools.kcp.spongepreference.runtime;

import X.InterfaceC21060617Mz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SpongePreferenceManager {
    public static final SpongePreferenceManager LIZ = new SpongePreferenceManager();
    public static InterfaceC21060617Mz LIZIZ = InterfaceC21060617Mz.LIZ;
    public static final Lazy<Unit> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Unit>() { // from class: com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager$reflectiveInit$1
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            SpongePreferenceManager spongePreferenceManager = SpongePreferenceManager.LIZ;
            try {
                Result.m1866constructorimpl(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.tools.kcp.spongepreference.runtime.reflect.__SpongePreferenceFactoryInitializer__").getDeclaredMethod("init", new Class[0]), null, new Object[0]));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.t.kc.spongepreference.ru.SpongePreferenceManager$reflectiveInit$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    });

    @JvmStatic
    public static final InterfaceC21060617Mz getFactory() {
        if (Intrinsics.areEqual(LIZIZ, InterfaceC21060617Mz.LIZ)) {
            Lazy<Unit> lazy = LIZJ;
            if (!lazy.isInitialized()) {
                lazy.getValue();
                return LIZIZ;
            }
        }
        return LIZIZ;
    }
}
