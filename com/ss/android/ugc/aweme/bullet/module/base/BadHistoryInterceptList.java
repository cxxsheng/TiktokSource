package com.ss.android.ugc.aweme.bullet.module.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("bad_history_intercept_list")
/* loaded from: classes.dex */
public final class BadHistoryInterceptList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BadHistoryInterceptList$list$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.bullet.module.base.BadHistoryInterceptList$list$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            Object obj = null;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = BadHistoryInterceptList.LIZ;
                objCreateFailure = (String[]) settingsManager.getValueSafely("bad_history_intercept_list", String[].class, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.mod.ba.BadHistoryInterceptList$list$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                obj = objCreateFailure;
            } else {
                Lazy lazy2 = BadHistoryInterceptList.LIZ;
            }
            return (String[]) obj;
        }
    });
}
