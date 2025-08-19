package com.tt.miniapp.process.bdpipc.host;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.business.permission.MultiplePermissionEntity;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CommonMainIpcProviderImpl implements CommonMainIpcProvider {
    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public MultiplePermissionEntity getPolyPermissionConfig() {
        return ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).getPolyPermissionConfig();
    }

    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public void removeSpData(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(\n  …        ).hostApplication");
            Intrinsics.checkNotNull(str);
            KVUtil.getSharedPreferences(hostApplication, str).edit().remove(str2).apply();
        }
    }

    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public boolean getAuthorizeInfo(String clientKey, String authInfo, boolean z) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        return ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).getAuthorizeInfo(clientKey, authInfo, z);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public void saveAuthorizeInfo(String clientKey, String authInfo, boolean z) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).saveAuthorizeInfo(clientKey, authInfo, z);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public void sendToRemoteDevTool(String uniqueId, String str, String str2) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        ((BdpMainIpcImplDiService) BdpManager.getInst().getService(BdpMainIpcImplDiService.class)).sendToRemoteDevTool(uniqueId, str, str2);
    }

    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public String getSpData(String str, String str2, String str3) {
        String string;
        if (!TextUtils.isEmpty(str2) && str != null) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            string = KVUtil.getSharedPreferences(application, str).getString(str2, str3);
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            if (str3 == null) {
                return "";
            }
            return str3;
        }
        return string;
    }

    @Override // com.tt.miniapp.process.bdpipc.host.CommonMainIpcProvider
    public void saveSpData(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && str != null) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
            KVUtil.getSharedPreferences(application, str).edit().putString(str2, str3).apply();
        }
    }
}
