package com.ss.android.ugc.aweme.miniapp.ad.download;

import X.C11UZ;
import X.InterfaceC1565110qio;
import android.app.Application;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class MannorDownloaderIpcProvider implements IMannorDownloaderIpcProvider {
    public final ConcurrentHashMap<String, IJsAppDownloadManager> LIZ = new ConcurrentHashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final ConcurrentHashMap<String, IJsAppDownloadManager> getUuid2IJsAppDownloadManager() {
        return this.LIZ;
    }

    static {
        new Companion(0);
    }

    public final IMannorDownloaderIpcProvider getMannorDownloaderIpcProvider(String str) {
        ProcessMonitor processMonitor;
        BdpIPC bdpIpc;
        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(str);
        if (bindLaunchInfo != null && (processMonitor = bindLaunchInfo.getProcessMonitor()) != null && (bdpIpc = processMonitor.getBdpIpc()) != null) {
            return (IMannorDownloaderIpcProvider) bdpIpc.create(IMannorDownloaderIpcProvider.class);
        }
        return null;
    }

    public final IJsAppDownloadManager LIZ(final String str, final String str2) {
        IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return impl.createBridgeDownloadHandler(application, new JsDownloadListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.MannorDownloaderIpcProvider$getJsAppDownloadManager$1
            @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
            public final void sendJsMsg(String str3, JSONObject jSONObject) {
                IMannorDownloaderIpcProvider mannorDownloaderIpcProvider = this.a.getMannorDownloaderIpcProvider(str2);
                if (mannorDownloaderIpcProvider != null) {
                    String str4 = str;
                    Intrinsics.checkNotNull(str3);
                    Intrinsics.checkNotNull(jSONObject);
                    mannorDownloaderIpcProvider.postMannorEvent(str4, str3, jSONObject);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void getDownloadPauseTask(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void getDownloadingTask(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void onDestroy(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void onPause(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void onResume(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iJsAppDownloadManager.LIZ(application);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void postMannorEvent(String uuid, String key, JSONObject value) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).postMannorEvent(uuid, key, value);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void cancelDownload(String uuid, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.cancelDownload(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void download(String uuid, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iJsAppDownloadManager.download(application, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void getInstallStatus(String uuid, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.LIZIZ(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void subscribe(String uuid, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iJsAppDownloadManager.subscribe(application, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void unSubscribe(String uuid, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.unSubscribe(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void downloadOrder(String uuid, String str, JSONObject jSONObject, final InterfaceC1565110qio interfaceC1565110qio) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.LJII(jSONObject, new C11UZ() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.MannorDownloaderIpcProvider.downloadOrder.1
                @Override // X.C11UZ
                public final void onFailed() {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onFailed(0, "empty");
                    }
                }

                @Override // X.C11UZ
                public final void onSuccess() {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onSuccess(null);
                    }
                }

                @Override // X.C11UZ
                public final void onRawSuccess(JSONObject jSONObject2) {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onRawSuccess(jSONObject2);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void getAdDownloadList(String uuid, String str, JSONObject jSONObject, final InterfaceC1565110qio interfaceC1565110qio) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.LJ(jSONObject, new C11UZ() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.MannorDownloaderIpcProvider.getAdDownloadList.1
                @Override // X.C11UZ
                public final void onFailed() {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onFailed(0, "empty");
                    }
                }

                @Override // X.C11UZ
                public final void onSuccess() {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onSuccess(null);
                    }
                }

                @Override // X.C11UZ
                public final void onRawSuccess(JSONObject jSONObject2) {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onRawSuccess(jSONObject2);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.IMannorDownloaderIpcProvider
    public void getDownloadManagementList(String uuid, String str, JSONObject jSONObject, final InterfaceC1565110qio interfaceC1565110qio) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (!this.LIZ.contains(uuid)) {
            this.LIZ.put(uuid, LIZ(uuid, str));
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.LIZ.get(uuid);
        if (iJsAppDownloadManager != null) {
            iJsAppDownloadManager.LJFF(jSONObject, new C11UZ() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.MannorDownloaderIpcProvider.getDownloadManagementList.1
                @Override // X.C11UZ
                public final void onFailed() {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onFailed(0, "empty");
                    }
                }

                @Override // X.C11UZ
                public final void onSuccess() {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onSuccess(null);
                    }
                }

                @Override // X.C11UZ
                public final void onRawSuccess(JSONObject jSONObject2) {
                    InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                    if (interfaceC1565110qio2 != null) {
                        interfaceC1565110qio2.onRawSuccess(jSONObject2);
                    }
                }
            });
        }
    }
}
