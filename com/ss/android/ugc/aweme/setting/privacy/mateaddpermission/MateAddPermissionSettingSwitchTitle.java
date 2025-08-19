package com.ss.android.ugc.aweme.setting.privacy.mateaddpermission;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("mate_add_permission_setting_switch_title")
/* loaded from: classes.dex */
public final class MateAddPermissionSettingSwitchTitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingSwitchTitle$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("mate_add_permission_setting_switch_title", "谁能加我为朋友");
        }
    });
}
