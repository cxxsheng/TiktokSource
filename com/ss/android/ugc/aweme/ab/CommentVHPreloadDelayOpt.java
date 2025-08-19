package com.ss.android.ugc.aweme.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("comment_vh_preload_delay_opt")
/* loaded from: classes.dex */
public final class CommentVHPreloadDelayOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommentVHPreloadDelayOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.CommentVHPreloadDelayOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "comment_vh_preload_delay_opt", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.CommentVHPreloadDelayOpt$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = CommentVHPreloadDelayOpt.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            return (Integer) objCreateFailure;
        }
    });
}
