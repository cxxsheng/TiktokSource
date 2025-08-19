package com.ss.android.ugc.aweme.commercialize.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("lynx_topview_timeout_ms")
/* loaded from: classes.dex */
public final class TopViewLynxTimeoutSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TopViewLynxTimeoutSettings$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.commercialize.settings.TopViewLynxTimeoutSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Long.valueOf(SettingsManager.getInstance().getLongValue("lynx_topview_timeout_ms", 500L));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set1.TopViewLynxTimeoutSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = TopViewLynxTimeoutSettings.LIZ;
                objCreateFailure = 500L;
            }
            return (Long) objCreateFailure;
        }
    });
}
