package com.ss.android.ugc.aweme.search.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("sug_coupon_banner")
/* loaded from: classes.dex */
public final class SearchSugBannerSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchSugBannerSettings$url$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.search.utils.SearchSugBannerSettings$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            Object obj = "aweme://lynxview/?channel=fe_lync_ecom_search_marketing&bundle=middle_coupon_banner%2Ftemplate.js";
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("sug_coupon_banner", "aweme://lynxview/?channel=fe_lync_ecom_search_marketing&bundle=middle_coupon_banner%2Ftemplate.js");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.SearchSugBannerSettings$url$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                obj = objCreateFailure;
            } else {
                Lazy lazy = SearchSugBannerSettings.LIZ;
            }
            return (String) obj;
        }
    });
}
