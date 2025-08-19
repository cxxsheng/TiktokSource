package com.ss.android.ugc.aweme.miniapp.download;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadListener;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadModel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class TTDownloaderIpcServiceImpl implements ITTDownloaderIpcService {
    public final Map<String, AdDownloadModel> LIZ = Collections.synchronizedMap(new HashMap());

    public static DownloadShortInfo LIZ(AdIpcDownloadModel adIpcDownloadModel) {
        DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
        if (adIpcDownloadModel != null) {
            downloadShortInfo.currentBytes = adIpcDownloadModel.currentBytes;
            downloadShortInfo.failStatus = adIpcDownloadModel.failStatus;
            downloadShortInfo.fileName = adIpcDownloadModel.fileName;
            downloadShortInfo.id = adIpcDownloadModel.id;
            downloadShortInfo.onlyWifi = adIpcDownloadModel.onlyWifi;
            downloadShortInfo.status = adIpcDownloadModel.status;
            downloadShortInfo.totalBytes = adIpcDownloadModel.totalBytes;
        }
        return downloadShortInfo;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public final void cancel(String str, boolean z) {
        AdDownloadModel adDownloadModel = this.LIZ.get(str);
        if (adDownloadModel == null) {
            return;
        }
        AdIpcBridge.cancelAdDownload(adDownloadModel.toJson(), null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public final void unbind(String str, int i) {
        AdDownloadModel adDownloadModel = this.LIZ.get(str);
        if (adDownloadModel == null) {
            return;
        }
        this.LIZ.remove(str);
        AdIpcBridge.unbindAdDownload(adDownloadModel.toJson(), i, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public final void bind(Context context, int i, final DownloadStatusChangeListener downloadStatusChangeListener, final DownloadModel downloadModel) {
        if (!(downloadModel instanceof AdDownloadModel)) {
            return;
        }
        Map<String, AdDownloadModel> mDownloadModelMap = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(mDownloadModelMap, "mDownloadModelMap");
        AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
        mDownloadModelMap.put(adDownloadModel.getDownloadUrl(), downloadModel);
        AdIpcBridge.bindAdDownload(adDownloadModel.toJson(), i, new AdIpcDownloadListener() { // from class: com.ss.android.ugc.aweme.miniapp.download.TTDownloaderIpcServiceImpl$bind$listener$1
            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onIdle() {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    downloadStatusChangeListener2.onIdle();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onDownloadStart() {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    downloadStatusChangeListener2.onDownloadStart(downloadModel, null);
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onDownloadFinished(AdIpcDownloadModel adIpcDownloadModel) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    downloadStatusChangeListener2.onIdle();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onDownloadFailed(AdIpcDownloadModel adIpcDownloadModel) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onDownloadFailed(TTDownloaderIpcServiceImpl.LIZ(adIpcDownloadModel));
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onInstalled(AdIpcDownloadModel adIpcDownloadModel) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onInstalled(TTDownloaderIpcServiceImpl.LIZ(adIpcDownloadModel));
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onDownloadActive(AdIpcDownloadModel adIpcDownloadModel, int i2) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onDownloadActive(TTDownloaderIpcServiceImpl.LIZ(adIpcDownloadModel), i2);
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public final void onDownloadPaused(AdIpcDownloadModel adIpcDownloadModel, int i2) {
                DownloadStatusChangeListener downloadStatusChangeListener2 = downloadStatusChangeListener;
                if (downloadStatusChangeListener2 != null) {
                    this.getClass();
                    downloadStatusChangeListener2.onDownloadPaused(TTDownloaderIpcServiceImpl.LIZ(adIpcDownloadModel), i2);
                }
            }
        }, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public final void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) throws JSONException {
        JSONObject json;
        JSONObject jSONObject;
        AdDownloadModel adDownloadModel = this.LIZ.get(str);
        if (adDownloadModel == null) {
            return;
        }
        if (downloadEventConfig != null) {
            ExcitingDownloadAdEventModel.Builder builder = new ExcitingDownloadAdEventModel.Builder();
            builder.setClickButtonTag(downloadEventConfig.getClickButtonTag());
            builder.setClickItemTag(downloadEventConfig.getClickItemTag());
            builder.setClickStartLabel(downloadEventConfig.getClickStartLabel());
            builder.setClickPauseLabel(downloadEventConfig.getClickPauseLabel());
            builder.setClickContinueLabel(downloadEventConfig.getClickContinueLabel());
            builder.setClickInstallLabel(downloadEventConfig.getClickInstallLabel());
            builder.setIsEnableClickEvent(downloadEventConfig.isEnableClickEvent());
            builder.setIsEnableV3Event(downloadEventConfig.isEnableV3Event());
            builder.setExtraEventObject(downloadEventConfig.getExtraEventObject());
            json = builder.build().toJson();
        } else {
            json = null;
        }
        if (downloadController != null) {
            jSONObject = new JSONObject();
            jSONObject.put("tt.ad.key.auto.open", downloadController.getLinkMode());
            jSONObject.put("tt.ad.key.download.mode", downloadController.getDownloadMode());
            jSONObject.put("tt.ad.key.is.enable.back.dialog", downloadController.isEnableBackDialog());
        } else {
            jSONObject = null;
        }
        AdIpcBridge.adDownload(adDownloadModel.toJson(), json, jSONObject, null);
    }
}
