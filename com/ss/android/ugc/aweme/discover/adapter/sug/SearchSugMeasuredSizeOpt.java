package com.ss.android.ugc.aweme.discover.adapter.sug;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_sug_measured_size_opt")
/* loaded from: classes.dex */
public final class SearchSugMeasuredSizeOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchSugMeasuredSizeOpt$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugMeasuredSizeOpt$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean z = false;
            try {
                objCreateFailure = Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_sug_measured_size_opt", 31744, 0));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sug1.SearchSugMeasuredSizeOpt$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Lazy lazy = SearchSugMeasuredSizeOpt.LIZ;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            if (((Number) objCreateFailure).intValue() == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
