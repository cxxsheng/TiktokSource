package com.bytedance.ies.ad.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_ad_params_intercept_enable")
/* loaded from: classes.dex */
public final class SearchAdParamsInterceptEnable {
    public static final SearchAdParamsInterceptEnable LIZ = new SearchAdParamsInterceptEnable();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchAdParamsInterceptEnable$isEnable$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ad.settings.SearchAdParamsInterceptEnable$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue(SearchAdParamsInterceptEnable.class));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.ad.set1.SearchAdParamsInterceptEnable$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
