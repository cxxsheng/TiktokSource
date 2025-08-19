package com.ss.android.ugc.aweme.experiment;

import X.C356901Ka;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("launch_ab_call_opt_ab")
/* loaded from: classes.dex */
public final class LaunchABCallOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<C356901Ka>() { // from class: com.ss.android.ugc.aweme.experiment.LaunchABCallOpt$cacheValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C356901Ka invoke() {
            String string;
            String string2;
            try {
                boolean z = true;
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("launch_ab_call_opt_repo", 1);
                boolean z2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("enable", false);
                String string3 = null;
                if (!z2) {
                    string = null;
                    string2 = null;
                } else {
                    string3 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("scalpel_config", "");
                    string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("applist_config", "");
                    string2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString("readphone_config", "");
                    z = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("readcalendar_config", true);
                }
                return new C356901Ka(z2, string3, string, string2, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.LaunchABCallOpt$cacheValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return new C356901Ka(false, null, null, null, true);
            }
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        return ((C356901Ka) LIZ.getValue()).LIZ;
    }
}
