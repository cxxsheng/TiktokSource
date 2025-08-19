package com.minigame.merge.miniapp.business.host;

import X.C0JJ3;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HostInfoServiceImpl extends HostInfoService {
    public RegularHostAppInfo a;

    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public HostAppUserInfo getHostAppUserInfo() {
        C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        return new HostAppUserInfo(hostClientUserInfo.LJI, hostClientUserInfo.LJII, hostClientUserInfo.LJIIIIZZ, hostClientUserInfo.LJFF);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public RegularHostAppInfo getRegularHostAppInfo() {
        RegularHostAppInfo regularHostAppInfo;
        RegularHostAppInfo regularHostAppInfo2 = this.a;
        if (regularHostAppInfo2 != null) {
            return regularHostAppInfo2;
        }
        if (getAppContext().getAppInfo().isInteractGame()) {
            regularHostAppInfo = new RegularHostAppInfo(BdpAppInfoUtil.getInstance().getAppId(), BdpAppInfoUtil.getInstance().getAppName(), BdpAppInfoUtil.getInstance().getChannel(), BdpAppInfoUtil.getInstance().getVersionCode(), BdpAppInfoUtil.getInstance().getUpdateVersionCode(), DevicesUtil.getVersion(getAppContext().getApplicationContext()));
        } else {
            regularHostAppInfo = new RegularHostAppInfo(HostAppInfoUtil.getInstance().getAppId(), HostAppInfoUtil.getInstance().getAppName(), HostAppInfoUtil.getInstance().getChannel(), HostAppInfoUtil.getInstance().getVersionCode(), HostAppInfoUtil.getInstance().getUpdateVersionCode(), DevicesUtil.getVersion(getAppContext().getApplicationContext()));
        }
        this.a = regularHostAppInfo;
        return regularHostAppInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostInfoServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
