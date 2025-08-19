package com.ss.android.ugc.aweme.experiment;

import X.C1249440iVf;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("launch_cost_opt_ab")
/* loaded from: classes.dex */
public final class LaunchCostOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LaunchCostOptAB$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchCostOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            if (Intrinsics.areEqual("qtp", AppContextManager.INSTANCE.getChannel())) {
                return 7;
            }
            if (C1249440iVf.LIZJ()) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("launch_cost_opt_ab_repo", 1).getInt("config", 0));
            }
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("launch_cost_opt_ab_repo", 1).getInt("config", 0));
        }
    });

    @JvmStatic
    public static final boolean LIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("launch_cost_opt_ab_repo", 1).getBoolean(key, z);
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.lau16", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }
}
