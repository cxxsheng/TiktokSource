package com.ss.android.downloadlib.addownload;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadRetainHelper {
    public static final String TAG = "DownloadRetainHelper";
    public volatile boolean hasNonSubjectiveUnFinishedPushTimePiece;
    public volatile boolean hasNonSubjectiveUnInstalledPushTimePiece;
    public volatile boolean hasUnFinishedPushTimePiece;
    public volatile boolean hasUnInstalledPushTimePiece;
    public volatile DownloadInfo nonSubjectiveUnInstalledModelPushedInToday;
    public volatile DownloadInfo nonSubjectiveUnfinishedModelPushedInToday;
    public volatile boolean spInit;
    public final ConcurrentHashMap<String, String> unFinishedPushRetainModels;
    public volatile DownloadInfo unInstalledModelPopUpInToday;
    public volatile DownloadInfo unInstalledModelPushedInToday;
    public final ConcurrentHashMap<String, String> unInstalledPushRetainModels;
    public volatile DownloadInfo unfinishedModelPopUpInToday;
    public volatile DownloadInfo unfinishedModelPushedInToday;

    public static class SingleTonHolder {
        public static DownloadRetainHelper INSTANCE = new DownloadRetainHelper();
    }

    public static DownloadRetainHelper getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void recoverUnFinishedPushRetainTimeStamp() {
        DownloadComponentManager.getInstance().submitDownloadRetainScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
                if (adSettingJson != null && adSettingJson.optInt("whether_unfinished_retain_push_per_download_record") == 1) {
                    DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.18.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_retain", 0);
                            if (spByName != null) {
                                try {
                                    String string = spByName.getString("unfinished_push_retain_models_timestamp", "");
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    String str = DownloadRetainHelper.TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("冷启后恢复，读sp得到的未下载完成models字符串为:");
                                    sb.append(string);
                                    tTDownloaderLogger.innerLogD(str, "recoverUnFinishedPushRetainTimeStamp", StringBuilderCache.release(sb));
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject = new JSONObject(string);
                                        Iterator<String> itKeys = jSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            String strOptString = jSONObject.optString(next, GeckoXAdapter.INVALID_BUCKET_ID);
                                            if (!TextUtils.equals(strOptString, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                                DownloadRetainHelper.this.tryRestartUnFinishedPushRetainRunnable(Long.parseLong(next), Long.parseLong(strOptString));
                                            }
                                        }
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadRetainHelper$18$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                    TTDownloaderMonitor.inst().monitorException(false, e, "unFinished retain recover exception");
                                }
                            }
                        }
                    });
                }
            }
        }, 15000L);
    }

    public void recoverUnInstalledPushRetainTimeStamp() {
        DownloadComponentManager.getInstance().submitDownloadRetainScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
                if (adSettingJson != null && adSettingJson.optInt("whether_uninstalled_retain_push_per_download_record") == 1) {
                    DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.19.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_retain", 0);
                            if (spByName != null) {
                                try {
                                    String string = spByName.getString("uninstalled_push_retain_models_timestamp", "");
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    String str = DownloadRetainHelper.TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("冷启后恢复，读sp得到的未安装models字符串为:");
                                    sb.append(string);
                                    tTDownloaderLogger.innerLogD(str, "recoverUnInstalledPushRetainTimeStamp", StringBuilderCache.release(sb));
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject = new JSONObject(string);
                                        Iterator<String> itKeys = jSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            String strOptString = jSONObject.optString(next, GeckoXAdapter.INVALID_BUCKET_ID);
                                            if (!TextUtils.equals(strOptString, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                                DownloadRetainHelper.this.tryRestartUnInstalledPushRetainRunnable(Long.parseLong(next), Long.parseLong(strOptString));
                                            }
                                        }
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadRetainHelper$19$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                    TTDownloaderMonitor.inst().monitorException(false, e, "unInstalled retain recover exception");
                                }
                            }
                        }
                    });
                }
            }
        }, 20000L);
    }

    public DownloadRetainHelper() {
        this.unFinishedPushRetainModels = new ConcurrentHashMap<>();
        this.unInstalledPushRetainModels = new ConcurrentHashMap<>();
    }

    public DownloadModel getUnfinishedModelForPopUp() {
        if (!DownloadSettingUtils.enablePopUpUnfinishedModel()) {
            return null;
        }
        final NativeDownloadModel[] nativeDownloadModelArr = new NativeDownloadModel[1];
        recoverUnFinishedRetainRecord(new IDownloadUnFinishedRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.9
            @Override // com.ss.android.downloadlib.addownload.IDownloadUnFinishedRetainOptCallback
            public void getUnFinishedRetainRecord() {
                if (DownloadRetainHelper.this.unfinishedModelPopUpInToday == null) {
                    nativeDownloadModelArr[0] = DownloadRetainHelper.this.getLatestUnFinishModelInToday();
                    if (nativeDownloadModelArr[0] != null) {
                        DownloadRetainHelper.this.saveUnFinishedPopUpModelInToday(r0.getDownloadId());
                        DownloadRetainHelper.this.unfinishedModelPopUpInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModelArr[0].getDownloadId());
                    }
                }
            }
        });
        NativeDownloadModel nativeDownloadModel = nativeDownloadModelArr[0];
        if (nativeDownloadModel == null) {
            return null;
        }
        return nativeDownloadModel.getModel();
    }

    public DownloadModel getUninstalledModelForPopUp() {
        if (!DownloadSettingUtils.enablePopUpUnInstalledModel()) {
            return null;
        }
        final NativeDownloadModel[] nativeDownloadModelArr = new NativeDownloadModel[1];
        recoverUnInstalledRetainRecord(new IDownloadUnInstalledRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.10
            @Override // com.ss.android.downloadlib.addownload.IDownloadUnInstalledRetainOptCallback
            public void getUnInstalledRetainRecord() {
                if (DownloadRetainHelper.this.unInstalledModelPopUpInToday == null) {
                    nativeDownloadModelArr[0] = DownloadRetainHelper.this.getLatestUnInstallModelInToday();
                    if (nativeDownloadModelArr[0] != null) {
                        DownloadRetainHelper.this.saveUnInstalledPopUpModelInToday(r0.getDownloadId());
                        DownloadRetainHelper.this.unInstalledModelPopUpInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModelArr[0].getDownloadId());
                    }
                }
            }
        });
        NativeDownloadModel nativeDownloadModel = nativeDownloadModelArr[0];
        if (nativeDownloadModel == null) {
            return null;
        }
        return nativeDownloadModel.getModel();
    }

    public DownloadModel getUnfinishedModelForPush() {
        if (DownloadSettingUtils.enablePushUnfinishedModel() && !this.hasUnFinishedPushTimePiece && !this.hasNonSubjectiveUnFinishedPushTimePiece) {
            final NativeDownloadModel[] nativeDownloadModelArr = new NativeDownloadModel[1];
            recoverUnFinishedRetainRecord(new IDownloadUnFinishedRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.7
                @Override // com.ss.android.downloadlib.addownload.IDownloadUnFinishedRetainOptCallback
                public void getUnFinishedRetainRecord() {
                    if (DownloadRetainHelper.this.unfinishedModelPushedInToday == null) {
                        nativeDownloadModelArr[0] = DownloadRetainHelper.this.getLatestUnFinishModelInToday();
                        NativeDownloadModel nativeDownloadModel = nativeDownloadModelArr[0];
                        if (nativeDownloadModel != null) {
                            if (nativeDownloadModel.isManualPaused()) {
                                DownloadRetainHelper.this.saveUnFinishedPushedModelInToday(nativeDownloadModelArr[0].getDownloadId());
                                DownloadRetainHelper.this.unfinishedModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModelArr[0].getDownloadId());
                            } else {
                                DownloadRetainHelper.this.saveNonSubjectiveUnFinishedPushedModelInToday(nativeDownloadModelArr[0].getDownloadId());
                                DownloadRetainHelper.this.nonSubjectiveUnfinishedModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModelArr[0].getDownloadId());
                            }
                        }
                    }
                }
            });
            NativeDownloadModel nativeDownloadModel = nativeDownloadModelArr[0];
            if (nativeDownloadModel != null) {
                return nativeDownloadModel.getModel();
            }
        }
        return null;
    }

    public DownloadModel getUninstalledModelForPush() {
        if (DownloadSettingUtils.enablePushUnInstalledModel() && !this.hasUnInstalledPushTimePiece && !this.hasNonSubjectiveUnInstalledPushTimePiece) {
            final NativeDownloadModel[] nativeDownloadModelArr = new NativeDownloadModel[1];
            recoverUnInstalledRetainRecord(new IDownloadUnInstalledRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.8
                @Override // com.ss.android.downloadlib.addownload.IDownloadUnInstalledRetainOptCallback
                public void getUnInstalledRetainRecord() {
                    if (DownloadRetainHelper.this.unInstalledModelPushedInToday == null) {
                        nativeDownloadModelArr[0] = DownloadRetainHelper.this.getLatestUnInstallModelInToday();
                        NativeDownloadModel nativeDownloadModel = nativeDownloadModelArr[0];
                        if (nativeDownloadModel != null) {
                            if (nativeDownloadModel.isManualUnInstalled()) {
                                DownloadRetainHelper.this.saveUnInstalledPushedModelInToday(nativeDownloadModelArr[0].getDownloadId());
                                DownloadRetainHelper.this.unInstalledModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModelArr[0].getDownloadId());
                            } else {
                                DownloadRetainHelper.this.saveNonSubjectiveUnInstalledPushedModelInToday(nativeDownloadModelArr[0].getDownloadId());
                                DownloadRetainHelper.this.nonSubjectiveUnInstalledModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModelArr[0].getDownloadId());
                            }
                        }
                    }
                }
            });
            NativeDownloadModel nativeDownloadModel = nativeDownloadModelArr[0];
            if (nativeDownloadModel != null) {
                return nativeDownloadModel.getModel();
            }
        }
        return null;
    }

    public String generateUnFinishedModelListString() {
        NativeDownloadModel nativeDownloadModel;
        StringBuilder sb = new StringBuilder();
        if (!this.unFinishedPushRetainModels.isEmpty()) {
            for (String str : this.unFinishedPushRetainModels.keySet()) {
                if (!TextUtils.isEmpty(str) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(Long.valueOf(str).longValue())) != null) {
                    sb.append(nativeDownloadModel.getPackageName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                return sb.substring(0, sb.length() - 1);
            }
        }
        return null;
    }

    public String generateUnInstalledModelListString() {
        NativeDownloadModel nativeDownloadModel;
        StringBuilder sb = new StringBuilder();
        if (!this.unInstalledPushRetainModels.isEmpty()) {
            for (String str : this.unInstalledPushRetainModels.keySet()) {
                if (!TextUtils.isEmpty(str) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(Long.valueOf(str).longValue())) != null) {
                    sb.append(nativeDownloadModel.getPackageName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                return sb.substring(0, sb.length() - 1);
            }
        }
        return null;
    }

    public NativeDownloadModel getLatestUnFinishModelInToday() {
        List<DownloadInfo> allDownloadInfo;
        NativeDownloadModel nativeModelByInfo;
        long todayMillis = ToolUtils.getTodayMillis();
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableReadDownloadInfoOpt() == 1) {
            allDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfosByFileExtension(".apk");
        } else {
            allDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getAllDownloadInfo();
        }
        NativeDownloadModel nativeDownloadModel = null;
        for (DownloadInfo downloadInfo : allDownloadInfo) {
            if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType()) && isPause(downloadInfo) && (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) != null && nativeModelByInfo.getDownloadPauseTimeStamp() > todayMillis) {
                todayMillis = nativeModelByInfo.getDownloadPauseTimeStamp();
                nativeDownloadModel = nativeModelByInfo;
            }
        }
        if (nativeDownloadModel == null) {
            return null;
        }
        return nativeDownloadModel;
    }

    public NativeDownloadModel getLatestUnInstallModelInToday() {
        List<DownloadInfo> allDownloadInfo;
        NativeDownloadModel nativeModelByInfo;
        long todayMillis = ToolUtils.getTodayMillis();
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableReadDownloadInfoOpt() == 1) {
            allDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfosByFileExtension(".apk");
        } else {
            allDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getAllDownloadInfo();
        }
        NativeDownloadModel nativeDownloadModel = null;
        for (DownloadInfo downloadInfo : allDownloadInfo) {
            if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType()) && (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) != null && isUnInstalled(downloadInfo, nativeModelByInfo.getModel()) && nativeModelByInfo.getDownloadFinishTimeStamp() > todayMillis) {
                todayMillis = nativeModelByInfo.getDownloadFinishTimeStamp();
                nativeDownloadModel = nativeModelByInfo;
            }
        }
        if (nativeDownloadModel == null) {
            return null;
        }
        return nativeDownloadModel;
    }

    public boolean isPause(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.getStatus() != -2) {
            return false;
        }
        return true;
    }

    public void saveNonSubjectiveUnFinishedPushedModelInToday(final long j) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_download_retain", 0).edit();
                editorEdit.putString("unfinished_non_subjective_unfinished_pushed_id", String.valueOf(j));
                editorEdit.putString("unfinished_non_subjective_unfinished_pushed_update_time", String.valueOf(ToolUtils.getTodayMillis()));
                editorEdit.apply();
            }
        });
    }

    public void saveNonSubjectiveUnInstalledPushedModelInToday(final long j) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_download_retain", 0).edit();
                editorEdit.putString("unfinished_non_subjective_uninstalled_pushed_id", String.valueOf(j));
                editorEdit.putString("unfinished_non_subjective_uninstalled_pushed_update_time", String.valueOf(ToolUtils.getTodayMillis()));
                editorEdit.apply();
            }
        });
    }

    public void saveUnFinishedPopUpModelInToday(final long j) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_download_retain", 0).edit();
                editorEdit.putString("unfinished_pop_up_id", String.valueOf(j));
                editorEdit.putString("unfinished_pop_up_update_time", String.valueOf(ToolUtils.getTodayMillis()));
                editorEdit.apply();
            }
        });
    }

    public void saveUnFinishedPushedModelInToday(final long j) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_download_retain", 0).edit();
                editorEdit.putString("unfinished_pushed_id", String.valueOf(j));
                editorEdit.putString("unfinished_pushed_update_time", String.valueOf(ToolUtils.getTodayMillis()));
                editorEdit.apply();
            }
        });
    }

    public void saveUnInstalledPopUpModelInToday(final long j) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_download_retain", 0).edit();
                editorEdit.putString("uninstalled_pop_up_id", String.valueOf(j));
                editorEdit.putString("uninstalled_pop_up_update_time", String.valueOf(ToolUtils.getTodayMillis()));
                editorEdit.apply();
            }
        });
    }

    public void saveUnInstalledPushedModelInToday(final long j) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("sp_download_retain", 0).edit();
                editorEdit.putString("uninstalled_pushed_id", String.valueOf(j));
                editorEdit.putString("uninstalled_pushed_update_time", String.valueOf(ToolUtils.getTodayMillis()));
                editorEdit.apply();
            }
        });
    }

    public void recoverUnFinishedRetainRecord(final IDownloadUnFinishedRetainOptCallback iDownloadUnFinishedRetainOptCallback) {
        if (iDownloadUnFinishedRetainOptCallback != null) {
            if (this.spInit) {
                iDownloadUnFinishedRetainOptCallback.getUnFinishedRetainRecord();
            }
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson.optInt("unfinished_retain_with_push") == 1 || adSettingJson.optInt("uninstalled_retain_with_push") == 1) {
                DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.20
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws NumberFormatException {
                        String strValueOf = String.valueOf(ToolUtils.getTodayMillis());
                        if (TextUtils.isEmpty(strValueOf)) {
                            return;
                        }
                        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                        String str = DownloadRetainHelper.TAG;
                        tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", "正式开始恢复天维度频控策略的记录");
                        SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_retain", 0);
                        String string = spByName.getString("unfinished_pushed_update_time", "0");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("主观未下载完成任务时间记录:");
                        sb.append(string);
                        tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb));
                        if (strValueOf.equals(string)) {
                            int i = Integer.parseInt(spByName.getString("uninstalled_pushed_id", "0"));
                            if (i == 0) {
                                tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", "主观暂停,恢复数据,downloadId为0");
                            }
                            DownloadRetainHelper.this.unfinishedModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
                            if (DownloadRetainHelper.this.unfinishedModelPushedInToday == null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("主观暂停,恢复数据,用downloadId:");
                                sb2.append(i);
                                sb2.append("获取downloadInfo为空");
                                tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb2));
                            } else {
                                tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", "主观暂停，为unfinishedModelPushedInToday注入了DownloadInfo信息");
                            }
                        }
                        String string2 = spByName.getString("unfinished_non_subjective_unfinished_pushed_update_time", "0");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("非主观未下载完成任务时间记录");
                        sb3.append(string2);
                        tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb3));
                        if (strValueOf.equals(string2)) {
                            int i2 = Integer.parseInt(spByName.getString("unfinished_non_subjective_unfinished_pushed_id", "0"));
                            if (i2 == 0) {
                                tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", "非主观暂停,恢复数据,downloadId为0");
                            }
                            DownloadRetainHelper.this.nonSubjectiveUnfinishedModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i2);
                            if (DownloadRetainHelper.this.nonSubjectiveUnfinishedModelPushedInToday == null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("非主观暂停,恢复数据,用downloadId:");
                                sb4.append(i2);
                                sb4.append("获取downloadInfo为空");
                                tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", StringBuilderCache.release(sb4));
                            } else {
                                tTDownloaderLogger.innerLogD(str, "recoverUnFinishedRetainRecord", "非主观暂停，为nonSubjectiveUnfinishedModelPushedInToday注入了DownloadInfo信息");
                            }
                        }
                        if (strValueOf.equals(spByName.getString("unfinished_pop_up_update_time", "0"))) {
                            int i3 = Integer.parseInt(spByName.getString("unfinished_pop_up_id", "0"));
                            DownloadRetainHelper.this.unfinishedModelPopUpInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i3);
                        }
                        DownloadRetainHelper.this.spInit = true;
                        iDownloadUnFinishedRetainOptCallback.getUnFinishedRetainRecord();
                    }
                });
            }
        }
    }

    public void recoverUnInstalledRetainRecord(final IDownloadUnInstalledRetainOptCallback iDownloadUnInstalledRetainOptCallback) {
        if (this.spInit) {
            iDownloadUnInstalledRetainOptCallback.getUnInstalledRetainRecord();
        }
        JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
        if ((adSettingJson != null && adSettingJson.optInt("unfinished_retain_with_push") == 1) || adSettingJson.optInt("uninstalled_retain_with_push") == 1) {
            DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.21
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws NumberFormatException {
                    String strValueOf = String.valueOf(ToolUtils.getTodayMillis());
                    if (TextUtils.isEmpty(strValueOf)) {
                        return;
                    }
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    String str = DownloadRetainHelper.TAG;
                    tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", "正式开始恢复天维度频控策略的记录");
                    SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_retain", 0);
                    String string = spByName.getString("uninstalled_pushed_update_time", "0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("主观未安装完成时间记录为:");
                    sb.append(string);
                    tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", StringBuilderCache.release(sb));
                    if (strValueOf.equals(string)) {
                        int i = Integer.parseInt(spByName.getString("uninstalled_pushed_id", "0"));
                        if (i == 0) {
                            tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", "主观取消安装,恢复数据,downloadId为0");
                        }
                        DownloadRetainHelper.this.unInstalledModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
                        if (DownloadRetainHelper.this.unInstalledModelPushedInToday == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("主观取消安装,恢复数据,用downloadId:");
                            sb2.append(i);
                            sb2.append("获取downloadInfo为空");
                            tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", StringBuilderCache.release(sb2));
                        } else {
                            tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", "主观取消安装，为unInstalledModelPushedInToday注入了DownloadInfo信息");
                        }
                    }
                    String string2 = spByName.getString("unfinished_non_subjective_uninstalled_pushed_update_time", "0");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("非主观未安装完成时间记录为:");
                    sb3.append(string2);
                    tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", StringBuilderCache.release(sb3));
                    if (strValueOf.equals(string2)) {
                        int i2 = Integer.parseInt(spByName.getString("unfinished_non_subjective_uninstalled_pushed_id", "0"));
                        if (i2 == 0) {
                            tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", "非主观取消安装,恢复数据,downloadId为0");
                        }
                        DownloadRetainHelper.this.nonSubjectiveUnInstalledModelPushedInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i2);
                        if (DownloadRetainHelper.this.unfinishedModelPushedInToday == null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("非主观取消安装,恢复数据,用downloadId:");
                            sb4.append(i2);
                            sb4.append("获取downloadInfo为空");
                            tTDownloaderLogger.innerLogD(str, "recoverUnInstalledRetainRecord", StringBuilderCache.release(sb4));
                        }
                    }
                    if (strValueOf.equals(spByName.getString("uninstalled_pop_up_update_time", "0"))) {
                        int i3 = Integer.parseInt(spByName.getString("uninstalled_pop_up_id", "0"));
                        DownloadRetainHelper.this.unInstalledModelPopUpInToday = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i3);
                    }
                    DownloadRetainHelper.this.spInit = true;
                    iDownloadUnInstalledRetainOptCallback.getUnInstalledRetainRecord();
                }
            });
        }
    }

    private void saveUnFinishedRetainTimeStamp(NativeDownloadModel nativeDownloadModel) {
        String strValueOf = String.valueOf(nativeDownloadModel.getId());
        if (!this.unFinishedPushRetainModels.containsKey(strValueOf)) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "saveUnFinishedRetainTimeStamp", "---执行添加操作---");
            this.unFinishedPushRetainModels.put(strValueOf, String.valueOf(System.currentTimeMillis()));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.unFinishedPushRetainModels));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---进行添加未下载完成记录操作后的整体记录");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD(str, "saveUnFinishedRetainTimeStamp", StringBuilderCache.release(sb));
            recordRetainTimeStamp(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "unfinished_push_retain_models_timestamp");
        }
    }

    private void saveUnInstalledRetainTimeStamp(NativeDownloadModel nativeDownloadModel) {
        String strValueOf = String.valueOf(nativeDownloadModel.getId());
        if (!this.unInstalledPushRetainModels.containsKey(strValueOf)) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "saveUnInstalledRetainTimeStamp", "---执行添加操作---");
            this.unInstalledPushRetainModels.put(strValueOf, String.valueOf(System.currentTimeMillis()));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.unInstalledPushRetainModels));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---进行添加未安装完成记录操作后的整体记录");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD(str, "saveUnInstalledRetainTimeStamp", StringBuilderCache.release(sb));
            recordRetainTimeStamp(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "uninstalled_push_retain_models_timestamp");
        }
    }

    public void removeUnFinishedRetainTimeStamp(NativeDownloadModel nativeDownloadModel) {
        String strValueOf = String.valueOf(nativeDownloadModel.getId());
        if (!this.unFinishedPushRetainModels.isEmpty() && this.unFinishedPushRetainModels.containsKey(strValueOf)) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "removeUnFinishedRetainTimeStamp", "---执行删除操作---");
            this.unFinishedPushRetainModels.remove(strValueOf);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.unFinishedPushRetainModels));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---进行删除未下载完成记录操作后的整体记录");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD(str, "removeUnFinishedRetainTimeStamp", StringBuilderCache.release(sb));
            recordRetainTimeStamp(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "unfinished_push_retain_models_timestamp");
        }
    }

    public void removeUnInstalledRetainTimeStamp(NativeDownloadModel nativeDownloadModel) {
        String strValueOf = String.valueOf(nativeDownloadModel.getId());
        if (!this.unInstalledPushRetainModels.isEmpty() && this.unInstalledPushRetainModels.containsKey(strValueOf)) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "removeUnInstalledRetainTimeStamp", "---执行删除操作---");
            this.unInstalledPushRetainModels.remove(strValueOf);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.unInstalledPushRetainModels));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---进行删除未安装完成记录操作后的整体记录");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD(str, "removeUnInstalledRetainTimeStamp", StringBuilderCache.release(sb));
            recordRetainTimeStamp(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "uninstalled_push_retain_models_timestamp");
        }
    }

    private void recordRetainTimeStamp(final String str, final String str2) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_download_retain", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.putString(str2, str);
                    editorEdit.apply();
                }
            }
        });
    }

    public boolean isUnInstalled(DownloadInfo downloadInfo, DownloadModel downloadModel) {
        if (downloadInfo == null || downloadModel == null || downloadInfo.getStatus() != -3 || ToolUtils.isInstalledApp(downloadModel)) {
            return false;
        }
        return true;
    }

    public void delayNotifyInstallDownload(final DownloadModel downloadModel, final DownloadInfo downloadInfo) {
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("uninstalled_retain_with_push", 0) == 0) {
            return;
        }
        final long jOptLong = DownloadSettingUtils.getSetting(downloadModel).optLong("uninstalled_push_delay_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("whether_uninstalled_retain_push_per_download_record", 0) == 1) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "delayNotifyInstallDownload", "---走入每天每个下载任务可以弹一次push的逻辑");
            delayNotifyInstallDownloadPerRecord(downloadModel, downloadInfo, jOptLong);
        } else {
            recoverUnInstalledRetainRecord(new IDownloadUnInstalledRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.4
                @Override // com.ss.android.downloadlib.addownload.IDownloadUnInstalledRetainOptCallback
                public void getUnInstalledRetainRecord() {
                    DownloadRetainHelper.this.realDelayNotifyInstallDownload(downloadModel, downloadInfo, jOptLong);
                }
            });
        }
    }

    public void tryRestartUnFinishedPushRetainRunnable(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("冷启后距离开始未下载完成检测的时间为:");
        sb.append(jCurrentTimeMillis);
        tTDownloaderLogger.innerLogD(str, "tryRestartUnFinishedPushRetainRunnable", StringBuilderCache.release(sb));
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("whether_unfinished_retain_push_per_download_record", 0) == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("检测的任务为:");
            sb2.append(nativeDownloadModel.getAppName());
            tTDownloaderLogger.innerLogD(str, "tryRestartUnFinishedPushRetainRunnable", StringBuilderCache.release(sb2));
            long jOptLong = DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("unfinished_push_delay_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
            if ((jCurrentTimeMillis - jOptLong > 0 || (jOptLong > jCurrentTimeMillis && jOptLong - jCurrentTimeMillis < 60000)) && downloadInfo != null) {
                delayNotifyResumeDownloadPerRecord(nativeDownloadModel.getModel(), downloadInfo, nativeDownloadModel.isManualPaused(), 60000L);
            } else {
                delayNotifyResumeDownloadPerRecord(nativeDownloadModel.getModel(), downloadInfo, nativeDownloadModel.isManualPaused(), jOptLong - jCurrentTimeMillis);
            }
        }
    }

    public void tryRestartUnInstalledPushRetainRunnable(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("冷启后距离未安装完成开始检测的时间为:");
        sb.append(jCurrentTimeMillis);
        tTDownloaderLogger.innerLogD(str, "tryRestartUnInstalledPushRetainRunnable", StringBuilderCache.release(sb));
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("whether_uninstalled_retain_push_per_download_record", 0) == 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("检测的任务为:");
            sb2.append(nativeDownloadModel.getAppName());
            tTDownloaderLogger.innerLogD(str, "tryRestartUnInstalledPushRetainRunnable", StringBuilderCache.release(sb2));
            long jOptLong = DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("uninstalled_push_delay_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
            if ((jCurrentTimeMillis - jOptLong > 0 || (jOptLong > jCurrentTimeMillis && jOptLong - jCurrentTimeMillis < 60000)) && downloadInfo != null) {
                delayNotifyInstallDownloadPerRecord(nativeDownloadModel.getModel(), downloadInfo, 60000L);
            } else {
                delayNotifyInstallDownloadPerRecord(nativeDownloadModel.getModel(), downloadInfo, jOptLong - jCurrentTimeMillis);
            }
        }
    }

    private void delayNotifyInstallDownloadPerRecord(final DownloadModel downloadModel, final DownloadInfo downloadInfo, long j) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "delayNotifyInstallDownloadPerRecord", "---开始正式以下载任务维度，检测跳安装页面行为---");
        final long todayMillis = ToolUtils.getTodayMillis();
        final NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo != null && downloadInfo != null) {
            if (nativeModelByInfo.isCheckingUnInstalledRetain()) {
                tTDownloaderLogger.innerLogD(str, "delayNotifyInstallDownloadPerRecord", "---正在延时检测中，检测结束---");
                return;
            }
            if (nativeModelByInfo.getUnInstalledPushRetainTimeStamp() != todayMillis && nativeModelByInfo.getUnFinishedPushRetainTimeStamp() != todayMillis) {
                nativeModelByInfo.setCheckingUnInstalledRetain(true);
                saveUnInstalledRetainTimeStamp(nativeModelByInfo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("延时检测时间为:");
                sb.append(j);
                tTDownloaderLogger.innerLogD(str, "delayNotifyInstallDownloadPerRecord", StringBuilderCache.release(sb));
                DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        nativeModelByInfo.setCheckingUnInstalledRetain(false);
                        if (GlobalInfo.getDownloadPushFactory() == null) {
                            TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "delayNotifyInstallDownloadPerRecord", "---未注入能力，不弹push---");
                            return;
                        }
                        if (DownloadRetainHelper.this.isUnInstalled(downloadInfo, downloadModel)) {
                            JSONObject jSONObject = new JSONObject();
                            long unInstalledPushRetainTimeStamp = nativeModelByInfo.getUnInstalledPushRetainTimeStamp();
                            long j2 = todayMillis;
                            if (unInstalledPushRetainTimeStamp != j2) {
                                nativeModelByInfo.setUnInstalledPushRetainTimeStamp(j2);
                                if (TextUtils.isEmpty(downloadModel.getAppIcon())) {
                                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "delayNotifyInstallDownloadPerRecord", "---model内传入的appIcon为空---");
                                }
                                if (nativeModelByInfo.isManualUnInstalled() && GlobalInfo.getDownloadPushFactory().pushUnInstalledMessage(downloadModel)) {
                                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                    String str2 = DownloadRetainHelper.TAG;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("---弹主观未安装push(per下载任务的)，弹push时间为：");
                                    sb2.append(System.currentTimeMillis());
                                    tTDownloaderLogger2.innerLogD(str2, "delayNotifyInstallDownloadPerRecord", StringBuilderCache.release(sb2));
                                    ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                    ToolUtils.safePut(jSONObject, "uninstalled_model_list_string", DownloadRetainHelper.this.generateUnInstalledModelListString());
                                    AdEventHandler.getInstance().sendUserEvent("bdal_download_uninstalled_push_per_download_retain", null, ModelManager.getInstance().getNativeModelByInfo(downloadInfo));
                                } else if (!nativeModelByInfo.isManualUnInstalled() && GlobalInfo.getDownloadPushFactory().pushNonSubjectiveUnInstalledMessage(downloadModel)) {
                                    TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                                    String str3 = DownloadRetainHelper.TAG;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("---弹非主观未安装push(per下载任务的)，弹push时间为：");
                                    sb3.append(System.currentTimeMillis());
                                    tTDownloaderLogger3.innerLogD(str3, "delayNotifyInstallDownloadPerRecord", StringBuilderCache.release(sb3));
                                    ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                    ToolUtils.safePut(jSONObject, "uninstalled_model_list_string", DownloadRetainHelper.this.generateUnInstalledModelListString());
                                    AdEventHandler.getInstance().sendUserEvent("bdal_download_non_subjective_uninstalled_push_per_download_retain", null, ModelManager.getInstance().getNativeModelByInfo(downloadInfo));
                                }
                                SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
                                return;
                            }
                            return;
                        }
                        DownloadRetainHelper.this.removeUnInstalledRetainTimeStamp(nativeModelByInfo);
                    }
                }, j);
                return;
            }
            tTDownloaderLogger.innerLogD(str, "delayNotifyInstallDownloadPerRecord", "---当前任务当天已经发过push了(未下载完成和未安装完成都算)，不能再发了---");
            return;
        }
        tTDownloaderLogger.innerLogD(str, "delayNotifyInstallDownloadPerRecord", "---无法获取NativeDownloadModel / downloadInfo，缺少关键数据，检测结束---");
    }

    public void delayNotifyResumeDownload(final DownloadModel downloadModel, final DownloadInfo downloadInfo, final boolean z) {
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("unfinished_retain_with_push", 0) == 0) {
            return;
        }
        final long jOptLong = DownloadSettingUtils.getSetting(downloadModel).optLong("unfinished_push_delay_time", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("whether_unfinished_retain_push_per_download_record", 0) == 1) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "delayNotifyResumeDownload", "---走入每天每个下载任务可以弹一次push的逻辑");
            delayNotifyResumeDownloadPerRecord(downloadModel, downloadInfo, z, jOptLong);
        } else {
            recoverUnFinishedRetainRecord(new IDownloadUnFinishedRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.1
                @Override // com.ss.android.downloadlib.addownload.IDownloadUnFinishedRetainOptCallback
                public void getUnFinishedRetainRecord() {
                    DownloadRetainHelper.this.realDelayNotifyResumeDownload(downloadModel, downloadInfo, z, jOptLong);
                }
            });
        }
    }

    public void realDelayNotifyInstallDownload(final DownloadModel downloadModel, final DownloadInfo downloadInfo, long j) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "realDelayNotifyInstallDownload", "---开始正式检测未安装行为---");
        if (ModelManager.getInstance().getNativeModelByInfo(downloadInfo) != null && downloadInfo != null) {
            if (this.unInstalledModelPushedInToday == null && this.nonSubjectiveUnInstalledModelPushedInToday == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("---延时检测时间为---");
                sb.append(j);
                tTDownloaderLogger.innerLogD(str, "realDelayNotifyInstallDownload", StringBuilderCache.release(sb));
                this.hasUnInstalledPushTimePiece = true;
                this.hasNonSubjectiveUnInstalledPushTimePiece = true;
                DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        if (DownloadRetainHelper.this.unInstalledModelPushedInToday == null && DownloadRetainHelper.this.nonSubjectiveUnInstalledModelPushedInToday == null && downloadInfo != null && GlobalInfo.getDownloadPushFactory() != null) {
                            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
                            if (DownloadRetainHelper.this.isUnInstalled(downloadInfo, downloadModel)) {
                                if (TextUtils.isEmpty(downloadModel.getAppIcon())) {
                                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "realDelayNotifyInstallDownload", "---model内传入的appIcon为空---");
                                }
                                JSONObject jSONObject = new JSONObject();
                                if (nativeModelByInfo != null && !nativeModelByInfo.isManualUnInstalled() && DownloadRetainHelper.this.unInstalledModelPushedInToday == null && GlobalInfo.getDownloadPushFactory().pushNonSubjectiveUnInstalledMessage(downloadModel)) {
                                    DownloadRetainHelper.this.hasNonSubjectiveUnInstalledPushTimePiece = false;
                                    DownloadRetainHelper.this.nonSubjectiveUnInstalledModelPushedInToday = downloadInfo;
                                    DownloadRetainHelper.this.saveNonSubjectiveUnInstalledPushedModelInToday(downloadInfo.getId());
                                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                    String str2 = DownloadRetainHelper.TAG;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("---弹非主观取消安装push，弹push时间为：");
                                    sb2.append(System.currentTimeMillis());
                                    tTDownloaderLogger2.innerLogD(str2, "realDelayNotifyInstallDownload", StringBuilderCache.release(sb2));
                                    ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                    AdEventHandler.getInstance().sendUserEvent("bdal_non_subjective_download_uninstalled_push_retain", jSONObject, nativeModelByInfo);
                                    return;
                                }
                                if (DownloadRetainHelper.this.nonSubjectiveUnInstalledModelPushedInToday != null || !nativeModelByInfo.isManualUnInstalled() || !GlobalInfo.getDownloadPushFactory().pushUnInstalledMessage(downloadModel)) {
                                    return;
                                }
                                DownloadRetainHelper.this.hasUnInstalledPushTimePiece = false;
                                DownloadRetainHelper.this.unInstalledModelPushedInToday = downloadInfo;
                                DownloadRetainHelper.this.saveUnInstalledPushedModelInToday(downloadInfo.getId());
                                TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                                String str3 = DownloadRetainHelper.TAG;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("---弹主观取消安装push，弹push时间为：");
                                sb3.append(System.currentTimeMillis());
                                tTDownloaderLogger3.innerLogD(str3, "realDelayNotifyInstallDownload", StringBuilderCache.release(sb3));
                                ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                AdEventHandler.getInstance().sendUnityEvent("download_uninstalled_push_retain", downloadModel.getId());
                                AdEventHandler.getInstance().sendUserEvent("bdal_download_uninstalled_push_retain", jSONObject, nativeModelByInfo);
                                return;
                            }
                            return;
                        }
                        TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "realDelayNotifyInstallDownload", "---已有数据或未注入能力，不弹push---");
                    }
                }, j);
                return;
            }
            tTDownloaderLogger.innerLogD(str, "realDelayNotifyInstallDownload", "---已有弹push记录，不弹push---");
            return;
        }
        tTDownloaderLogger.innerLogD(str, "realDelayNotifyInstallDownload", "---无法获取NativeDownloadModel / downloadInfo，缺少关键数据，检测结束---");
    }

    public void realDelayNotifyResumeDownload(final DownloadModel downloadModel, final DownloadInfo downloadInfo, final boolean z, long j) {
        if (ModelManager.getInstance().getNativeModelByInfo(downloadInfo) != null && downloadInfo != null) {
            if (this.unfinishedModelPushedInToday == null && this.nonSubjectiveUnfinishedModelPushedInToday == null) {
                this.hasUnFinishedPushTimePiece = true;
                this.hasNonSubjectiveUnFinishedPushTimePiece = true;
                DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        if (DownloadRetainHelper.this.unfinishedModelPushedInToday == null && DownloadRetainHelper.this.nonSubjectiveUnfinishedModelPushedInToday == null && downloadInfo != null && GlobalInfo.getDownloadPushFactory() != null) {
                            if (DownloadRetainHelper.this.isPause(downloadInfo)) {
                                if (TextUtils.isEmpty(downloadModel.getAppIcon())) {
                                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "realDelayNotifyResumeDownload", "---model内传入的appIcon为空---");
                                }
                                JSONObject jSONObject = new JSONObject();
                                if (z && DownloadRetainHelper.this.nonSubjectiveUnfinishedModelPushedInToday == null && GlobalInfo.getDownloadPushFactory().pushUnfinishedMessage(downloadModel)) {
                                    DownloadRetainHelper.this.hasUnFinishedPushTimePiece = false;
                                    DownloadRetainHelper.this.unfinishedModelPushedInToday = downloadInfo;
                                    DownloadRetainHelper.this.saveUnFinishedPushedModelInToday(downloadInfo.getId());
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    String str = DownloadRetainHelper.TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("---弹主观暂停push，弹push时间为：");
                                    sb.append(System.currentTimeMillis());
                                    tTDownloaderLogger.innerLogD(str, "realDelayNotifyResumeDownload", StringBuilderCache.release(sb));
                                    ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                    AdEventHandler.getInstance().sendUnityEvent("download_unfinished_push_retain", downloadModel.getId());
                                    AdEventHandler.getInstance().sendUserEvent("bdal_download_unfinished_push_retain", jSONObject, ModelManager.getInstance().getNativeModelByInfo(downloadInfo));
                                    return;
                                }
                                if (z || DownloadRetainHelper.this.unfinishedModelPushedInToday != null || !GlobalInfo.getDownloadPushFactory().pushNonSubjectiveUnfinishedMessage(downloadModel)) {
                                    return;
                                }
                                DownloadRetainHelper.this.hasNonSubjectiveUnFinishedPushTimePiece = false;
                                DownloadRetainHelper.this.nonSubjectiveUnfinishedModelPushedInToday = downloadInfo;
                                DownloadRetainHelper.this.saveNonSubjectiveUnFinishedPushedModelInToday(downloadInfo.getId());
                                TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                String str2 = DownloadRetainHelper.TAG;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("---弹非主观暂停push，弹push时间为：");
                                sb2.append(System.currentTimeMillis());
                                tTDownloaderLogger2.innerLogD(str2, "realDelayNotifyResumeDownload", StringBuilderCache.release(sb2));
                                ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                AdEventHandler.getInstance().sendUserEvent("bdal_non_subjective_download_unfinished_push_retain", jSONObject, ModelManager.getInstance().getNativeModelByInfo(downloadInfo));
                                return;
                            }
                            return;
                        }
                        TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "realDelayNotifyResumeDownload", "---已有数据或未注入能力，不弹push---");
                    }
                }, j);
                return;
            }
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realDelayNotifyResumeDownload", "---已有弹push记录，不弹push---");
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realDelayNotifyResumeDownload", "---无法获取NativeDownloadModel / downloadInfo，缺少关键数据，检测结束---");
    }

    private void delayNotifyResumeDownloadPerRecord(final DownloadModel downloadModel, final DownloadInfo downloadInfo, final boolean z, long j) {
        final long todayMillis = ToolUtils.getTodayMillis();
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "delayNotifyResumeDownloadPerRecord", "---开始正式以下载任务维度，检测暂停行为---");
        final NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo != null && downloadInfo != null) {
            if (nativeModelByInfo.isCheckingUnFinishedRetain()) {
                tTDownloaderLogger.innerLogD(str, "delayNotifyResumeDownloadPerRecord", "---正在延时检测中，检测结束---");
                return;
            }
            if (nativeModelByInfo.getUnFinishedPushRetainTimeStamp() != todayMillis && nativeModelByInfo.getUnInstalledPushRetainTimeStamp() != todayMillis) {
                nativeModelByInfo.setCheckingUnFinishedRetain(true);
                saveUnFinishedRetainTimeStamp(nativeModelByInfo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("延时检测时间为:");
                sb.append(j);
                tTDownloaderLogger.innerLogD(str, "delayNotifyResumeDownloadPerRecord", StringBuilderCache.release(sb));
                DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadRetainHelper.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        nativeModelByInfo.setCheckingUnFinishedRetain(false);
                        if (GlobalInfo.getDownloadPushFactory() == null) {
                            TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "delayNotifyResumeDownloadPerRecord", "---未注入能力，不弹push---");
                            return;
                        }
                        if (DownloadRetainHelper.this.isPause(downloadInfo)) {
                            JSONObject jSONObject = new JSONObject();
                            long unFinishedPushRetainTimeStamp = nativeModelByInfo.getUnFinishedPushRetainTimeStamp();
                            long j2 = todayMillis;
                            if (unFinishedPushRetainTimeStamp != j2) {
                                nativeModelByInfo.setUnFinishedPushRetainTimeStamp(j2);
                                if (TextUtils.isEmpty(downloadModel.getAppIcon())) {
                                    TTDownloaderLogger.INSTANCE.innerLogD(DownloadRetainHelper.TAG, "delayNotifyResumeDownloadPerRecord", "---model内传入的appIcon为空---");
                                }
                                if (z && GlobalInfo.getDownloadPushFactory().pushUnfinishedMessage(downloadModel)) {
                                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                    String str2 = DownloadRetainHelper.TAG;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("---弹主观暂停push(per下载任务的)，弹push时间为：");
                                    sb2.append(System.currentTimeMillis());
                                    tTDownloaderLogger2.innerLogD(str2, "delayNotifyResumeDownloadPerRecord", StringBuilderCache.release(sb2));
                                    ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                    ToolUtils.safePut(jSONObject, "unfinished_model_list_string", DownloadRetainHelper.this.generateUnFinishedModelListString());
                                    AdEventHandler.getInstance().sendUserEvent("bdal_download_unfinished_push_per_download_retain", jSONObject, ModelManager.getInstance().getNativeModelByInfo(downloadInfo));
                                } else if (!z && GlobalInfo.getDownloadPushFactory().pushNonSubjectiveUnfinishedMessage(downloadModel)) {
                                    TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                                    String str3 = DownloadRetainHelper.TAG;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("---弹非主观暂停push(per下载任务的)，弹push时间为：");
                                    sb3.append(System.currentTimeMillis());
                                    tTDownloaderLogger3.innerLogD(str3, "delayNotifyResumeDownloadPerRecord", StringBuilderCache.release(sb3));
                                    ToolUtils.safePut(jSONObject, "show_push_timestamp", String.valueOf(System.currentTimeMillis()));
                                    ToolUtils.safePut(jSONObject, "unfinished_model_list_string", DownloadRetainHelper.this.generateUnFinishedModelListString());
                                    AdEventHandler.getInstance().sendUserEvent("bdal_download_non_subjective_unfinished_push_per_download_retain", jSONObject, ModelManager.getInstance().getNativeModelByInfo(downloadInfo));
                                }
                                SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
                                return;
                            }
                            return;
                        }
                        DownloadRetainHelper.this.removeUnFinishedRetainTimeStamp(nativeModelByInfo);
                    }
                }, j);
                return;
            }
            tTDownloaderLogger.innerLogD(str, "delayNotifyResumeDownloadPerRecord", "---当前任务当天已经发过push了(未下载完成和未安装完成都算)，不能再发了---");
            return;
        }
        tTDownloaderLogger.innerLogD(str, "delayNotifyResumeDownloadPerRecord", "---无法获取NativeDownloadModel / downloadInfo，缺少关键数据，检测结束---");
    }
}
