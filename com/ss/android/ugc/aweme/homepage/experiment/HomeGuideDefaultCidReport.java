package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("home_guide_default_cid_report")
/* loaded from: classes.dex */
public final class HomeGuideDefaultCidReport {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomeGuideDefaultCidReport$mEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            try {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "home_guide_default_cid_report", 31744, false));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.HomeGuideDefaultCidReport$mEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                Lazy lazy = HomeGuideDefaultCidReport.LIZ;
                return Boolean.FALSE;
            }
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
