package com.ss.android.ugc.aweme.app.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_request_cache_optim")
/* loaded from: classes.dex */
public final class FeedRequestCacheOptimExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedRequestCacheOptimExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.app.experiment.FeedRequestCacheOptimExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "feed_request_cache_optim", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ex.FeedRequestCacheOptimExperiment$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
