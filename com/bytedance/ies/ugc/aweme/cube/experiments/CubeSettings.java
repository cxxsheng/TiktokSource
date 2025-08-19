package com.bytedance.ies.ugc.aweme.cube.experiments;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@SettingsKey("cube_settings")
/* loaded from: classes47.dex */
public final class CubeSettings {

    @Group(isDefault = true, value = "default group")
    public static final CubeSetting LIZ = new CubeSetting();
    public static final CubeErrorIgnoreConfig LIZIZ = new CubeErrorIgnoreConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"groupon_lynx_detail_takeout_components", "groupon_lynx_detail_components", "groupon_lynx_detail_components_secondary"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"delivery_main_info_group/template.js", "main_info_group/template.js", "mini_main_info/template.js"}), 1101, "ReferenceError: NativeModules is not defined");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(261));

    public static boolean LIZ() {
        return LIZIZ().getEnableJsbReleaseOpt();
    }

    public static CubeSetting LIZIZ() {
        CubeSetting cubeSetting;
        SettingsManager settingsManager = SettingsManager.getInstance();
        if (settingsManager == null || (cubeSetting = (CubeSetting) settingsManager.getValueSafely("cube_settings", CubeSetting.class, LIZ)) == null) {
            return LIZ;
        }
        return cubeSetting;
    }
}
