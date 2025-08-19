package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("profile_record_header_settings")
/* loaded from: classes.dex */
public final class ProfileRecordHeaderSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileRecordHeaderSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.ProfileRecordHeaderSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "t=1";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("profile_record_header_settings", "t=1");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.ProfileRecordHeaderSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
    });
}
