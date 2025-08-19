package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.exp.IMSdkCmdV2DowngradeConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_sdk_cmd_v2_downgrade_settings")
/* loaded from: classes17.dex */
public final class IMSdkCmdV2DowngradeSettings {
    public static final IMSdkCmdV2DowngradeSettings INSTANCE = new IMSdkCmdV2DowngradeSettings();

    @Group(isDefault = true)
    public static final IMSdkCmdV2DowngradeConfig DEFAULT = new IMSdkCmdV2DowngradeConfig(1);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(25));

    public final IMSdkCmdV2DowngradeConfig getDEFAULT() {
        return DEFAULT;
    }

    public final IMSdkCmdV2DowngradeConfig getConfig() {
        return getValue();
    }

    public final IMSdkCmdV2DowngradeConfig getValue() {
        return (IMSdkCmdV2DowngradeConfig) value$delegate.getValue();
    }
}
