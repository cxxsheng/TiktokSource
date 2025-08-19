package com.ss.android.ugc.aweme.bizlogic.profileinfo;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_edit_flow_title_suffix")
/* loaded from: classes.dex */
public final class ProfileEditFlowTitleSuffixSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileEditFlowTitleSuffixSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.bizlogic.profileinfo.ProfileEditFlowTitleSuffixSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("profile_edit_flow_title_suffix", "让朋友知道你是谁");
        }
    });
}
