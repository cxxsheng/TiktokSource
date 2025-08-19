package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_half_screen_loading_tip_setting")
/* loaded from: classes17.dex */
public final class NearbyHalfDialogTipSetting {

    @Group(isDefault = true)
    public static final PreTipSettingData[] LIZ = {new PreTipSettingData("6", "您的订单正在加载中"), new PreTipSettingData("10", "您的收藏正在加载中")};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(202));
}
