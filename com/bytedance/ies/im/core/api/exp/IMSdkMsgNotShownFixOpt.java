package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.IMSdkFixMsgNotShownConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_sdk_fix_msg_not_shown")
/* loaded from: classes37.dex */
public final class IMSdkMsgNotShownFixOpt {

    @Group(isDefault = true, value = "对照组")
    public static final IMSdkFixMsgNotShownConfig DISABLE;

    @Group(isDefault = false, value = "实验组V1")
    public static final IMSdkFixMsgNotShownConfig ENABLE_V1;

    @Group(isDefault = false, value = "实验组V2")
    public static final IMSdkFixMsgNotShownConfig ENABLE_V2;
    public static final IMSdkMsgNotShownFixOpt INSTANCE = new IMSdkMsgNotShownFixOpt();
    public static final Lazy value$delegate;

    public final IMSdkFixMsgNotShownConfig getDISABLE() {
        return DISABLE;
    }

    public final IMSdkFixMsgNotShownConfig getENABLE_V1() {
        return ENABLE_V1;
    }

    public final IMSdkFixMsgNotShownConfig getENABLE_V2() {
        return ENABLE_V2;
    }

    @JvmStatic
    public static final IMSdkFixMsgNotShownConfig enable() {
        return INSTANCE.getValue();
    }

    private final IMSdkFixMsgNotShownConfig getValue() {
        return (IMSdkFixMsgNotShownConfig) value$delegate.getValue();
    }

    static {
        IMSdkFixMsgNotShownConfig iMSdkFixMsgNotShownConfig = new IMSdkFixMsgNotShownConfig(false, 3, 5, true, true);
        ENABLE_V1 = iMSdkFixMsgNotShownConfig;
        ENABLE_V2 = iMSdkFixMsgNotShownConfig.copy(true, 3, 5, iMSdkFixMsgNotShownConfig.enableFixSdkServiceLock, iMSdkFixMsgNotShownConfig.enableFixContinueRangeStart);
        DISABLE = new IMSdkFixMsgNotShownConfig(false, 3, 5, false, false);
        value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(34));
    }
}
