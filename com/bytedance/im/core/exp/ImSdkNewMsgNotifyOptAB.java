package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.NewMsgNotifyOptConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkNewMsgNotifyOptAB {
    static {
        new ImSdkNewMsgNotifyOptAB();
    }

    @JvmStatic
    public static final NewMsgNotifyOptConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        NewMsgNotifyOptConfig newMsgNotifyOptConfig = new NewMsgNotifyOptConfig();
        aBSettingsManager.getClass();
        return (NewMsgNotifyOptConfig) ABSettingsManager.LIZLLL(context, "im_sdk_new_msg_notify_opt", newMsgNotifyOptConfig, false);
    }
}
