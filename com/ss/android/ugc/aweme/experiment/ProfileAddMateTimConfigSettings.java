package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_add_mate_time_config")
/* loaded from: classes.dex */
public final class ProfileAddMateTimConfigSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileAddMateTimConfigSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.ProfileAddMateTimConfigSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("profile_add_mate_time_config", "%x 年%y 月%z 日 你们成为朋友");
        }
    });
}
