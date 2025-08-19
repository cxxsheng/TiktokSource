package com.ss.android.ugc.aweme.im.abtest;

import X.C1719230ujO;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_pet_ai_feature_config")
/* loaded from: classes29.dex */
public final class IMPetAIFeatureConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C1719230ujO LIZ = new C1719230ujO();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
}
