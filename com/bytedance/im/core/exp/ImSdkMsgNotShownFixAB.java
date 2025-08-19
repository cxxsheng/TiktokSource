package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMSdkFixMsgNotShownConfig;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkMsgNotShownFixAB {
    static {
        new ImSdkMsgNotShownFixAB();
    }

    @JvmStatic
    public static final IMSdkFixMsgNotShownConfig LIZ(IIMSdkClientInternal context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMSdkFixMsgNotShownConfig iMSdkFixMsgNotShownConfig = new IMSdkFixMsgNotShownConfig(false, 3, 5, false, false);
        aBSettingsManager.getClass();
        return (IMSdkFixMsgNotShownConfig) ABSettingsManager.LIZLLL(context, "im_sdk_fix_msg_not_shown", iMSdkFixMsgNotShownConfig, false);
    }
}
