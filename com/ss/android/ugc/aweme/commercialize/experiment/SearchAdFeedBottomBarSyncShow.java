package com.ss.android.ugc.aweme.commercialize.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_ad_feed_bar_sync_show")
/* loaded from: classes.dex */
public final class SearchAdFeedBottomBarSyncShow {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAdFeedBottomBarSyncShow$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.experiment.SearchAdFeedBottomBarSyncShow$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_feed_bar_sync_show", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ex.SearchAdFeedBottomBarSyncShow$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = SearchAdFeedBottomBarSyncShow.LIZ;
                objCreateFailure = Boolean.FALSE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
