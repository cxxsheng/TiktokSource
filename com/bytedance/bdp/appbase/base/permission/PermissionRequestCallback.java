package com.bytedance.bdp.appbase.base.permission;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "为了兼容小游戏暂时保留 后续删除")
/* loaded from: classes3.dex */
public abstract class PermissionRequestCallback extends PermissionRequestAction {
    public PermissionRequestCallback() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper()");
        BdpHandler bdpHandler = new BdpHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(bdpHandler, "PermissionRequestCallback_<init>");
        super(bdpHandler);
    }
}
