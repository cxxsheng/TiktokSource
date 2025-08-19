package com.ss.android.ugc.aweme.miniapp.ad;

import android.app.Application;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback;
import com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MiniAppPangleSdkUtil {
    public static final MiniAppPangleSdkUtil LIZ = new MiniAppPangleSdkUtil();

    public static void LIZ(final PangolinAdSdkServiceInitCallback callback) {
        Application hostApplication;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IPangolinAdSdkService iPangolinAdSdkServiceLIZIZ = PangolinAdSdkServiceImpl.LIZIZ();
        if (iPangolinAdSdkServiceLIZIZ == null) {
            callback.onFail(-1, "get IPangolinAdSdkService failed");
            return;
        }
        BdpContextService bdpContextService = (BdpContextService) BdpManager.getInst().getService(BdpContextService.class);
        if (bdpContextService != null && (hostApplication = bdpContextService.getHostApplication()) != null) {
            if (iPangolinAdSdkServiceLIZIZ.isInitialized()) {
                callback.onSuccess();
                return;
            } else {
                iPangolinAdSdkServiceLIZIZ.init(hostApplication, new PangolinAdSdkServiceInitCallback() { // from class: com.ss.android.ugc.aweme.miniapp.ad.MiniAppPangleSdkUtil$initPangleSdk$1
                    @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
                    public final void onSuccess() {
                        callback.onSuccess();
                    }

                    @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
                    public final void onFail(int i, String str) {
                        callback.onFail(i, str);
                    }
                });
                return;
            }
        }
        callback.onFail(-1, "get hostApplication failed");
    }
}
