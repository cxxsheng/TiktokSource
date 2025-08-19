package com.ss.android.ugc.aweme.live_ad.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_search_live_ad_pre_pull_stream")
/* loaded from: classes.dex */
public final class SearchLiveAdPrePullStreamOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLiveAdPrePullStreamOptAB$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.live_ad.ab.SearchLiveAdPrePullStreamOptAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_search_live_ad_pre_pull_stream", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ab.SearchLiveAdPrePullStreamOptAB$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
