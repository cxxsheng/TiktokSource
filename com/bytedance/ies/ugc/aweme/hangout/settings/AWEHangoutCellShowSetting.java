package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("AWEHangoutCellShowSetting")
/* loaded from: classes17.dex */
public final class AWEHangoutCellShowSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final HangoutCellConfig LIZ = new HangoutCellConfig(0.2f, 0.8f, 500.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS321S0000000_23.get$arr$(37));
}
