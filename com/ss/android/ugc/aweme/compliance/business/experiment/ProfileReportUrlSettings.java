package com.ss.android.ugc.aweme.compliance.business.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_report_url")
/* loaded from: classes.dex */
public final class ProfileReportUrlSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileReportUrlSettings$url$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.compliance.business.experiment.ProfileReportUrlSettings$url$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("profile_report_url", "sslocal://webcast_redirect?entry=user_report");
        }
    });
}
