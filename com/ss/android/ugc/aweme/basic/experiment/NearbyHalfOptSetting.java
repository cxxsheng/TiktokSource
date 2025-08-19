package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_half_dialog_opt_setting")
/* loaded from: classes17.dex */
public final class NearbyHalfOptSetting {

    @Group(isDefault = true)
    public static final HalfOptSettingConfig LIZ = new HalfOptSettingConfig(168L, HalfOptSettingConfig.defaultDiamondGroup, HalfOptSettingConfig.defaultGroupConfig, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(178));

    public static HalfOptSettingConfig LIZ() {
        return (HalfOptSettingConfig) LIZIZ.getValue();
    }
}
