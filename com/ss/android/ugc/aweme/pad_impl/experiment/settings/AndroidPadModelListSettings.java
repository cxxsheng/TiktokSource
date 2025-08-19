package com.ss.android.ugc.aweme.pad_impl.experiment.settings;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("android_pad_model_white_list")
/* loaded from: classes.dex */
public final class AndroidPadModelListSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AndroidPadModelListSettings$isPad$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_impl.experiment.settings.AndroidPadModelListSettings$isPad$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = AndroidPadModelListSettings.LIZ;
                zLIZ = c385001UvLJ.LIZ("android_pad_model_white_list", "com/ss/android/ugc/aweme/pad_impl/experiment/settings/AndroidPadModelListSettings", "ExpGroup1", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ex.set1.AndroidPadModelListSettings$isPad$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
