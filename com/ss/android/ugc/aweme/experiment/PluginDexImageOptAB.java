package com.ss.android.ugc.aweme.experiment;

import X.C2236201CXn;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("plugin_dex_image_opt_ab_v2")
/* loaded from: classes44.dex */
public final class PluginDexImageOptAB {

    @Group("默认值")
    public static final C2236201CXn LIZ = new C2236201CXn();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(117));

    public static final C2236201CXn LIZ() {
        return (C2236201CXn) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        C2236201CXn c2236201CXn;
        if (Build.VERSION.SDK_INT >= 31) {
            return;
        }
        try {
            ABManager aBManager = ABManager.getInstance();
            c2236201CXn = LIZ;
            C2236201CXn c2236201CXn2 = (C2236201CXn) aBManager.getValueSafely(true, "plugin_dex_image_opt_ab_v2", 31744, C2236201CXn.class, c2236201CXn);
            if (c2236201CXn2 != null) {
                c2236201CXn = c2236201CXn2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.plu28", "u", "java/lang/Throwable", ProfileManager.VERSION);
            c2236201CXn = LIZ;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("plugin_dex_image_config", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("opt_config", c2236201CXn.LIZ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray("opt_plugin_array", c2236201CXn.LIZIZ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray("skip_plugin_array", c2236201CXn.LIZJ());
    }
}
