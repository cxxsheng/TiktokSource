package com.ss.android.ugc.aweme.ml.video.player.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("homepage_mediumvideo_innner_add_time_show")
/* loaded from: classes.dex */
public final class MLPlayerPublishTimeShowConfigExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MLPlayerPublishTimeShowConfigExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ml.video.player.experiment.MLPlayerPublishTimeShowConfigExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            Lazy lazy = MLPlayerPublishTimeShowConfigExp.LIZ;
            int iIntValue = 0;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_innner_add_time_show", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.pl.ex.MLPlayerPublishTimeShowConfigExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Lazy lazy2 = MLPlayerPublishTimeShowConfigExp.LIZ;
            }
            return Integer.valueOf(iIntValue);
        }
    });
}
