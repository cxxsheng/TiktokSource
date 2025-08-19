package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("im_sdk_max_stranger_count")
/* loaded from: classes19.dex */
public final class SdkOptionsMaxStrangerCountSettings {
    public static final SdkOptionsMaxStrangerCountSettings INSTANCE = new SdkOptionsMaxStrangerCountSettings();

    @Group(isDefault = true, value = "Online")
    public static final int DEFAULT = 1000;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(95));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
