package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_groupon_tab_id_to_btm_c")
/* loaded from: classes17.dex */
public final class NearbyGrouponTabIdToBtmcConfig {

    @Group(isDefault = true, value = "默认值")
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
}
