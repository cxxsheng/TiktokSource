package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("setting_illegal_report_title")
/* loaded from: classes.dex */
public final class IllegalReportTitleSetting {

    @Group("default")
    public static final String DEFAULT = "抖音安全与举报专线";
    public static final IllegalReportTitleSetting INSTANCE = new IllegalReportTitleSetting();
    public static final Lazy title$delegate = LazyKt__LazyJVMKt.lazy((IllegalReportTitleSetting$title$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.IllegalReportTitleSetting$title$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = IllegalReportTitleSetting.DEFAULT;
            try {
                stringValue = SettingsManager.getInstance().getStringValue("setting_illegal_report_title", IllegalReportTitleSetting.DEFAULT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.IllegalReportTitleSetting$title$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });

    public final String getTitle() {
        return (String) title$delegate.getValue();
    }
}
