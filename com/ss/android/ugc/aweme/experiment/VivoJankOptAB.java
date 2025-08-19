package com.ss.android.ugc.aweme.experiment;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("vivo_jank_opt_v2")
/* loaded from: classes.dex */
public final class VivoJankOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VivoJankOptAB$experimentValue$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.VivoJankOptAB$experimentValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
                Lazy lazy = VivoJankOptAB.LIZ;
                objCreateFailure = Integer.valueOf(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("VivoJankOptAB", 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.VivoJankOptAB$experimentValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy2 = VivoJankOptAB.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });
}
