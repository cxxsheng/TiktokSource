package com.ss.android.ugc.aweme.pad_impl.fold.settings;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("android_fold_model_white_list")
/* loaded from: classes.dex */
public final class AndroidFoldModelListSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AndroidFoldModelListSettings$isFold$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pad_impl.fold.settings.AndroidFoldModelListSettings$isFold$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = AndroidFoldModelListSettings.LIZ;
                zLIZ = c385001UvLJ.LIZ("android_fold_model_white_list", "com/ss/android/ugc/aweme/pad_impl/fold/settings/AndroidFoldModelListSettings", "ExpGroup1", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.fol1.set1.AndroidFoldModelListSettings$isFold$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}
