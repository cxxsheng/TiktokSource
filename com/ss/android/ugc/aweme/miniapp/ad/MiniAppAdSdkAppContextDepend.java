package com.ss.android.ugc.aweme.miniapp.ad;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.tt.miniapphost.process.HostProcessBridge;

/* loaded from: classes40.dex */
public final class MiniAppAdSdkAppContextDepend implements IAppContextDepend {
    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getMacAddress() {
        return "";
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final boolean isDebug() {
        return false;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getLanguage() {
        return IAppContextDepend.DefaultImpls.getLanguage(this);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getLaunchModel() {
        return IAppContextDepend.DefaultImpls.getLaunchModel(this);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getManifestVersionCode() {
        return IAppContextDepend.DefaultImpls.getManifestVersionCode(this);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getOpenUdid() {
        return IAppContextDepend.DefaultImpls.getOpenUdid(this);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getUuid() {
        return IAppContextDepend.DefaultImpls.getUuid(this);
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getAppId() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getAppId();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getAppName() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getAppName();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getChannel() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getChannel();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getInstallId() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getInstallId();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getPackageName() {
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            return applicationContext.getPackageName();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getUpdateVersionCode() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getUpdateVersionCode();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getVersionCode() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getVersionCode();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getVersionName() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getVersionName();
        }
        return null;
    }

    public static BdpHostInfo LIZ() {
        BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
        if (bdpInfoService != null) {
            return bdpInfoService.getHostInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final Context getApplicationContext() {
        BdpContextService bdpContextService = (BdpContextService) BdpManager.getInst().getService(BdpContextService.class);
        if (bdpContextService != null) {
            return bdpContextService.getHostApplication();
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getDeviceId() {
        BdpHostInfo bdpHostInfoLIZ = LIZ();
        if (bdpHostInfoLIZ != null) {
            return bdpHostInfoLIZ.getDeviceId(getAppId());
        }
        return null;
    }

    @Override // com.bytedance.android.ad.sdk.api.IAppContextDepend
    public final String getUserId() {
        Bundle userInfo = HostProcessBridge.getUserInfo("");
        if (userInfo != null) {
            return userInfo.getString("userId");
        }
        return null;
    }
}
