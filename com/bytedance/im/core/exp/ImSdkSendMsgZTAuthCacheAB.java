package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.SendMsgZTAuthCacheConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkSendMsgZTAuthCacheAB {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ImSdkSendMsgZTAuthCacheAB();
    }

    @JvmStatic
    public static final SendMsgZTAuthCacheConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        SendMsgZTAuthCacheConfig sendMsgZTAuthCacheConfig = new SendMsgZTAuthCacheConfig(false, false, Long.MAX_VALUE, Long.MIN_VALUE);
        aBSettingsManager.getClass();
        return (SendMsgZTAuthCacheConfig) ABSettingsManager.LIZLLL(context, "im_sdk_send_msg_zt_auth_cache", sendMsgZTAuthCacheConfig, false);
    }
}
