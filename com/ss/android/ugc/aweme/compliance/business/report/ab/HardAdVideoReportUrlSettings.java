package com.ss.android.ugc.aweme.compliance.business.report.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_hard_ad_new_report_url")
/* loaded from: classes.dex */
public final class HardAdVideoReportUrlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HardAdVideoReportUrlSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.compliance.business.report.ab.HardAdVideoReportUrlSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fad_report%2Freport%2Ftemplate.js&hide_nav_bar=1&should_full_screen=1";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("aweme_hard_ad_new_report_url", "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fad_report%2Freport%2Ftemplate.js&hide_nav_bar=1&should_full_screen=1");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.rep1.ab.HardAdVideoReportUrlSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
