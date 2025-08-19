package com.ss.android.ugc.aweme.search.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("is_search_lynx_recycled_switch_cache")
/* loaded from: classes.dex */
public final class SearchLynxRecycledSwitchCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchLynxRecycledSwitchCache$ENABLE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.settings.SearchLynxRecycledSwitchCache$ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "is_search_lynx_recycled_switch_cache", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.set1.SearchLynxRecycledSwitchCache$ENABLE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = SearchLynxRecycledSwitchCache.LIZ;
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
