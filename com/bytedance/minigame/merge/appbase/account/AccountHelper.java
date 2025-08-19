package com.bytedance.minigame.merge.appbase.account;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.ipc.HostProcessHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AccountHelper {
    public static final AccountHelper INSTANCE = new AccountHelper();

    public final BdpUserInfo getUserInfo(String appId) {
        Bundle userInfo;
        Intrinsics.checkNotNullParameter(appId, "appId");
        try {
            userInfo = ((AccountInfoIpcProvider) HostProcessHelper.getProvider(AccountInfoIpcProvider.class)).getUserInfo(appId);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ac.acc11", "gusi", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("AccountHelper", "getUserInfo ipc fail", e);
            userInfo = null;
        }
        BdpUserInfo bdpUserInfoFromBundle = UserInfoFlavor.fromBundle(userInfo);
        Intrinsics.checkNotNullExpressionValue(bdpUserInfoFromBundle, "fromBundle(userInfo)");
        return bdpUserInfoFromBundle;
    }
}
