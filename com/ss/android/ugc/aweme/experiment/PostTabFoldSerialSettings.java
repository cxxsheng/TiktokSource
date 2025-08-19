package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("post_serial_fold_settings")
/* loaded from: classes.dex */
public final class PostTabFoldSerialSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PostTabFoldSerialSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.PostTabFoldSerialSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                if (SettingsManager.getInstance().getIntValue("post_serial_fold_settings", 0) != 0) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.PostTabFoldSerialSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
