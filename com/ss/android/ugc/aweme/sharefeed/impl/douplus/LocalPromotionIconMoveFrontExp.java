package com.ss.android.ugc.aweme.sharefeed.impl.douplus;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("local_promotion_icon_move_front")
/* loaded from: classes.dex */
public final class LocalPromotionIconMoveFrontExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LocalPromotionIconMoveFrontExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.sharefeed.impl.douplus.LocalPromotionIconMoveFrontExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "local_promotion_icon_move_front", 31744, -1));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha27.im.dou1.LocalPromotionIconMoveFrontExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = -1;
            }
            return (Integer) objCreateFailure;
        }
    });
}
