package com.ss.android.ugc.aweme.commercialize.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("starlink_monitor_url")
/* loaded from: classes.dex */
public final class StarlinkMonitorUrl {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((StarlinkMonitorUrl$starLink$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commercialize.abtest.StarlinkMonitorUrl$starLink$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("starlink_monitor_url", "");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.StarlinkMonitorUrl$starLink$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                Lazy lazy = StarlinkMonitorUrl.LIZ;
                return "";
            }
            return str;
        }
    });
}
