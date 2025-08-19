package com.bytedance.bdp.appbase.service.protocol.host;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class HostInfoService extends ContextService<BdpAppContext> {
    public RegularHostAppInfo mCacheHostAppInfo;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public boolean isSaasEnv() {
        return ((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas();
    }

    public HostAppUserInfo getCacheHostAppUserInfo() {
        BdpUserInfo userInfo = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(getAppContext().getAppInfo().getAppId());
        return new HostAppUserInfo(userInfo.userId, userInfo.secUID, userInfo.sessionId, userInfo.isLogin);
    }

    public String getCacheVidsInfo() {
        List<String> exposeVids = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids();
        if (exposeVids == null) {
            exposeVids = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.joinToString$default(exposeVids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public HostAppUserInfo getHostAppUserInfo() {
        BdpUserInfo userInfo = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo(getAppContext().getAppInfo().getAppId());
        return new HostAppUserInfo(userInfo.userId, userInfo.secUID, userInfo.sessionId, userInfo.isLogin);
    }

    public RegularHostAppInfo getRegularHostAppInfo() {
        RegularHostAppInfo regularHostAppInfo = this.mCacheHostAppInfo;
        if (regularHostAppInfo != null) {
            return regularHostAppInfo;
        }
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        RegularHostAppInfo regularHostAppInfo2 = new RegularHostAppInfo(hostInfo.getAppId(), hostInfo.getAppName(), hostInfo.getChannel(), hostInfo.getVersionCode(), hostInfo.getUpdateVersionCode(), DevicesUtil.getVersion(getAppContext().getApplicationContext()));
        this.mCacheHostAppInfo = regularHostAppInfo2;
        return regularHostAppInfo2;
    }

    public String getVidsInfo() {
        List<String> exposeVids = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids();
        if (exposeVids == null) {
            exposeVids = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.joinToString$default(exposeVids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostInfoService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
