package com.ss.android.downloadlib.addownload;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.addownload.optimize.ClearSpaceUtil;
import com.ss.android.downloadlib.addownload.optimize.DownloadOptimizationManager;
import com.ss.android.downloadlib.addownload.optimize.ICleanSpaceResultListener;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CleanSpaceHelper {
    public DownloadController mDownloadController;
    public DownloadEventConfig mDownloadEventConfig;
    public Handler mDownloadInfoChangeHandler;
    public DownloadModel mDownloadModel;
    public AtomicBoolean mIsHandled = new AtomicBoolean(false);
    public AtomicBoolean mDownloadActionCanceled = new AtomicBoolean(false);

    private void fetchApkSize(String str, NativeDownloadModel nativeDownloadModel, CommonDownloadHandler.IFetchApkSizeListener iFetchApkSizeListener) {
    }

    public static long getAvailableSize() {
        return ToolUtils.getExternalAvailableSpaceBytes(0L);
    }

    public boolean isDownloadActionCanceled() {
        return this.mDownloadActionCanceled.get();
    }

    public static long getLastScanSpaceSize() {
        if (GlobalInfo.getCleanManager() != null) {
            return GlobalInfo.getCleanManager().getLastScanSpaceSize();
        }
        return 0L;
    }

    public void setDownloadActionCanceled(boolean z) {
        this.mDownloadActionCanceled.set(z);
    }

    public CleanSpaceHelper(Handler handler) {
        this.mDownloadInfoChangeHandler = handler;
    }

    public static JSONObject getInstallExtJson(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("clean_space_install_params", str);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "getInstallExtJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void startScan(int i) {
        if (DownloadSettingUtils.cleanSpaceEnable(i) && GlobalInfo.getCleanManager() != null && GlobalInfo.getCleanManager().enableScan()) {
            GlobalInfo.getCleanManager().startScan();
        }
    }

    public static void cleanAppCache(NativeDownloadModel nativeDownloadModel) throws JSONException {
        long availableSize = getAvailableSize();
        if (GlobalInfo.getCleanManager() != null) {
            GlobalInfo.getCleanManager().clearStorageSpace();
        }
        ClearSpaceUtil.clearUnCompleteApk();
        ClearSpaceUtil.clearCompleteApk();
        if (DownloadSettingUtils.cleanAppCacheDir(nativeDownloadModel.getDownloadId())) {
            ClearSpaceUtil.clearAppCacheDir(GlobalInfo.getContext());
        }
        long availableSize2 = getAvailableSize();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(availableSize2 - availableSize));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "cle1appca", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("clean_quite_finish", jSONObject, nativeDownloadModel);
    }

    private long getContentLength(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if ("content-length".equalsIgnoreCase(key)) {
                        return Long.parseLong(value);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "gcon2len", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return 0L;
    }

    public static boolean tryShowInstallFailCleanDialog(final DownloadInfo downloadInfo, long j) {
        int id = downloadInfo.getId();
        boolean zHandleCleanSpace = false;
        if (!DownloadSettingUtils.cleanSpaceEnable(id)) {
            return false;
        }
        if (GlobalInfo.getCleanManager() != null && (zHandleCleanSpace = GlobalInfo.getCleanManager().handleCleanSpace(id, downloadInfo.getUrl(), false, j))) {
            DownloadOptimizationManager.getInstance().setCleanResultListener(downloadInfo.getUrl(), new ICleanSpaceResultListener() { // from class: com.ss.android.downloadlib.addownload.CleanSpaceHelper.5
                @Override // com.ss.android.downloadlib.addownload.optimize.ICleanSpaceResultListener
                public void onCleanSpaceEnd(boolean z, String str) throws JSONException {
                    NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
                    if (nativeModelByInfo == null) {
                        return;
                    }
                    CleanSpaceHelper.cleanAppCache(nativeModelByInfo);
                    AdEventHandler.getInstance().sendUnityEvent("clean_space_install", CleanSpaceHelper.getInstallExtJson("clean_space_success"), nativeModelByInfo);
                    int iStartViewIntent = AppDownloadUtils.startViewIntent(GlobalInfo.getContext(), downloadInfo.getId(), false);
                    nativeModelByInfo.setInstallAfterCleanSpace(true);
                    ModelManager.getInstance().putNativeModel(nativeModelByInfo);
                    if (iStartViewIntent == 1) {
                        AdEventHandler.getInstance().sendUnityEvent("clean_space_install", CleanSpaceHelper.getInstallExtJson("install_success"), nativeModelByInfo);
                    }
                    DownloadOptimizationManager.getInstance().removeCleanResultListener(downloadInfo.getUrl());
                }
            });
        }
        return zHandleCleanSpace;
    }

    public void setDownloadModelInfo(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        this.mDownloadModel = downloadModel;
        this.mDownloadEventConfig = downloadEventConfig;
        this.mDownloadController = downloadController;
    }

    private void sendQuiteCleanEvent(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, long j, long j2) throws JSONException {
        nativeDownloadModel.setDownloadFinishReason(ProfileManager.VERSION);
        SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(j2 - j));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "sendQuiteCleanEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("cleanspace_download_after_quite_clean", jSONObject, nativeDownloadModel);
    }

    private void sendSpaceNoEnoughEvent(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, long j, long j2) throws JSONException {
        try {
            jSONObject.putOpt("available_space", Long.valueOf(ToolUtils.getReportableSpaceMB(j2)));
            jSONObject.putOpt("apk_download_need_size", Long.valueOf(j));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "sendSpaceNoEnoughEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("clean_space_no_enough_for_download", jSONObject, nativeDownloadModel);
    }

    private boolean tryCleanStorageSpace(int i, NativeDownloadModel nativeDownloadModel, String str, long j) throws JSONException {
        if (!DownloadSettingUtils.cleanSpaceEnable(i)) {
            return false;
        }
        if (GlobalInfo.getCleanManager() != null) {
            return GlobalInfo.getCleanManager().handleCleanSpace(i, str, true, j);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_dialog_result", 3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "tryCleanStorageSpace", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("cleanspace_window_show", jSONObject, nativeDownloadModel);
        return false;
    }

    public void handleSpaceBeforeDownload(final int i, final long j, long j2, final CommonDownloadHandler.DownloadInvoker downloadInvoker) {
        this.mDownloadActionCanceled.set(false);
        if (downloadInvoker == null) {
            return;
        }
        if (DownloadSettingUtils.cleanSpaceEnable(i) && DownloadSettingUtils.cleanSpaceBeforeDownloadSwitch(i)) {
            long fetchApkHeadTimeout = DownloadSettingUtils.getFetchApkHeadTimeout(i);
            this.mIsHandled.set(false);
            final String downloadUrl = this.mDownloadModel.getDownloadUrl();
            NativeDownloadModel nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(downloadUrl);
            if (nativeModelByUrl == null) {
                nativeModelByUrl = new NativeDownloadModel(this.mDownloadModel, this.mDownloadEventConfig, this.mDownloadController, 0);
                ModelManager.getInstance().putNativeModel(nativeModelByUrl);
            }
            nativeModelByUrl.setHandleNoEnoughSpaceDownload(false);
            if (GlobalInfo.getCleanManager() != null) {
                GlobalInfo.getCleanManager().setModelId(nativeModelByUrl.getId());
            }
            DownloadOptimizationManager.getInstance().removeCleanResultListener(nativeModelByUrl.getDownloadUrl());
            boolean zFetchApkSizeSwitch = DownloadSettingUtils.fetchApkSizeSwitch(i);
            if (j2 > 0) {
                handleStorageSpace(i, downloadUrl, j2, nativeModelByUrl, j, downloadInvoker);
            } else if (zFetchApkSizeSwitch) {
                final NativeDownloadModel nativeDownloadModel = nativeModelByUrl;
                fetchApkSize(downloadUrl, nativeModelByUrl, new CommonDownloadHandler.IFetchApkSizeListener() { // from class: com.ss.android.downloadlib.addownload.CleanSpaceHelper.1
                    @Override // com.ss.android.downloadlib.addownload.CommonDownloadHandler.IFetchApkSizeListener
                    public void onFetchEnd(long j3) throws JSONException {
                        CleanSpaceHelper.this.handleStorageSpace(i, downloadUrl, j3, nativeDownloadModel, j, downloadInvoker);
                    }
                });
            } else {
                fetchApkHeadTimeout = 0;
            }
            this.mDownloadInfoChangeHandler.postDelayed(new Runnable() { // from class: com.ss.android.downloadlib.addownload.CleanSpaceHelper.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (CleanSpaceHelper.this.mIsHandled.get()) {
                        return;
                    }
                    CleanSpaceHelper.this.mIsHandled.set(true);
                    downloadInvoker.invoke();
                }
            }, fetchApkHeadTimeout);
            return;
        }
        downloadInvoker.invoke();
    }

    public void handleStorageSpace(int i, String str, long j, final NativeDownloadModel nativeDownloadModel, long j2, final CommonDownloadHandler.DownloadInvoker downloadInvoker) throws JSONException {
        this.mIsHandled.set(true);
        if (j > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("apk_size", Long.valueOf(j));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.CleanSpaceHelper", "handleStorageSpace", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            long jLongValue = (Double.valueOf((DownloadSettingUtils.minInstallSize(i) + 1.0d) * j).longValue() + DownloadSettingUtils.getStorageMinSize(i)) - j2;
            long availableSize = getAvailableSize();
            if (availableSize < jLongValue) {
                sendSpaceNoEnoughEvent(nativeDownloadModel, jSONObject, jLongValue, availableSize);
                cleanAppCache(nativeDownloadModel);
                long availableSize2 = getAvailableSize();
                if (availableSize2 < jLongValue) {
                    nativeDownloadModel.setIsCleanSpaceBeforeDownload(true);
                    final String downloadUrl = nativeDownloadModel.getDownloadUrl();
                    DownloadOptimizationManager.getInstance().setCleanResultListener(downloadUrl, new ICleanSpaceResultListener() { // from class: com.ss.android.downloadlib.addownload.CleanSpaceHelper.3
                        @Override // com.ss.android.downloadlib.addownload.optimize.ICleanSpaceResultListener
                        public void onCleanSpaceEnd(boolean z, final String str2) {
                            CleanSpaceHelper.this.mDownloadInfoChangeHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.CleanSpaceHelper.3.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    nativeDownloadModel.setDownloadFinishReason(str2);
                                    SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                                    downloadInvoker.invoke();
                                }
                            });
                            DownloadOptimizationManager.getInstance().removeCleanResultListener(downloadUrl);
                        }
                    });
                    if (tryCleanStorageSpace(i, nativeDownloadModel, str, jLongValue)) {
                        nativeDownloadModel.setHandleNoEnoughSpaceDownload(true);
                        return;
                    }
                } else {
                    sendQuiteCleanEvent(nativeDownloadModel, jSONObject, availableSize, availableSize2);
                }
            }
        }
        this.mDownloadInfoChangeHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.CleanSpaceHelper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                downloadInvoker.invoke();
            }
        });
    }
}
