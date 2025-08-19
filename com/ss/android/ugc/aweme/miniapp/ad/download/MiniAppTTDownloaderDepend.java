package com.ss.android.ugc.aweme.miniapp.ad.download;

import android.content.Context;
import com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend;
import com.bytedance.android.ad.rewarded.download.InnerDownloader;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.settings.MigrateSifConfig;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdOpenUtils;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MiniAppTTDownloaderDepend implements ITTDownloaderDepend {
    public static final Companion LIZ = new Companion(0);

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public static final class OnItemClickListenerIpc implements IpcBaseCallback<JSONObject> {
        public final Context LIZ;

        public final Context getContext() {
            return this.LIZ;
        }

        public OnItemClickListenerIpc(Context context) {
            this.LIZ = context;
        }

        @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
        public void onResponse(int i, String str, JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            AdDownloadModel adDownloadModelFromJson;
            JSONObject jSONObjectOptJSONObject2;
            AdDownloadController adDownloadControllerFromJson;
            boolean enableSifH5;
            MigrateSifConfig migrateSifCong;
            if (i == 1 && jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("download_model")) != null && (adDownloadModelFromJson = AdDownloadModel.fromJson(jSONObjectOptJSONObject)) != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_controller")) != null && (adDownloadControllerFromJson = AdDownloadController.fromJson(jSONObjectOptJSONObject2)) != null) {
                Context context = this.LIZ;
                AdInfo adInfo = new AdInfo();
                adInfo.setCreativeId(adDownloadModelFromJson.getId());
                adInfo.setLogExtra(adDownloadModelFromJson.getLogExtra());
                adInfo.setWebUrl(adDownloadModelFromJson.getDeepLink().getWebUrl());
                adInfo.setWebTitle(adDownloadModelFromJson.getDeepLink().getWebTitle());
                adInfo.setType("app");
                adInfo.setDownloadUrl(adDownloadModelFromJson.getDownloadUrl());
                adInfo.setPackageName(adDownloadModelFromJson.getPackageName());
                adInfo.setDownloadMode(adDownloadControllerFromJson.getDownloadMode());
                adInfo.setLinkMode(adDownloadControllerFromJson.getLinkMode());
                BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
                if (settings != null && (migrateSifCong = settings.getMigrateSifCong()) != null) {
                    enableSifH5 = migrateSifCong.getEnableSifH5();
                } else {
                    enableSifH5 = false;
                }
                MiniAppAdOpenUtils.LIZJ(context, adInfo, Boolean.valueOf(enableSifH5));
            }
        }
    }

    public static ITTDownloaderIpcProvider LIZ() {
        return (ITTDownloaderIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ITTDownloaderIpcProvider.class);
    }

    @JvmStatic
    public static final IDownloadListener createInnerDownloadListenerInBdpProcess() {
        LIZ.getClass();
        if (!ProcessUtils.isBdpProcess()) {
            return null;
        }
        InnerDownloader.Companion companion = InnerDownloader.Companion;
        if (!companion.enableInnerDownloader()) {
            return null;
        }
        companion.setupInnerDownloader();
        BDAServiceManager.registerService(ITTDownloaderDepend.class, new MiniAppTTDownloaderDepend());
        return (IDownloadListener) BDAServiceManager.getService(IDownloadListener.class, null);
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final JSONObject getDownloadModelInfo() {
        Object objCreateFailure;
        String downloadModelInfo;
        Object obj = null;
        try {
            ITTDownloaderIpcProvider iTTDownloaderIpcProviderLIZ = LIZ();
            if (iTTDownloaderIpcProviderLIZ != null && (downloadModelInfo = iTTDownloaderIpcProviderLIZ.getDownloadModelInfo()) != null) {
                objCreateFailure = new JSONObject(downloadModelInfo);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.ad.do.min64", "gdowmodi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JSONObject) obj;
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final boolean isDownloaded(Context context, String str) {
        Object objCreateFailure;
        Object obj = null;
        try {
            ITTDownloaderIpcProvider iTTDownloaderIpcProviderLIZ = LIZ();
            if (iTTDownloaderIpcProviderLIZ != null) {
                objCreateFailure = Boolean.valueOf(iTTDownloaderIpcProviderLIZ.isDownloaded(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.m.ad.do.min64", "isdow3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final void unbind(Context context, String str, int i) {
        ITTDownloaderIpcProvider iTTDownloaderIpcProviderLIZ;
        if (str != null && str.length() != 0 && (iTTDownloaderIpcProviderLIZ = LIZ()) != null) {
            iTTDownloaderIpcProviderLIZ.unbind(str, i);
        }
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final void bind(Context context, int i, final DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) throws JSONException {
        ITTDownloaderIpcProvider iTTDownloaderIpcProviderLIZ;
        IpcBaseCallback<JSONObject> ipcBaseCallback;
        if ((downloadModel instanceof AdDownloadModel) && (iTTDownloaderIpcProviderLIZ = LIZ()) != null) {
            JSONObject json = ((AdDownloadModel) downloadModel).toJson();
            if (downloadStatusChangeListener != null) {
                ipcBaseCallback = new IpcBaseCallback<JSONObject>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.MiniAppTTDownloaderDepend$toIpcCallback$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str, JSONObject jSONObject) {
                        DownloadShortInfo downloadShortInfo;
                        AdDownloadModel adDownloadModelFromJson;
                        boolean z = true;
                        if (i2 == 1 && jSONObject != null) {
                            int iOptInt = jSONObject.optInt("download_status");
                            String strOptString = jSONObject.optString("download_short_info");
                            Intrinsics.checkNotNull(strOptString);
                            if (strOptString.length() <= 0) {
                                z = false;
                            }
                            AdDownloadController adDownloadControllerFromJson = null;
                            if (z) {
                                downloadShortInfo = (DownloadShortInfo) GsonProtectorUtils.fromJson(new Gson(), strOptString, DownloadShortInfo.class);
                            } else {
                                downloadShortInfo = null;
                            }
                            int iOptInt2 = jSONObject.optInt("percent", 0);
                            switch (iOptInt) {
                                case 1001:
                                    downloadStatusChangeListener.onIdle();
                                    break;
                                case 1002:
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("download_model");
                                    if (jSONObjectOptJSONObject != null) {
                                        adDownloadModelFromJson = AdDownloadModel.fromJson(jSONObjectOptJSONObject);
                                    } else {
                                        adDownloadModelFromJson = null;
                                    }
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_controller");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        adDownloadControllerFromJson = AdDownloadController.fromJson(jSONObjectOptJSONObject2);
                                    }
                                    if (adDownloadModelFromJson != null) {
                                        downloadStatusChangeListener.onDownloadStart(adDownloadModelFromJson, adDownloadControllerFromJson);
                                        break;
                                    }
                                    break;
                                case 1003:
                                    downloadStatusChangeListener.onDownloadActive(downloadShortInfo, iOptInt2);
                                    break;
                                case 1004:
                                    downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, iOptInt2);
                                    break;
                                case 1005:
                                    downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                                    break;
                                case 1006:
                                    downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                                    break;
                                case 1007:
                                    downloadStatusChangeListener.onInstalled(downloadShortInfo);
                                    break;
                            }
                        }
                    }
                };
            } else {
                ipcBaseCallback = null;
            }
            iTTDownloaderIpcProviderLIZ.bind(i, json, ipcBaseCallback);
        }
    }

    @Override // com.bytedance.android.ad.rewarded.download.ITTDownloaderDepend
    public final void action(Context context, String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        ITTDownloaderIpcProvider iTTDownloaderIpcProviderLIZ;
        if (str != null && str.length() != 0 && j > 0 && (downloadEventConfig instanceof AdDownloadEventConfig) && (downloadController instanceof AdDownloadController) && (iTTDownloaderIpcProviderLIZ = LIZ()) != null) {
            iTTDownloaderIpcProviderLIZ.action(str, j, i, ((AdDownloadEventConfig) downloadEventConfig).toJson(), ((AdDownloadController) downloadController).toJson(), new OnItemClickListenerIpc(context));
        }
    }
}
