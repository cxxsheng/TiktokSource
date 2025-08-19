package com.ss.android.ugc.aweme.longvideoplus.settings;

import X.C2375509Ck;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("mlvideo_mid_ads_config")
/* loaded from: classes45.dex */
public final class MLVideoMidAdsSetting {

    @Group(isDefault = true, value = "默认值")
    public static final C2375509Ck LIZ = new C2375509Ck(15000, 5000, false, 600000, 1, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(719));

    public static C2375509Ck LIZ() {
        return (C2375509Ck) LIZIZ.getValue();
    }
}
