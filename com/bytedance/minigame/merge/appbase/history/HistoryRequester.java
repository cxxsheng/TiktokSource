package com.bytedance.minigame.merge.appbase.history;

import android.os.Build;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.minigame.merge.appbase.account.AccountHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HistoryRequester extends AbsHistoryRequester {
    @Override // com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester
    public String getQuery_QueryHistory_Devicetype() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester
    public String getQuery_QueryHistory_Channel() {
        String channel = HostAppInfoUtil.getInstance().getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getInstance().channel");
        return channel;
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester
    public String getQuery_QueryHistory_Deviceplatform() {
        String devicePlatform = HostAppInfoUtil.getInstance().getDevicePlatform();
        Intrinsics.checkNotNullExpressionValue(devicePlatform, "getInstance().devicePlatform");
        return devicePlatform;
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester
    public String getQuery_QueryHistory_Hostversionname() {
        String updateVersionCode = HostAppInfoUtil.getInstance().getUpdateVersionCode();
        Intrinsics.checkNotNullExpressionValue(updateVersionCode, "getInstance().updateVersionCode");
        return updateVersionCode;
    }

    @Override // com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AbsHistoryRequester
    public String getQuery_QueryHistory_Osversion() {
        String osVersion = HostAppInfoUtil.getInstance().getOsVersion();
        Intrinsics.checkNotNullExpressionValue(osVersion, "getInstance().osVersion");
        return osVersion;
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() throws ReqParamError {
        String str = AccountHelper.INSTANCE.getUserInfo("").sessionId;
        if (str != null) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }
}
