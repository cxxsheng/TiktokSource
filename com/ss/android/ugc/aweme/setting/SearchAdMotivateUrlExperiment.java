package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("aweme_lite_search_ad_new_incentive_page_url")
/* loaded from: classes.dex */
public final class SearchAdMotivateUrlExperiment {
    public static final SearchAdMotivateUrlExperiment INSTANCE = new SearchAdMotivateUrlExperiment();

    @Group(isDefault = true)
    public static final String DEFAULT = "";
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((SearchAdMotivateUrlExperiment$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.SearchAdMotivateUrlExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = "";
            try {
                objCreateFailure = ABManager.getInstance().getStringValue(true, "aweme_lite_search_ad_new_incentive_page_url", 31744, "");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.SearchAdMotivateUrlExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                obj = objCreateFailure;
            }
            return (String) obj;
        }
    });

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getValue() {
        return (String) value$delegate.getValue();
    }
}
