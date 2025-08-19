package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_sdk_unread_count_log_switch")
/* loaded from: classes31.dex */
public final class IMSdkUnreadCountLogSwitch {
    public static final IMSdkUnreadCountLogSwitch INSTANCE = new IMSdkUnreadCountLogSwitch();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(223));

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return getValue();
    }

    private final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
