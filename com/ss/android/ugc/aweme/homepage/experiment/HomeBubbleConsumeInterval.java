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

@ABKey("homepage_bubble_consume_interval")
/* loaded from: classes.dex */
public final class HomeBubbleConsumeInterval {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HomeBubbleConsumeInterval$mValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            try {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_bubble_consume_interval", 31744, 30));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.HomeBubbleConsumeInterval$mValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                Lazy lazy = HomeBubbleConsumeInterval.LIZ;
                return 30;
            }
        }
    });
}
