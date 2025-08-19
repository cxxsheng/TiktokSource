package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1735130v92;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_resource_config")
/* loaded from: classes29.dex */
public final class ImResourceSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final C1735130v92 LIZ;
    public static final Lazy LIZIZ;

    static {
        C1735130v92 c1735130v92 = new C1735130v92();
        c1735130v92.LIZJ(1000L);
        c1735130v92.LIZLLL(3L);
        LIZ = c1735130v92;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(581));
    }
}
