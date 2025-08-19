package com.ss.android.ugc.aweme.search.ai.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_ai_feed_pause_entrance_shading_word")
/* loaded from: classes.dex */
public final class SearchAiFeedPauseWordExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAiFeedPauseWordExperiment$eable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.ai.ab.SearchAiFeedPauseWordExperiment$eable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ai_feed_pause_entrance_shading_word", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.ab.SearchAiFeedPauseWordExperiment$eable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = SearchAiFeedPauseWordExperiment.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
