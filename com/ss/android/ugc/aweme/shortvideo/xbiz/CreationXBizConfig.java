package com.ss.android.ugc.aweme.shortvideo.xbiz;

import X.C0LWZ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("creation_x_biz_config")
/* loaded from: classes6.dex */
public final class CreationXBizConfig {

    @Group(isDefault = true, value = "默认值")
    public static final C0LWZ LIZ = new C0LWZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, 5, 1000, 5, 5000, 5, 1000, true, true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(405));

    public static C0LWZ LIZ() {
        return (C0LWZ) LIZIZ.getValue();
    }
}
