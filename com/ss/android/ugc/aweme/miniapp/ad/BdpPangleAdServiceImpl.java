package com.ss.android.ugc.aweme.miniapp.ad;

import android.app.Application;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BdpPangleAdServiceImpl implements BdpPangleAdService {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService
    public final void initPangleAd(Application application, final BdpPangleAdService.PangleInitCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("BdpPangleAdServiceImpl", "start initPangleAd");
        if (!ProcessUtil.isMainProcess(application)) {
            BdpLogger.i("BdpPangleAdServiceImpl", "initPangleAd in main process");
            ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).initPangleSdk(new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpPangleAdServiceImpl.initPangleAd.1
                /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r5
                  0x001b: PHI (r5v1 int) = (r5v0 int), (r5v3 int) binds: [B:5:0x0006, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResponse(int r5, java.lang.String r6, android.os.Bundle r7) {
                    /*
                        r4 = this;
                        r0 = 100
                        if (r5 == r0) goto L20
                        com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService$PangleInitCallback r1 = r1
                        if (r7 == 0) goto L1b
                        java.lang.String r0 = "code"
                        int r5 = r7.getInt(r0)
                        java.lang.String r0 = "msg"
                        java.lang.String r0 = r7.getString(r0)
                        if (r0 == 0) goto L1b
                        r6 = r0
                    L17:
                        r1.onFailed(r5, r6)
                        return
                    L1b:
                        if (r6 != 0) goto L17
                        java.lang.String r6 = "unexpected error: no msg"
                        goto L17
                    L20:
                        com.ss.android.ugc.aweme.miniapp.ad.BdpPangleAdServiceImpl r0 = r2
                        com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService$PangleInitCallback r3 = r1
                        r0.getClass()
                        r0 = 1
                        java.lang.Object[] r2 = new java.lang.Object[r0]
                        r1 = 0
                        java.lang.String r0 = "initPangleSdk in current process"
                        r2[r1] = r0
                        java.lang.String r0 = "BdpPangleAdServiceImpl"
                        com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
                        com.ss.android.ugc.aweme.miniapp.ad.MiniAppPangleSdkUtil r1 = com.ss.android.ugc.aweme.miniapp.ad.MiniAppPangleSdkUtil.LIZ
                        com.ss.android.ugc.aweme.miniapp.ad.BdpPangleAdServiceImpl$initInCurrentProcess$1 r0 = new com.ss.android.ugc.aweme.miniapp.ad.BdpPangleAdServiceImpl$initInCurrentProcess$1
                        r0.<init>(r3)
                        r1.getClass()
                        com.ss.android.ugc.aweme.miniapp.ad.MiniAppPangleSdkUtil.LIZ(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.ad.BdpPangleAdServiceImpl.AnonymousClass1.onResponse(int, java.lang.String, android.os.Bundle):void");
                }
            });
            return;
        }
        BdpLogger.i("BdpPangleAdServiceImpl", "initPangleSdk in current process");
        MiniAppPangleSdkUtil miniAppPangleSdkUtil = MiniAppPangleSdkUtil.LIZ;
        BdpPangleAdServiceImpl$initInCurrentProcess$1 bdpPangleAdServiceImpl$initInCurrentProcess$1 = new BdpPangleAdServiceImpl$initInCurrentProcess$1(callback);
        miniAppPangleSdkUtil.getClass();
        MiniAppPangleSdkUtil.LIZ(bdpPangleAdServiceImpl$initInCurrentProcess$1);
    }
}
