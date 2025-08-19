package com.tt.miniapphost.ad.ipc;

import android.app.Activity;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.excitingvideo.track.TrackEventModel;
import com.tt.miniapp.manager.HostActivityManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcEventListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcPreloadListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcTrackUrlsHandler;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcTrackerListener;
import com.tt.miniapphost.ad.mannor.BdpMannorAdService;
import com.tt.miniapphost.ad.util.TTAdUtils;
import com.tt.miniapphost.ad.util.event.AdEventServiceImpl;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcProviderImpl implements AdIpcProvider {
    public int rewardAdLiveOpt = -1;

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void onTrackEvent(JSONObject jSONObject) {
        AdIpcTrackerListener.mainProxy().onTrackEvent(TrackEventModel.fromJson(jSONObject));
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void adTrackUrls(List<String> list, JSONObject jSONObject) {
        AdIpcTrackUrlsHandler.mainProxy().adTrackUrls(list, jSONObject);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void preload(String str, List<String> list) {
        AdIpcPreloadListener.mainProxy().preload(str, list);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void logAdEventV3(String str, JSONObject jSONObject) {
        AdIpcEventListener.mainProxy().onAdEventV3(TTAdUtils.getApplication(), str, jSONObject);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void cancelAdDownload(JSONObject jSONObject, IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel downloadModel = parseDownloadModel(jSONObject, ipcBaseCallback);
        if (downloadModel == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).cancel(downloadModel.getDownloadUrl(), true);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ss.android.downloadad.api.download.AdDownloadModel parseDownloadModel(org.json.JSONObject r7, com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback<com.tt.miniapphost.ad.ipc.AdIpcDownloadModel> r8) throws org.json.JSONException {
        /*
            r6 = this;
            com.ss.android.downloadad.api.download.AdDownloadModel r1 = com.ss.android.downloadad.api.download.AdDownloadModel.fromJson(r7)
            com.tt.miniapphost.ad.util.TTAdUtils.appendSubprocessFlag(r1)
            com.tt.miniapphost.ad.support.AdDownloadModelProcessor r0 = com.tt.miniapphost.ad.util.TTAdUtils.sAdDownloadModelProcessor
            r5 = 0
            r4 = 1
            java.lang.String r3 = "AdIpcProviderImpl"
            if (r0 == 0) goto L2f
            if (r1 != 0) goto L32
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.String r0 = "hostProcessAdDownloadModel error downloadModel is null"
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r1)
        L1a:
            r2 = 0
            if (r8 == 0) goto L22
            r0 = 9
            r8.onResponse(r0, r2, r2)
        L22:
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "TextUtils.isEmpty(downloadUrl) || TextUtils.isEmpty(adDownloadOperateType). callData: "
            r1[r5] = r0
            r1[r4] = r7
            com.bytedance.bdp.appbase.base.log.BdpLogger.logOrToast(r3, r1)
            return r2
        L2f:
            if (r1 == 0) goto L1a
            goto L35
        L32:
            r0.hostProcessAdDownloadModel(r1)
        L35:
            java.lang.String r0 = r1.getDownloadUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapphost.ad.ipc.AdIpcProviderImpl.parseDownloadModel(org.json.JSONObject, com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback):com.ss.android.downloadad.api.download.AdDownloadModel");
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void bindAdDownload(JSONObject jSONObject, int i, final IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel downloadModel = parseDownloadModel(jSONObject, ipcBaseCallback);
        if (downloadModel == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).bind(i, new DownloadStatusChangeListener() { // from class: com.tt.miniapphost.ad.ipc.AdIpcProviderImpl.1
            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onIdle() {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(1, null, null);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(5, null, AdIpcDownloadModel.convert(downloadShortInfo));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(7, null, AdIpcDownloadModel.convert(downloadShortInfo));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onInstalled(DownloadShortInfo downloadShortInfo) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(6, null, AdIpcDownloadModel.convert(downloadShortInfo));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onDownloadActive(DownloadShortInfo downloadShortInfo, int i2) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(3, null, AdIpcDownloadModel.convertAndSetPercent(downloadShortInfo, i2));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i2) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(4, null, AdIpcDownloadModel.convertAndSetPercent(downloadShortInfo, i2));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public void onDownloadStart(DownloadModel downloadModel2, DownloadController downloadController) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(2, null, null);
                }
            }
        }, downloadModel);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void unbindAdDownload(JSONObject jSONObject, int i, IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel downloadModel = parseDownloadModel(jSONObject, ipcBaseCallback);
        if (downloadModel == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).unbind(downloadModel.getDownloadUrl(), i);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void iLokiReturn(String str, boolean z, int i, String str2) {
        ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).iLokiReturn(str, z, i, str2);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void storeAdDataFromIPC(String str, String str2, String str3, String str4) {
        ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).storeAdDataFromIPC(str, str2, str3, str4);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void adDownload(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel downloadModel = parseDownloadModel(jSONObject, ipcBaseCallback);
        if (downloadModel == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).action(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, TTAdUtils.buildDownloadEventConfig(jSONObject2), TTAdUtils.buildDownloadController(jSONObject3), downloadModel);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void dealMannorMethod(String str, String str2, String str3, JSONObject jSONObject, String str4, IpcBaseCallback<Boolean> ipcBaseCallback) {
        ((BdpMannorAdService) BdpManager.getInst().getService(BdpMannorAdService.class)).dealMannorMethod(str, str2, str3, jSONObject, str4, ipcBaseCallback);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void startLive(String str, String str2, String str3, String str4, int i, Boolean bool) {
        JSONObject settings;
        Activity hostTopActivity = HostActivityManager.getHostTopActivity();
        if (hostTopActivity == null) {
            AdEventServiceImpl.videoOpenLiveResult(null, "fail", "activityhost is null", str3, str, str2);
            if (this.rewardAdLiveOpt == -1 && (settings = MiniAppSettingsHelper.getSettings("bdp_rewrad_ad_opt")) != null) {
                this.rewardAdLiveOpt = settings.optInt("video2live", 0);
            }
            if (this.rewardAdLiveOpt != 1) {
                return;
            }
        }
        AdIpcHostActivity.startLive(hostTopActivity, str, str2, str3, str4, i, bool);
    }

    @Override // com.tt.miniapphost.ad.ipc.AdIpcProvider
    public void logAdEvent(String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i) {
        AdIpcEventListener.mainProxy().onAdEvent(TTAdUtils.getApplication(), str, str2, j, j2, str3, jSONObject, i);
    }
}
