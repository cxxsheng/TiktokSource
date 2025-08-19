package com.tt.miniapp.business.host;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HostInfoServiceImpl extends HostInfoService {
    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public String getCacheVidsInfo() {
        return TmaHostInfoUtils.getCacheVidsInfo();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public RegularHostAppInfo getRegularHostAppInfo() {
        return TmaHostInfoUtils.getRegularHostAppInfo();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public String getVidsInfo() {
        return TmaHostInfoUtils.getVidsInfo();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public HostAppUserInfo getCacheHostAppUserInfo() {
        return TmaHostInfoUtils.getCacheHostAppUserInfo(getAppContext().getAppInfo().getAppId());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.HostInfoService
    public HostAppUserInfo getHostAppUserInfo() {
        return TmaHostInfoUtils.getHostAppUserInfo(getAppContext().getAppInfo().getAppId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostInfoServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
