package com.bytedance.ies.im.core.api.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_sdk_cmd_v2_arch_op")
/* loaded from: classes17.dex */
public final class IMSdkCmdV2ArchOpAB {
    public static final IMSdkCmdV2ArchOpAB INSTANCE = new IMSdkCmdV2ArchOpAB();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true)
    public static final IMSdkCmdV2ArchOpConfig f10default = new IMSdkCmdV2ArchOpConfig(false, ProfileManager.VERSION);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(24));

    public final IMSdkCmdV2ArchOpConfig getDefault() {
        return f10default;
    }

    public final IMSdkCmdV2ArchOpConfig getConfig() {
        return getValue();
    }

    public final IMSdkCmdV2ArchOpConfig getValue() {
        return (IMSdkCmdV2ArchOpConfig) value$delegate.getValue();
    }
}
