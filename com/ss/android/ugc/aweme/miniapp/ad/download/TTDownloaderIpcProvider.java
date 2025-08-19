package com.ss.android.ugc.aweme.miniapp.ad.download;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.ss.android.download.api.config.OnItemClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.rewarded_ad.download.RewardedAdDownloadHelperKt;
import com.tt.miniapphost.ad.util.TTAdUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TTDownloaderIpcProvider implements ITTDownloaderIpcProvider {

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public final Context LIZ() {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.ITTDownloaderIpcProvider
    public String getDownloadModelInfo() {
        JSONObject downloadModelInfo = TTDownloader.inst(LIZ()).getDownloadModelInfo();
        if (downloadModelInfo != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadModelInfo);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.ITTDownloaderIpcProvider
    public boolean isDownloaded(String str) {
        DownloadInfo appDownloadInfo;
        if (str != null && str.length() != 0 && (appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(LIZ(), str)) != null && appDownloadInfo.isDownloaded()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.ITTDownloaderIpcProvider
    public void unbind(String str, int i) {
        if (str != null && str.length() != 0) {
            TTDownloader.inst(LIZ()).unbind(str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.ITTDownloaderIpcProvider
    public void bind(int i, JSONObject jSONObject, final IpcBaseCallback<JSONObject> ipcBaseCallback) throws JSONException {
        DownloadStatusChangeListener downloadStatusChangeListener;
        AdDownloadModel adDownloadModelFromJson = AdDownloadModel.fromJson(jSONObject);
        if (adDownloadModelFromJson == null) {
            return;
        }
        TTAdUtils.appendSubprocessFlag(adDownloadModelFromJson);
        RewardedAdDownloadHelperKt.replaceBackUrlForDownloadModelIfNeed(adDownloadModelFromJson);
        TTDownloader tTDownloaderInst = TTDownloader.inst(LIZ());
        Context contextLIZ = LIZ();
        if (ipcBaseCallback != null) {
            downloadStatusChangeListener = new DownloadStatusChangeListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.TTDownloaderIpcProvider$toDownloadStatusChangeListener$1
                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onIdle() {
                    LIZ(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("download_status", 1001))));
                }

                public final void LIZ(JSONObject jSONObject2) {
                    ipcBaseCallback.onResponse(1, null, jSONObject2);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                    String jsonString;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("download_status", 1006);
                    if (downloadShortInfo != null) {
                        jsonString = GsonUtilKt.toJsonString(downloadShortInfo);
                    } else {
                        jsonString = null;
                    }
                    pairArr[1] = TuplesKt.to("download_short_info", jsonString);
                    LIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                    String jsonString;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("download_status", 1005);
                    if (downloadShortInfo != null) {
                        jsonString = GsonUtilKt.toJsonString(downloadShortInfo);
                    } else {
                        jsonString = null;
                    }
                    pairArr[1] = TuplesKt.to("download_short_info", jsonString);
                    LIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                    String jsonString;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("download_status", 1007);
                    if (downloadShortInfo != null) {
                        jsonString = GsonUtilKt.toJsonString(downloadShortInfo);
                    } else {
                        jsonString = null;
                    }
                    pairArr[1] = TuplesKt.to("download_short_info", jsonString);
                    LIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i2) {
                    String jsonString;
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("download_status", 1003);
                    if (downloadShortInfo != null) {
                        jsonString = GsonUtilKt.toJsonString(downloadShortInfo);
                    } else {
                        jsonString = null;
                    }
                    pairArr[1] = TuplesKt.to("download_short_info", jsonString);
                    pairArr[2] = TuplesKt.to("percent", Integer.valueOf(i2));
                    LIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i2) {
                    String jsonString;
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("download_status", 1004);
                    if (downloadShortInfo != null) {
                        jsonString = GsonUtilKt.toJsonString(downloadShortInfo);
                    } else {
                        jsonString = null;
                    }
                    pairArr[1] = TuplesKt.to("download_short_info", jsonString);
                    pairArr[2] = TuplesKt.to("percent", Integer.valueOf(i2));
                    LIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) throws JSONException {
                    JSONObject json;
                    AdDownloadController adDownloadController;
                    AdDownloadModel adDownloadModel;
                    Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                    Pair[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("download_status", 1002);
                    JSONObject json2 = null;
                    if ((downloadModel instanceof AdDownloadModel) && (adDownloadModel = (AdDownloadModel) downloadModel) != null) {
                        json = adDownloadModel.toJson();
                    } else {
                        json = null;
                    }
                    pairArr[1] = TuplesKt.to("download_model", json);
                    if ((downloadController instanceof AdDownloadController) && (adDownloadController = (AdDownloadController) downloadController) != null) {
                        json2 = adDownloadController.toJson();
                    }
                    pairArr[2] = TuplesKt.to("download_controller", json2);
                    LIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
                }
            };
        } else {
            downloadStatusChangeListener = null;
        }
        tTDownloaderInst.bind(contextLIZ, i, downloadStatusChangeListener, adDownloadModelFromJson);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.download.ITTDownloaderIpcProvider
    public void action(String str, long j, int i, JSONObject jSONObject, JSONObject jSONObject2, final IpcBaseCallback<JSONObject> ipcBaseCallback) {
        AdDownloadController adDownloadControllerFromJson;
        OnItemClickListener onItemClickListener;
        AdDownloadEventConfig adDownloadEventConfigFromJson = AdDownloadEventConfig.fromJson(jSONObject);
        if (adDownloadEventConfigFromJson != null && (adDownloadControllerFromJson = AdDownloadController.fromJson(jSONObject2)) != null && str != null && str.length() != 0) {
            TTDownloader tTDownloaderInst = TTDownloader.inst(LIZ());
            if (ipcBaseCallback != null) {
                onItemClickListener = new OnItemClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.download.TTDownloaderIpcProvider$toOnItemClickListener$1
                    @Override // com.ss.android.download.api.config.OnItemClickListener
                    public final void onItemClick(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
                        if ((downloadModel instanceof AdDownloadModel) && (downloadEventConfig instanceof AdDownloadEventConfig) && (downloadController instanceof AdDownloadController)) {
                            ipcBaseCallback.onResponse(1, null, new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("download_model", ((AdDownloadModel) downloadModel).toJson()), TuplesKt.to("download_event_config", ((AdDownloadEventConfig) downloadEventConfig).toJson()), TuplesKt.to("download_controller", ((AdDownloadController) downloadController).toJson()))));
                        } else {
                            ipcBaseCallback.onResponse(0, null, null);
                        }
                    }
                };
            } else {
                onItemClickListener = null;
            }
            tTDownloaderInst.action(str, j, i, adDownloadEventConfigFromJson, adDownloadControllerFromJson, onItemClickListener, null);
        }
    }
}
