package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_config_version")
/* loaded from: classes17.dex */
public final class ImConfigVersionSetting {

    @Group(isDefault = true, value = "线上默认关闭")
    public static final int DEFAULT = 0;
    public static final ImConfigVersionSetting INSTANCE = new ImConfigVersionSetting();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(30));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
