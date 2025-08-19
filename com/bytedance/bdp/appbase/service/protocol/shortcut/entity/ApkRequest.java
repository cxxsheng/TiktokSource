package com.bytedance.bdp.appbase.service.protocol.shortcut.entity;

import X.InterfaceC457030HpK;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes3.dex */
public class ApkRequest {
    public final int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final String LJI;
    public int LJ = -1;
    public int LJII = UserPublishActiveness.INVALID_VALUE;
    public final String LJFF = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();

    public String getAppId() {
        return this.LJI;
    }

    public String getDownloadUrl() {
        return this.LIZLLL;
    }

    public String getPackageName() {
        return this.LIZJ;
    }

    public int getRequestCaller() {
        return this.LIZ;
    }

    public int getVersionCode() {
        return this.LJ;
    }

    public String getVersionName() {
        return this.LIZIZ;
    }

    public void setDownloadUrl(String str) {
        this.LIZLLL = str;
    }

    public void setVersionName(String str) {
        this.LIZIZ = str;
    }

    public void copy(ApkRequest apkRequest) {
        if (apkRequest == null) {
            return;
        }
        this.LJ = apkRequest.LJ;
        this.LIZLLL = apkRequest.LIZLLL;
        this.LIZIZ = apkRequest.LIZIZ;
        this.LIZJ = apkRequest.LIZJ;
    }

    public String toGetVersionUrlString(String str) {
        if (!TextUtils.isEmpty(this.LJI) && !TextUtils.isEmpty(this.LJFF) && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("?app_id=");
            sb.append(this.LJI);
            sb.append("&host_id=");
            sb.append(this.LJFF);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static void LIZ(final BdpAppContext bdpAppContext, final InterfaceC457030HpK interfaceC457030HpK) {
        final ApkRequest apkRequest = new ApkRequest(bdpAppContext.getAppInfo().getAppId(), 4);
        ((ShortcutService) bdpAppContext.getService(ShortcutService.class)).getApkAndRequestInfoAndCheckApkStatus(apkRequest, new ApkInstallStatusCallback() { // from class: X.0HpJ
            @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
            public final void onResult(int i) {
                ApkRequest apkRequest2 = this.LIZ;
                InterfaceC457030HpK interfaceC457030HpK2 = interfaceC457030HpK;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                if (!TextUtils.isEmpty(apkRequest2.LIZJ)) {
                    interfaceC457030HpK2.onResult(apkRequest2.LIZJ);
                } else {
                    interfaceC457030HpK2.onResult(String.format("com.bytedance.%s.miniapk", bdpAppContext2.getAppInfo().getAppId()));
                }
            }
        });
    }

    public ApkRequest(String str, int i) {
        this.LJI = str;
        this.LIZ = i;
        this.LIZJ = String.format("com.bytedance.%s.miniapk", str);
    }

    public final String LIZIZ(String str, boolean z) {
        if (TextUtils.isEmpty(this.LJI) || TextUtils.isEmpty(this.LJFF) || TextUtils.isEmpty(str)) {
            return "";
        }
        if (!z) {
            if (TextUtils.isEmpty(this.LIZIZ)) {
                return "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("?host_id=");
            sb.append(this.LJFF);
            sb.append("&app_id=");
            sb.append(this.LJI);
            sb.append("&version=");
            sb.append(this.LIZIZ);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("?host_id=");
        sb2.append(this.LJFF);
        sb2.append("&app_id=");
        sb2.append(this.LJI);
        return StringBuilderCache.release(sb2);
    }
}
