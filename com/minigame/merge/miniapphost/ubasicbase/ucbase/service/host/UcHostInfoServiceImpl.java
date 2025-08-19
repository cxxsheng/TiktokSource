package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.host;

import X.C0JJ3;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UcHostInfoServiceImpl extends HostInfoService {
    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public HostAppUserInfo getHostAppUserInfo() {
        C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
        return new HostAppUserInfo(hostClientUserInfo.LJI, hostClientUserInfo.LJII, hostClientUserInfo.LJIIIIZZ, hostClientUserInfo.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UcHostInfoServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
