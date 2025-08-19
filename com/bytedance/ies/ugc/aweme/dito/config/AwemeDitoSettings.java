package com.bytedance.ies.ugc.aweme.dito.config;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("aweme_dito_settings")
/* loaded from: classes.dex */
public final class AwemeDitoSettings {

    @Group(isDefault = true, value = "default group")
    public static final AwemeDitoSetting LIZ = new AwemeDitoSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AwemeDitoSettings$fixDitoStickSpaceView$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings$fixDitoStickSpaceView$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(AwemeDitoSettings.LIZ().getDitoFixStickSpaceView());
        }
    });

    public static AwemeDitoSetting LIZ() {
        C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
        AwemeDitoSetting awemeDitoSetting = LIZ;
        AwemeDitoSetting awemeDitoSetting2 = (AwemeDitoSetting) c385001UvLJ.LJII("aweme_dito_settings", "com/bytedance/ies/ugc/aweme/dito/config/AwemeDitoSettings", AwemeDitoSetting.class, awemeDitoSetting, "ExpGroup1");
        if (awemeDitoSetting2 != null) {
            return awemeDitoSetting2;
        }
        return awemeDitoSetting;
    }
}
