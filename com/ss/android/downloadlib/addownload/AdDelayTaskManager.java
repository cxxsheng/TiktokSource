package com.ss.android.downloadlib.addownload;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DelayInstallModel;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.SlardarEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.downloadlib.utils.WeakHandler;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.SystemUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDelayTaskManager implements WeakHandler.IHandler {
    public static final String TAG = "AdDelayTaskManager";
    public static AdDelayTaskManager sInstance;
    public WeakHandler mHandler;
    public long mLastSendMsgTimeStamp;

    public AdDelayTaskManager() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AdDelayTaskManager_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    public static AdDelayTaskManager inst() {
        if (sInstance == null) {
            synchronized (AdDelayTaskManager.class) {
                if (sInstance == null) {
                    sInstance = new AdDelayTaskManager();
                }
            }
        }
        return sInstance;
    }

    @Override // com.ss.android.downloadlib.utils.WeakHandler.IHandler
    public void handleMsg(Message message) throws JSONException {
        if (message.what == 200) {
            handleStartInstallMsg((DelayInstallModel) message.obj, message.arg1);
        }
    }

    private void handleStartInstallMsg(DelayInstallModel delayInstallModel, int i) throws JSONException {
        int i2;
        IAdDownloadCheckerProvider iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class);
        if ((iAdDownloadCheckerProvider != null && iAdDownloadCheckerProvider.isAppBackground()) || delayInstallModel == null) {
            return;
        }
        if (2 == i) {
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(delayInstallModel.getAdId());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                if (ToolUtils.isInstalledApp(GlobalInfo.getContext(), delayInstallModel.getPackageName())) {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_succeed");
                    i2 = 4;
                } else {
                    jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has started service");
                    i2 = 5;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.AdDelayTaskManager", "handleStartInstallMsg", "java/lang/Exception", ProfileManager.VERSION);
                i2 = -1;
            }
            GlobalInfo.getMonitorListener().onAppDownloadMonitorSend(null, new BaseException(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), i2);
            AdEventHandler.getInstance().sendEvent("embeded_ad", "ah_result", jSONObject, nativeDownloadModel);
        }
        if (ToolUtils.isInstalledApp(GlobalInfo.getContext(), delayInstallModel.getPackageName())) {
            AdEventHandler.getInstance().sendEvent("delayinstall_installed", delayInstallModel.getAdId());
            SlardarEventHandler.getInstance().sendSlardarDelayInstallEvent("delayinstall_installed", delayInstallModel.getAdId());
            return;
        }
        if (!ToolUtils.exists(delayInstallModel.getFileName())) {
            AdEventHandler.getInstance().sendEvent("delayinstall_file_lost", delayInstallModel.getAdId());
            SlardarEventHandler.getInstance().sendSlardarDelayInstallEvent("delayinstall_file_lost", delayInstallModel.getAdId());
        } else if (AdDownloadDialogManager.Instance().isPackageReadyToInstall(delayInstallModel.getPackageName())) {
            AdEventHandler.getInstance().sendEvent("delayinstall_conflict_with_back_dialog", delayInstallModel.getAdId());
            SlardarEventHandler.getInstance().sendSlardarDelayInstallEvent("delayinstall_conflict_with_back_dialog", delayInstallModel.getAdId());
        } else {
            AdEventHandler.getInstance().sendEvent("delayinstall_install_start", delayInstallModel.getAdId());
            SlardarEventHandler.getInstance().sendSlardarDelayInstallEvent("delayinstall_install_start", delayInstallModel.getAdId());
            AppDownloader.startInstall(GlobalInfo.getContext(), (int) delayInstallModel.getDownloadId());
        }
    }

    public void trySendDelayInstallMsg(DownloadInfo downloadInfo, long j, long j2, String str, String str2, String str3, String str4) {
        int i;
        DelayInstallModel.Builder builder = new DelayInstallModel.Builder();
        builder.downloadId(downloadInfo.getId());
        builder.adId(j);
        builder.extValue(j2);
        builder.packageName(str);
        builder.appName(str2);
        builder.logExtra(str3);
        builder.fileName(str4);
        DelayInstallModel delayInstallModelBuild = builder.build();
        if (DownloadSetting.obtain(downloadInfo.getId()).optInt("back_miui_silent_install", 1) == 0 && ((RomUtils.isMiuiV10() || RomUtils.isMiuiV11()) && SystemUtils.checkServiceExists(GlobalInfo.getContext(), "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"))) {
            if (DownloadUtils.getBoolean(downloadInfo.getTempCacheData().get("extra_silent_install_succeed"), false)) {
                Message messageObtainMessage = this.mHandler.obtainMessage(CameraPositionSearchWaitTime.DEFAULT, delayInstallModelBuild);
                messageObtainMessage.arg1 = 2;
                this.mHandler.sendMessageDelayed(messageObtainMessage, r2.optInt("check_silent_install_interval", 60000));
                return;
            }
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ttdownloader_type", "miui_silent_install");
                jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has not started service");
                i = 5;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.AdDelayTaskManager", "trySendDelayInstallMsg", "java/lang/Exception", ProfileManager.VERSION);
                i = -1;
            }
            GlobalInfo.getMonitorListener().onAppDownloadMonitorSend(null, new BaseException(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), i);
            AdEventHandler.getInstance().sendEvent("embeded_ad", "ah_result", jSONObject, nativeDownloadModel);
        }
        if (!DownloadSettingUtils.isEnableStartInstallAgain()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mLastSendMsgTimeStamp;
        long installInterval = DownloadSettingUtils.getInstallInterval();
        if (jCurrentTimeMillis < DownloadSettingUtils.getNextInstallMinInterval()) {
            long nextInstallMinInterval = DownloadSettingUtils.getNextInstallMinInterval() - jCurrentTimeMillis;
            installInterval += nextInstallMinInterval;
            this.mLastSendMsgTimeStamp = System.currentTimeMillis() + nextInstallMinInterval;
        } else {
            this.mLastSendMsgTimeStamp = System.currentTimeMillis();
        }
        WeakHandler weakHandler = this.mHandler;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(CameraPositionSearchWaitTime.DEFAULT, delayInstallModelBuild), installInterval);
    }
}
