package com.ss.android.downloadlib;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.AdDownloadCompletedEventHandler;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.DownloadInstallCorrectHelper;
import com.ss.android.downloadlib.addownload.DownloadRetainHelper;
import com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper;
import com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResultCache;
import com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager;
import com.ss.android.downloadlib.addownload.market.MiuiMarketServiceImpl;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.addownload.model.InstalledAppManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.addownload.optimize.DownloadOptimizationManager;
import com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager;
import com.ss.android.downloadlib.applink.AppInstallFinishInterceptor;
import com.ss.android.downloadlib.applink.AppLinkEventCallback;
import com.ss.android.downloadlib.applink.AppLinkMonitor;
import com.ss.android.downloadlib.applink.AppLinkOptimiseHelper;
import com.ss.android.downloadlib.applink.IAppDeepLinkCallback;
import com.ss.android.downloadlib.downloader.NotificationPermissionHelperKt;
import com.ss.android.downloadlib.downloader.NotificationPusher;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.SlardarEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.install.AppFloatingWindowInterceptor;
import com.ss.android.downloadlib.install.OverlayPermissionUtils;
import com.ss.android.downloadlib.utils.AntiHijackUtils;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.EventAppendUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AhAttempt;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.IOpenInstallerListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.NetTrafficManager;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDownloadCompletedEventHandlerImpl implements AdDownloadCompletedEventHandler, AhUtils.OnAhAttemptListener, AppStatusManager.AppStatusChangeListener, IOpenInstallerListener {
    public static String TAG = "AdDownloadCompletedEventHandlerImpl";
    public static volatile AdDownloadCompletedEventHandlerImpl sInstance;
    public CheckInstallFailedRunnable mCheckInstallFailedRunnable;
    public long mLastCheckEventStatusTimeMills;
    public ListenInstallCorrectRunnable mListenInstallCorrectRunnable;

    /* renamed from: com_ss_android_downloadlib_AdDownloadCompletedEventHandlerImpl_-261477363_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m766xf3689abb(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-261477363);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* renamed from: com_ss_android_downloadlib_AdDownloadCompletedEventHandlerImpl_-815950661_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m767x75bcc54b(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-815950661);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_ss_android_downloadlib_AdDownloadCompletedEventHandlerImpl_417346225_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(417346225);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static class CheckInstallFailedRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public long cancelInstallTime;
        public int downloadId;
        public BaseException exception;
        public int failStatus;
        public long jumpInstallTime;
        public long modelId;

        public CheckInstallFailedRunnable() {
        }

        public void markInstallCanceled() {
            this.cancelInstallTime = System.currentTimeMillis();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (trySendInstallFailedEvent()) {
                    AdDownloadCompletedEventHandlerImpl.getInstance().postSendInstallFinishHijack(this.modelId, this.downloadId);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$CheckInstallFailedRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }

        public boolean trySendInstallFailedEvent() throws JSONException {
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.modelId);
            JSONObject jSONObject = new JSONObject();
            if (nativeDownloadModel == null || ToolUtils.isInstalledApp(nativeDownloadModel) || nativeDownloadModel.hasSendInstallFinish.get()) {
                return false;
            }
            DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
            if (downloadInfo == null) {
                ToolUtils.safePut(jSONObject, "before_check_error_message", "no downloadInfo");
                ToolUtils.safePut(jSONObject, "fail_status", Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                DownloadInsideHelper.recordInstallFailedCodeInNativeModel(nativeDownloadModel, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                realSendInstallFailedEvent(jSONObject, nativeDownloadModel);
                return false;
            }
            realSendInstallFailedEvent(ToolUtils.mergeJson(jSONObject, generateInstallFailedParams(nativeDownloadModel, downloadInfo)), nativeDownloadModel);
            return true;
        }

        public void realSendInstallFailedEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
            AdEventHandler.getInstance().sendEvent("install_failed", jSONObject, nativeDownloadModel);
            DownloadDispatcher.getInstance().notifyInstallFailed(nativeDownloadModel, this.failStatus);
        }

        public JSONObject generateInstallFailedParams(NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) throws JSONException {
            boolean z;
            int i;
            int i2;
            long availableSpaceBytes = nativeDownloadModel.getAvailableSpaceBytes();
            long totalSpaceBytes = ToolUtils.getTotalSpaceBytes(Environment.getDataDirectory());
            long jMin = Math.min(524288000L, totalSpaceBytes / 10);
            long totalBytes = downloadInfo.getTotalBytes();
            double d = jMin;
            double d2 = totalBytes;
            double d3 = d + (2.5d * d2);
            if (availableSpaceBytes > -1 && totalBytes > -1 && availableSpaceBytes < d3) {
                z = false;
            } else {
                z = true;
            }
            boolean zIsUnknownSourceEnabled = AhUtils.isUnknownSourceEnabled(GlobalInfo.getContext());
            JSONObject jSONObject = new JSONObject();
            AdDownloadCompletedEventHandlerImpl.monitorDownloadInfo(jSONObject, downloadInfo);
            int installFailedReason = parseInstallFailedReason(z, nativeDownloadModel, downloadInfo, zIsUnknownSourceEnabled, jSONObject);
            this.failStatus = installFailedReason;
            DownloadInsideHelper.recordInstallFailedCodeInNativeModel(nativeDownloadModel, installFailedReason);
            int i3 = this.failStatus;
            if (i3 != 2000 && i3 != 2003) {
                nativeDownloadModel.setIsManualUnInstalled(true);
            } else {
                nativeDownloadModel.setIsManualUnInstalled(false);
            }
            try {
            } catch (Exception e) {
                e = e;
            }
            try {
                jSONObject.putOpt("fail_status", Integer.valueOf(this.failStatus));
                jSONObject.putOpt("available_space", Long.valueOf(ToolUtils.getReportableSpaceMB(availableSpaceBytes)));
                jSONObject.putOpt("total_space", Long.valueOf(ToolUtils.getReportableSpaceMB(totalSpaceBytes)));
                if (totalBytes > 0) {
                    jSONObject.putOpt("package_size", Long.valueOf(totalBytes / Config.DEFAULT_MAX_FILE_LENGTH));
                }
                int i4 = 2;
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject.putOpt("space_enough", Integer.valueOf(i));
                if (availableSpaceBytes > 0 && totalBytes > 0) {
                    jSONObject.put("available_space_ratio", availableSpaceBytes / d2);
                }
                if (zIsUnknownSourceEnabled) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                jSONObject.putOpt("permission_unknown_source_install", Integer.valueOf(i2));
                if (nativeDownloadModel.isUpdateDownload()) {
                    i4 = 1;
                }
                jSONObject.put("is_update_download", i4);
                nativeDownloadModel.setInstallFailedSendCount(nativeDownloadModel.getInstallFailedSendCount() + 1);
                jSONObject.put("install_failed_send_count", nativeDownloadModel.getInstallFailedSendCount());
                jSONObject.putOpt("expected_update_version_code", Integer.valueOf(nativeDownloadModel.getVersionCode()));
                jSONObject.putOpt("unknown_source_enabled", Boolean.valueOf(zIsUnknownSourceEnabled));
                jSONObject.putOpt("jump_installer_count", Integer.valueOf(nativeDownloadModel.getJumpInstallCount()));
                BaseException baseException = this.exception;
                if (baseException != null) {
                    jSONObject.putOpt("exception_error_code", Integer.valueOf(baseException.getErrorCode()));
                    jSONObject.putOpt("exception_error_message", this.exception.getErrorMessage());
                    jSONObject.putOpt("before_check_message", this.exception.getMessage());
                    return jSONObject;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$CheckInstallFailedRunnable", "generateInstallFailedParams", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
            }
            return jSONObject;
        }

        public CheckInstallFailedRunnable(long j, int i, long j2, int i2, BaseException baseException) {
            this.modelId = j;
            this.downloadId = i;
            this.jumpInstallTime = j2;
            this.failStatus = i2;
            this.exception = baseException;
        }

        public int parseInstallFailedReason(boolean z, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo, boolean z2, JSONObject jSONObject) throws JSONException {
            int i;
            int i2;
            DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
            int i3 = 1;
            if (downloadSettingObtain.optInt("install_failed_check_ttmd5", 1) == 1) {
                int iCheckMd5Status = downloadInfo.checkMd5Status();
                try {
                    jSONObject.put("ttmd5_status", iCheckMd5Status);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$CheckInstallFailedRunnable", "parseInstallFailedReason", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (!DownloadUtils.isMd5Valid(iCheckMd5Status)) {
                    return 2005;
                }
            }
            int i4 = this.failStatus;
            if (i4 != 2000) {
                return i4;
            }
            if (downloadSettingObtain.optInt("install_failed_check_signature", 1) == 1 && ToolUtils.isInstalledApp(GlobalInfo.getContext(), nativeDownloadModel.getPackageName())) {
                Signature[] signaturesByPackageName = ToolUtils.getSignaturesByPackageName(GlobalInfo.getContext(), nativeDownloadModel.getPackageName());
                Signature[] signaturesByApkFilePath = ToolUtils.getSignaturesByApkFilePath(GlobalInfo.getContext(), downloadInfo.getTargetFilePath());
                if (signaturesByPackageName == null) {
                    i = 1;
                } else {
                    i = 0;
                }
                ToolUtils.safePut(jSONObject, "installed_app_sign_empty", Integer.valueOf(i));
                if (signaturesByApkFilePath == null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                ToolUtils.safePut(jSONObject, "apk_file_sign_empty", Integer.valueOf(i2));
                if (!ToolUtils.isSignatureMatch(signaturesByApkFilePath, signaturesByPackageName)) {
                    return 2006;
                }
            }
            if (!z) {
                return 2002;
            }
            DownloadInstallInfo installedAppInfo = ToolUtils.getInstalledAppInfo(nativeDownloadModel.getPackageName(), nativeDownloadModel.getVersionCode(), nativeDownloadModel.getVersionName());
            ToolUtils.safePut(jSONObject, "expected_update_version_code", Integer.valueOf(nativeDownloadModel.getVersionCode()));
            ToolUtils.safePut(jSONObject, "actual_update_version_code", Integer.valueOf(installedAppInfo.getVersionCode()));
            if (installedAppInfo.isNeedUpgrade()) {
                return 2007;
            }
            long j = this.cancelInstallTime;
            long j2 = this.jumpInstallTime;
            if (j <= j2) {
                return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            try {
                jSONObject.put("install_time", j - j2);
                if (nativeDownloadModel.getJumpInstallTime() <= this.jumpInstallTime) {
                    i3 = 0;
                }
                jSONObject.put("install_again", i3);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$CheckInstallFailedRunnable", "parseInstallFailedReason", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!z2) {
                return 2003;
            }
            return 2004;
        }
    }

    public static /* synthetic */ void lambda$trySendAndRefreshAdEvent$0() {
        MiuiMarketServiceImpl.INSTANCE.unRegisterMiuiBroadcast();
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppBackground() {
        checkEventStatus(6);
    }

    public AdDownloadCompletedEventHandlerImpl() {
        AhUtils.setOnAhAttemptListener(this);
        AppStatusManager.getInstance().registerAppSwitchListener(this);
    }

    public static AdDownloadCompletedEventHandlerImpl getInstance() {
        if (sInstance == null) {
            synchronized (AdDownloadCompletedEventHandlerImpl.class) {
                if (sInstance == null) {
                    sInstance = new AdDownloadCompletedEventHandlerImpl();
                }
            }
        }
        return sInstance;
    }

    public void checkIfInstallCanceled() {
        CheckInstallFailedRunnable checkInstallFailedRunnable = this.mCheckInstallFailedRunnable;
        ListenInstallCorrectRunnable listenInstallCorrectRunnable = this.mListenInstallCorrectRunnable;
        if (checkInstallFailedRunnable != null) {
            checkInstallFailedRunnable.markInstallCanceled();
            this.mCheckInstallFailedRunnable = null;
        }
        if (listenInstallCorrectRunnable != null) {
            listenInstallCorrectRunnable.markInstallCanceled();
            this.mListenInstallCorrectRunnable = null;
        }
    }

    public void synchronizedCheckIfInstallCanceled() {
        CheckInstallFailedRunnable checkInstallFailedRunnable = this.mCheckInstallFailedRunnable;
        ListenInstallCorrectRunnable listenInstallCorrectRunnable = this.mListenInstallCorrectRunnable;
        if (checkInstallFailedRunnable != null) {
            checkInstallFailedRunnable.markInstallCanceled();
            this.mCheckInstallFailedRunnable = null;
        }
        if (listenInstallCorrectRunnable != null) {
            listenInstallCorrectRunnable.markInstallCanceled();
            this.mListenInstallCorrectRunnable = null;
        }
    }

    public class CheckAdEventRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final int mScene;

        @Override // java.lang.Runnable
        public void run() {
            try {
                ModelManager.getInstance().init();
                ConcurrentHashMap<Long, NativeDownloadModel> allNativeModels = ModelManager.getInstance().getAllNativeModels();
                if (allNativeModels != null && !allNativeModels.isEmpty()) {
                    AdDownloadCompletedEventHandlerImpl.this.trySendAndRefreshAdEvent(allNativeModels, this.mScene);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$CheckAdEventRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public CheckAdEventRunnable(int i) {
            this.mScene = i;
        }
    }

    public class ListenInstallCorrectRunnable extends CheckInstallFailedRunnable {
        public CallbackRunnable _d_p;
        public final NativeDownloadModel nativeModel;

        @Override // com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl.CheckInstallFailedRunnable, java.lang.Runnable
        public void run() {
            try {
                try {
                    trySendInstallCorrectEvent(this.nativeModel);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$ListenInstallCorrectRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                this.nativeModel.setIsListeningInstallCorrect(false);
                DownloadInstallCorrectHelper.getInstance().removeInstallCorrectTimeStamp(this.nativeModel);
            }
        }

        public void trySendInstallCorrectEvent(NativeDownloadModel nativeDownloadModel) throws JSONException {
            DownloadInfo downloadInfo;
            JSONObject jSONObjectGenerateInstallFinishEventParams;
            if (nativeDownloadModel == null || (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId())) == null) {
                return;
            }
            new JSONObject();
            try {
                if (nativeDownloadModel.hasSendInstallCorrect.compareAndSet(false, true)) {
                    if (!ToolUtils.isInstalledApp(nativeDownloadModel) && !nativeDownloadModel.hasSendInstallFinish.get()) {
                        jSONObjectGenerateInstallFinishEventParams = generateInstallFailedParams(nativeDownloadModel, downloadInfo);
                        if (jSONObjectGenerateInstallFinishEventParams == null) {
                            return;
                        }
                        if (nativeDownloadModel.hasSendInstallFinishHijackInInstallCorrect.compareAndSet(false, true) && nativeDownloadModel.hasSendInstallFinishHijack.get() && nativeDownloadModel.needGenerateInstallFinishHijack.get() && nativeDownloadModel.getInstallFinishHijackAppData() != null) {
                            ToolUtils.mergeJson(jSONObjectGenerateInstallFinishEventParams, nativeDownloadModel.getInstallFinishHijackAppData());
                        } else {
                            JSONObject jSONObjectGenerateInstallFinishHijackParams = AdDownloadCompletedEventHandlerImpl.getInstance().generateInstallFinishHijackParams(nativeDownloadModel, 1);
                            if (jSONObjectGenerateInstallFinishHijackParams != null && jSONObjectGenerateInstallFinishHijackParams.optInt("install_hijack_error_code") != -1) {
                                jSONObjectGenerateInstallFinishEventParams.putOpt("fail_status", Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX));
                                ToolUtils.mergeJson(jSONObjectGenerateInstallFinishEventParams, jSONObjectGenerateInstallFinishHijackParams);
                            }
                            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                            jSONObjectGenerateInstallFinishEventParams.put("install_result", "fail");
                        }
                        jSONObjectGenerateInstallFinishEventParams.putOpt("fail_status", Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX));
                        SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                        jSONObjectGenerateInstallFinishEventParams.put("install_result", "fail");
                    } else {
                        int i = 4;
                        if (nativeDownloadModel.getInstallScene() != 4) {
                            i = 3;
                        }
                        jSONObjectGenerateInstallFinishEventParams = AdDownloadCompletedEventHandlerImpl.this.generateInstallFinishEventParams(nativeDownloadModel, nativeDownloadModel.getPackageName(), i);
                        jSONObjectGenerateInstallFinishEventParams.put("install_result", "success");
                    }
                    AdEventHandler.getInstance().sendInstallCorrectEvent(jSONObjectGenerateInstallFinishEventParams, nativeDownloadModel);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl$ListenInstallCorrectRunnable", "trySendInstallCorrectEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public ListenInstallCorrectRunnable(NativeDownloadModel nativeDownloadModel, int i) {
            super();
            this.nativeModel = nativeDownloadModel;
            this.failStatus = i;
        }
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppForeground() {
        JSONObject downloadReverseExperimentValue = GlobalInfo.getDownloadReverseExperimentValue();
        if (downloadReverseExperimentValue != null && downloadReverseExperimentValue.optInt("check_install_canceled_enable") == 1) {
            synchronizedCheckIfInstallCanceled();
        } else {
            checkIfInstallCanceled();
        }
        if (AppFloatingWindowInterceptor.getDownloadInstallFeatureCallback() != null && AppFloatingWindowInterceptor.getAppInstallInterceptCallback() != null && AppFloatingWindowInterceptor.jumpSettingPageSign.compareAndSet(true, false)) {
            AppFloatingWindowInterceptor.getDownloadInstallFeatureCallback().onAfterIntercept(OverlayPermissionUtils.hasOverlayPermission(GlobalInfo.getContext()));
            AppFloatingWindowInterceptor.getAppInstallInterceptCallback().onInterceptFinish();
        }
        checkEventStatus(5);
    }

    @Override // com.ss.android.downloadad.api.AdDownloadCompletedEventHandler
    public void checkEventStatus(int i) {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastCheckEventStatusTimeMills < 120000) {
            return;
        }
        DownloadComponentManager downloadComponentManager = DownloadComponentManager.getInstance();
        CheckAdEventRunnable checkAdEventRunnable = new CheckAdEventRunnable(i);
        if (this.mLastCheckEventStatusTimeMills > 0) {
            j = 2000;
        } else {
            j = 8000;
        }
        downloadComponentManager.submitScheduledTask(checkAdEventRunnable, j);
        this.mLastCheckEventStatusTimeMills = jCurrentTimeMillis;
    }

    private int trySendDownloadFailedFinallyEvent(NativeDownloadModel nativeDownloadModel) {
        int realStatus;
        int i;
        double dOptDouble = DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optDouble("download_failed_finally_hours", 48.0d);
        if (dOptDouble <= 0.0d) {
            return -1;
        }
        if (System.currentTimeMillis() - nativeDownloadModel.getTimeStamp() < dOptDouble * 60.0d * 60.0d * 1000.0d) {
            return 1;
        }
        if (nativeDownloadModel.hasSendDownloadFailedFinally.get()) {
            return 0;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
        if (downloadInfo == null || (realStatus = downloadInfo.getRealStatus()) == -3 || realStatus == -4) {
            return -1;
        }
        if (!DownloadStatus.isDownloading(realStatus) && nativeDownloadModel.hasSendDownloadFailedFinally.compareAndSet(false, true)) {
            try {
                JSONObject jSONObject = new JSONObject();
                monitorDownloadInfo(jSONObject, downloadInfo);
                jSONObject.putOpt("download_status", Integer.valueOf(realStatus));
                jSONObject.putOpt("fail_status", Integer.valueOf(nativeDownloadModel.getLastFailedErrCode()));
                jSONObject.putOpt("fail_msg", nativeDownloadModel.getLastFailedErrMsg());
                jSONObject.put("download_failed_times", nativeDownloadModel.getDownloadFailedTimes());
                if (downloadInfo.getTotalBytes() > 0) {
                    jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
                }
                if (nativeDownloadModel.isUpdateDownload()) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject.put("is_update_download", i);
                AdEventHandler.getInstance().sendDownloadFailedFinallyEvent(jSONObject, nativeDownloadModel);
                SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                return 0;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "trySendDownloadFailedFinallyEvent", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return 1;
    }

    public void trySendInstallFinishHijack(long j) {
        try {
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
            if (nativeDownloadModel != null && !ToolUtils.isInstalledApp(nativeDownloadModel) && !nativeDownloadModel.hasSendInstallFinish.get()) {
                if (nativeDownloadModel.hasSendInstallFinishHijack.compareAndSet(false, true) && nativeDownloadModel.hasSendInstallFinishHijackInInstallCorrect.get() && nativeDownloadModel.needGenerateInstallFinishHijack.get() && nativeDownloadModel.getInstallFinishHijackAppData() != null) {
                    AdEventHandler.getInstance().sendEvent("install_finish_hijack", nativeDownloadModel.getInstallFinishHijackAppData(), nativeDownloadModel);
                    return;
                }
                JSONObject jSONObjectGenerateInstallFinishHijackParams = generateInstallFinishHijackParams(nativeDownloadModel, 0);
                if (jSONObjectGenerateInstallFinishHijackParams == null) {
                    return;
                }
                int iOptInt = jSONObjectGenerateInstallFinishHijackParams.optInt("install_hijack_error_code", -1);
                if (iOptInt != -1) {
                    jSONObjectGenerateInstallFinishHijackParams.put("error_code", iOptInt);
                    EventAppendUtils.appendAhExtraInfo(jSONObjectGenerateInstallFinishHijackParams, nativeDownloadModel.getDownloadId());
                    AdEventHandler.getInstance().sendEvent("install_finish_hijack", jSONObjectGenerateInstallFinishHijackParams, nativeDownloadModel);
                    return;
                }
                AdEventHandler.getInstance().sendEvent("install_finish_may_hijack", jSONObjectGenerateInstallFinishHijackParams, nativeDownloadModel);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "trySendInstallFinishHijack", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(th, "trySendInstallFinishHijack");
        }
    }

    public static void sendDownloadFinishEvent(NativeDownloadModel nativeDownloadModel) throws JSONException {
        String downloadFinishReason;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (nativeDownloadModel == null) {
            return;
        }
        if (TextUtils.isEmpty(nativeDownloadModel.getDownloadFinishReason())) {
            downloadFinishReason = "";
        } else {
            downloadFinishReason = nativeDownloadModel.getDownloadFinishReason();
        }
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
        nativeDownloadModel.setDownloadFinishReason("");
        SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
        JSONObject jSONObject = new JSONObject();
        monitorDownloadInfo(jSONObject, downloadInfo);
        try {
            jSONObject.putOpt("finish_reason", downloadFinishReason);
            if (downloadInfo.isDownloadFromReserveWifi()) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.putOpt("finish_from_reserve_wifi", Integer.valueOf(i6));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "sendDownloadFinishEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        EventAppendUtils.appendAhExtraInfo(jSONObject, downloadInfo.getId());
        try {
            if (NotificationPermissionHelperKt.isNotificationEnabled()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("can_show_notification", i);
            if (downloadInfo.getExpectFileLength() > 0 && downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("file_length_gap", downloadInfo.getExpectFileLength() - downloadInfo.getTotalBytes());
            }
            if (downloadInfo.getTempCacheData().get("channel_pair") != null && (i5 = DownloadUtils.getInt(downloadInfo.getTempCacheData().get("channel_pair"), 0)) != 0) {
                jSONObject.put("channel_pair", i5);
            }
            jSONObject.put("ttmd5_status", downloadInfo.getTTMd5CheckStatus());
            if (nativeModelByInfo != null) {
                jSONObject.put("download_failed_times", nativeModelByInfo.getDownloadFailedTimes());
                if (nativeModelByInfo.hasSendDownloadFailedFinally.get()) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                jSONObject.put("has_send_download_failed_finally", i3);
                if (nativeModelByInfo.isUpdateDownload()) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
                jSONObject.put("is_update_download", i4);
            }
            EventAppendUtils.appendPatchApplyArgJson(nativeModelByInfo, jSONObject);
            if (DownloadUtils.isWifi(GlobalInfo.getContext())) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("network_is_wifi", Integer.valueOf(i2));
            nativeModelByInfo.setDownloadFailedSendCount(nativeModelByInfo.getDownloadFailedSendCount() + 1);
            checkPackageNameSame(downloadInfo, nativeDownloadModel, jSONObject);
            jSONObject.putOpt("download_failed_send_count", Integer.valueOf(nativeModelByInfo.getDownloadFailedSendCount()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "sendDownloadFinishEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            if (nativeModelByInfo != null) {
            }
        }
        if (nativeModelByInfo.getDownloadFinishDate() == 0) {
            nativeModelByInfo.getModel().setDownloadFinishDate(System.currentTimeMillis());
        }
        if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo)) {
            EventAppendUtils.appendDownloadTaskManagerInfo(jSONObject);
        }
        EventAppendUtils.appendRollbackPackageDownloadInfo(jSONObject, nativeModelByInfo);
        AdEventHandler.getInstance().sendEvent("download_finish", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarDownloadFinishEvent(jSONObject, nativeDownloadModel, downloadInfo);
    }

    public static DownloadInfo getDownloadInfo(List<DownloadInfo> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null) {
                    if (str.equals(downloadInfo.getPackageName())) {
                        return downloadInfo;
                    }
                    if (ToolUtils.isPackageMatchApk(GlobalInfo.getContext(), downloadInfo.getTargetFilePath(), str)) {
                        return downloadInfo;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IOpenInstallerListener
    public void onOpenInstaller(final DownloadInfo downloadInfo, String str) {
        if (downloadInfo == null) {
            TTDownloaderMonitor.inst().monitorDataError("info is null");
        } else if ((DownloadSetting.obtain(downloadInfo).optInt("check_applink_mode") & 2) != 0) {
            final JSONObject jSONObject = (JSONObject) downloadInfo.getTempCacheData().get("anti_config");
            AppLinkMonitor.getInstance().checkMarketOrInstaller(new AppLinkEventCallback() { // from class: com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl.5
                @Override // com.ss.android.downloadlib.applink.AppLinkEventCallback
                public void onResult(boolean z) throws JSONException {
                    IAdDownloadActionProvider iAdDownloadActionProvider;
                    String str2;
                    if (!z) {
                        Intent intent = (Intent) downloadInfo.getTempCacheData().get("intent");
                        if (intent != null) {
                            JSONObject jSONObject2 = (JSONObject) downloadInfo.getTempCacheData().get("anti_config");
                            downloadInfo.getTempCacheData().remove("intent");
                            downloadInfo.getTempCacheData().remove("anti_config");
                            if (jSONObject2 != null) {
                                AhUtils.tryShowUnknownSource(GlobalInfo.getContext(), intent, jSONObject2, downloadInfo.getId(), null);
                            } else {
                                AppDownloadUtils.startPackageInstaller(GlobalInfo.getContext(), intent);
                            }
                            ToolUtils.safePut(jSONObject, "backup", 1);
                        } else {
                            ToolUtils.safePut(jSONObject, "backup", 2);
                        }
                    }
                    NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
                    if (nativeModelByInfo != null) {
                        AdEventHandler adEventHandler = AdEventHandler.getInstance();
                        if (z) {
                            str2 = "installer_delay_success";
                        } else {
                            str2 = "installer_delay_failed";
                        }
                        adEventHandler.sendUnityEvent(str2, jSONObject, nativeModelByInfo);
                    } else {
                        TTDownloaderMonitor.inst().monitorPathError("ah nativeModel=null");
                    }
                    if (z && (iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class)) != null) {
                        iAdDownloadActionProvider.onOpenApp(GlobalInfo.getContext(), null, null, null, null, String.valueOf(1));
                    }
                }
            });
        }
    }

    public void postSendInstallFinishHijack(final long j, int i) {
        long jOptLong = DownloadSetting.obtain(i).optLong("check_install_finish_hijack_delay_time", 900000L);
        if (jOptLong < 0) {
            return;
        }
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AdDownloadCompletedEventHandlerImpl.getInstance().trySendInstallFinishHijack(j);
            }
        }, Math.max(jOptLong, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
    }

    public void tryRecordFileMd5(DownloadInfo downloadInfo, final NativeDownloadModel nativeDownloadModel) {
        if (downloadInfo == null || nativeDownloadModel == null || DownloadSetting.obtain(downloadInfo.getId()).optInt("install_finish_check_ttmd5", 1) == 0) {
            return;
        }
        final String targetFilePath = downloadInfo.getTargetFilePath();
        if (TextUtils.isEmpty(targetFilePath)) {
            return;
        }
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String strComputeFileTTMd5 = AntiHijackUtils.computeFileTTMd5(targetFilePath);
                if (TextUtils.isEmpty(strComputeFileTTMd5)) {
                    return;
                }
                KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_ttdownloader_md5", 0).edit().putString(String.valueOf(nativeDownloadModel.getId()), strComputeFileTTMd5).apply();
            }
        });
    }

    public static JSONObject appendSpaceExtraInfo(JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (jSONObject == null || downloadInfo == null || DownloadSetting.obtain(downloadInfo.getId()).optInt("download_event_opt", 1) == 0) {
            return jSONObject;
        }
        try {
            long externalAvailableSpaceBytes = ToolUtils.getExternalAvailableSpaceBytes(0L);
            jSONObject.put("available_space", ToolUtils.getReportableSpaceMB(externalAvailableSpaceBytes));
            long totalBytes = downloadInfo.getTotalBytes();
            double d = totalBytes;
            jSONObject.put("apk_size", d / 1048576.0d);
            if (externalAvailableSpaceBytes > 0 && totalBytes > 0) {
                jSONObject.put("available_space_ratio", externalAvailableSpaceBytes / d);
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "appendSpaceExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return jSONObject;
    }

    public static String checkPackageNameError(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) {
        DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
        String strM766xf3689abb = null;
        if (downloadFile.exists()) {
            try {
                PackageInfo packageArchiveInfo = GlobalInfo.getContext().getPackageManager().getPackageArchiveInfo(downloadFile.getPath(), AppDownloadUtils.getPackageInfoFlag());
                if (packageArchiveInfo != null) {
                    strM766xf3689abb = m766xf3689abb(packageArchiveInfo);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "checkPackageNameError", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!TextUtils.isEmpty(strM766xf3689abb) && !strM766xf3689abb.equals(downloadInfo.getPackageName())) {
            return strM766xf3689abb;
        }
        return downloadInfo.getPackageName();
    }

    private JSONObject trySendAhResultEvent(DownloadInfo downloadInfo, AhAttempt ahAttempt) throws JSONException {
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        ahAttempt.appendJSONObject(jSONObject);
        try {
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "trySendAhResultEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        EventAppendUtils.appendAhExtraInfo(jSONObject, downloadInfo.getId());
        AdEventHandler.getInstance().sendEvent("embeded_ad", "ah_result", jSONObject, nativeModelByInfo);
        return jSONObject;
    }

    @Override // com.ss.android.socialbase.appdownloader.AhUtils.OnAhAttemptListener
    public void onAhAttemptResult(DownloadInfo downloadInfo, AhAttempt ahAttempt) {
        JSONObject jSONObjectTrySendAhResultEvent;
        if (downloadInfo != null && ahAttempt != null) {
            JSONArray jSONArrayOptJSONArray = DownloadSetting.obtain(downloadInfo.getId()).optJSONArray("ah_report_config");
            if (ahAttempt.error_code != 0 || ("plan_i".equals(ahAttempt.anti_plan_type) && downloadInfo.getTempCacheData().get("anti_config") == null)) {
                downloadInfo.getTempCacheData().remove("intent");
            }
            if (jSONArrayOptJSONArray != null && (jSONObjectTrySendAhResultEvent = trySendAhResultEvent(downloadInfo, ahAttempt)) != null) {
                downloadInfo.getTempCacheData().put("ah_ext_json", jSONObjectTrySendAhResultEvent);
            }
        }
    }

    public static boolean checkAppInfoError(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) throws JSONException {
        PackageInfo packageArchiveInfo;
        boolean z;
        DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
        try {
            if (downloadFile.exists() && (packageArchiveInfo = GlobalInfo.getContext().getPackageManager().getPackageArchiveInfo(downloadFile.getPath(), AppDownloadUtils.getPackageInfoFlag())) != null) {
                String packageName = nativeDownloadModel.getPackageName();
                String versionName = nativeDownloadModel.getVersionName();
                if (nativeDownloadModel.getDownloadScene() == 0) {
                    if (nativeDownloadModel.getAppPkgInfo() != null) {
                        packageName = nativeDownloadModel.getPackageName();
                        versionName = nativeDownloadModel.getAppPkgInfo().optString("version_name", "NULL");
                    }
                } else {
                    ComplianceResult.AuthInfo authInfo = ComplianceResultCache.getInstance().getAuthInfo(ComplianceResultCache.getResultId(nativeDownloadModel.getDownloadUrl()));
                    if (authInfo != null) {
                        if (TextUtils.isEmpty(authInfo.getPackageName())) {
                            packageName = "NULL";
                        } else {
                            packageName = authInfo.getPackageName();
                        }
                        versionName = TextUtils.isEmpty(authInfo.getPackageName()) ? "NULL" : authInfo.getVersionName();
                    }
                }
                JSONObject jSONObject = new JSONObject();
                int i = 1;
                if (!TextUtils.isEmpty(packageName) && !com_ss_android_downloadlib_AdDownloadCompletedEventHandlerImpl_417346225_android_content_pm_PackageInfo_packageName(packageArchiveInfo).equals(packageName)) {
                    jSONObject.put("lp_compliance_package_name", packageName);
                    z = true;
                } else {
                    z = false;
                }
                if (!TextUtils.isEmpty(versionName) && !packageArchiveInfo.versionName.equals(versionName)) {
                    jSONObject.put("lp_compliance_version_name", versionName);
                    z = true;
                }
                if (!z) {
                    i = 0;
                }
                jSONObject.put("lp_app_info_error", i);
                jSONObject.put("real_package_name", com_ss_android_downloadlib_AdDownloadCompletedEventHandlerImpl_417346225_android_content_pm_PackageInfo_packageName(packageArchiveInfo));
                jSONObject.put("real_version_name", packageArchiveInfo.versionName);
                AdEventHandler.getInstance().sendEvent(nativeDownloadModel.getEventTag(), "package_name_error", jSONObject, nativeDownloadModel);
                return z;
            }
            AdEventHandler.getInstance().sendUnityEvent("failed_package_info", nativeDownloadModel);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "checkAppInfoError", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            TTDownloaderMonitor.inst().monitorException(e, "checkLpAppInfoError");
            return false;
        }
    }

    public JSONObject generateInstallFinishHijackParams(NativeDownloadModel nativeDownloadModel, int i) {
        InstalledAppManager.AppInfo latestInstalledApp;
        int iIntValue;
        try {
            Pair<InstalledAppManager.AppInfo, Integer> pairCheckIfHijackedByAnotherInstalledApp = InstalledAppManager.getInstance().checkIfHijackedByAnotherInstalledApp(nativeDownloadModel);
            if (pairCheckIfHijackedByAnotherInstalledApp != null) {
                latestInstalledApp = (InstalledAppManager.AppInfo) pairCheckIfHijackedByAnotherInstalledApp.first;
                iIntValue = ((Integer) pairCheckIfHijackedByAnotherInstalledApp.second).intValue();
                if (i == 0) {
                    nativeDownloadModel.hasSendInstallFinishHijack.compareAndSet(false, true);
                } else if (i == 1) {
                    nativeDownloadModel.hasSendInstallFinishHijackInInstallCorrect.compareAndSet(false, true);
                }
                nativeDownloadModel.needGenerateInstallFinishHijack.compareAndSet(false, true);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("installed_app_name", latestInstalledApp.appName);
                jSONObject.put("installed_pkg_name", latestInstalledApp.pkgName);
                jSONObject.put("install_hijack_error_code", iIntValue);
                nativeDownloadModel.setInstallFinishHijackAppData(jSONObject);
                SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
            } else {
                latestInstalledApp = InstalledAppManager.getInstance().getLatestInstalledApp(nativeDownloadModel);
                iIntValue = -1;
            }
            if (latestInstalledApp == null) {
                return null;
            }
            InstalledAppManager.getInstance().remove(latestInstalledApp.pkgName);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installed_app_name", latestInstalledApp.appName);
            jSONObject2.put("installed_pkg_name", latestInstalledApp.pkgName);
            jSONObject2.put("install_hijack_error_code", iIntValue);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "generateInstallFinishHijackParams", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(th, "trySendInstallFinishHijack");
            return null;
        }
    }

    public void trySendInstallFinishEvent(String str, NativeDownloadModel nativeDownloadModel) throws JSONException {
        int i;
        if (nativeDownloadModel != null && ToolUtils.isInstalledApp(nativeDownloadModel) && nativeDownloadModel.hasSendInstallFinish.compareAndSet(false, true)) {
            if (nativeDownloadModel.getInstallScene() == 4) {
                i = 4;
            } else {
                i = 3;
            }
            JSONObject jSONObjectGenerateInstallFinishEventParams = generateInstallFinishEventParams(nativeDownloadModel, str, i);
            if (i == 4) {
                ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "enable_applink_sdk", Integer.valueOf(nativeDownloadModel.isEnableAppLinkSdk() ? 1 : 0));
                if (nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() != 0) {
                    ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_check_duration", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getMarketInstallFinishCheckTimeStamp()));
                }
                if (nativeDownloadModel.getSendInstallFinishWay() == 1) {
                    if (nativeDownloadModel.hasDoRebootMarketInstallFinishCheck.get()) {
                        ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_source", 3);
                    } else if (nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() > 0) {
                        ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_source", 1);
                    }
                } else if (nativeDownloadModel.getSendInstallFinishWay() == 2) {
                    ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_source", 2);
                } else if (nativeDownloadModel.getSendInstallFinishWay() == 4) {
                    ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_source", 5);
                }
            }
            nativeDownloadModel.setIsListeningInstallFinish(false);
            if (MiuiMarketServiceImpl.INSTANCE.needUnRegisterMiuiBroadcast(nativeDownloadModel)) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleLink", "需要对小米商店的广播进行解注册");
                DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        MiuiMarketServiceImpl.INSTANCE.unRegisterMiuiBroadcast();
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
            AdEventHandler.getInstance().sendInstallFinishEvent(jSONObjectGenerateInstallFinishEventParams, nativeDownloadModel);
            ModelManager.getInstance().putNativeModel(nativeDownloadModel);
        }
    }

    public static JSONObject monitorDownloadInfo(JSONObject jSONObject, DownloadInfo downloadInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        if (jSONObject != null && downloadInfo != null) {
            int i5 = 1;
            if (DownloadSetting.obtain(downloadInfo.getId()).optInt("download_event_opt", 1) == 0) {
                return jSONObject;
            }
            try {
                jSONObject.put("download_id", downloadInfo.getId());
                jSONObject.put("name", downloadInfo.getName());
                jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.put("current_network_quality", NetTrafficManager.getInstance().getCurrentNetworkQuality().name());
                int i6 = 0;
                if (downloadInfo.isOnlyWifi()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("only_wifi", i);
                if (downloadInfo.isNeedHttpsToHttpRetry()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("need_https_degrade", i2);
                if (downloadInfo.isHttpsToHttpRetryUsed()) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("https_degrade_retry_used", i3);
                jSONObject.put("retry_count", downloadInfo.getRetryCount());
                jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
                if (downloadInfo.isBackUpUrlUsed()) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                jSONObject.put("backup_url_used", i4);
                if (downloadInfo.isNeedIndependentProcess()) {
                    i6 = 1;
                }
                jSONObject.put("need_independent_process", i6);
                jSONObject.put("total_retry_count", downloadInfo.getTotalRetryCount());
                jSONObject.put("cur_retry_time_in_total", downloadInfo.getCurRetryTimeInTotal());
                jSONObject.put("real_download_time", downloadInfo.getRealDownloadTime());
                jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
                jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
                jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
                jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
                jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
                jSONObject.put("md5", downloadInfo.getMd5());
                jSONObject.put("expect_file_length", downloadInfo.getExpectFileLength());
                jSONObject.put("retry_schedule_count", downloadInfo.getRetryScheduleCount());
                double curBytes = downloadInfo.getCurBytes() / 1048576.0d;
                double realDownloadTime = downloadInfo.getRealDownloadTime() / 1000.0d;
                if (curBytes > 0.0d && realDownloadTime > 0.0d) {
                    double d = curBytes / realDownloadTime;
                    try {
                        jSONObject.put("download_speed", d);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "monitorDownloadInfo", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Logger.d(TAG, "download speed : " + d + "MB/s");
                }
                if (downloadInfo.getBackUpUrls() != null) {
                    jSONObject.put("backup_url_count", downloadInfo.getBackUpUrls().size());
                    jSONObject.put("cur_backup_url_index", downloadInfo.getCurBackUpUrlIndex());
                }
                jSONObject.put("clear_space_restart_times", DownloadOptimizationManager.getInstance().getRestartTaskTimes(downloadInfo.getUrl()));
                jSONObject.put("mime_type", downloadInfo.getMimeType());
                if (!DownloadUtils.isNetworkConnected(GlobalInfo.getContext())) {
                    i5 = 2;
                }
                jSONObject.put("network_available", i5);
                jSONObject.put("status_code", downloadInfo.getHttpStatusCode());
                jSONObject.put("redirect_partial_url", downloadInfo.getRedirectPartialUrlResults());
                appendSpaceExtraInfo(jSONObject, downloadInfo);
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "monitorDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return jSONObject;
    }

    public static synchronized void onDownloadFinish(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) {
        if (downloadInfo == null) {
            TTDownloaderMonitor.inst().monitorDataError("onDownloadFinish info null");
            return;
        }
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("onDownloadFinish nativeModel null");
            return;
        }
        if (nativeDownloadModel.getDownloadStatus() != 1) {
            return;
        }
        NotificationPusher.getInstance().delayNotifyInstallApp(nativeDownloadModel);
        String strCheckPackageNameError = checkPackageNameError(downloadInfo, nativeDownloadModel);
        checkAppInfoError(downloadInfo, nativeDownloadModel);
        ModelManager.getInstance().correctModelsPkgName(downloadInfo.getUrl(), strCheckPackageNameError);
        Map<Long, NativeDownloadModel> mapCorrectNativeModelsPkgName = ModelManager.getInstance().correctNativeModelsPkgName(downloadInfo.getUrl(), strCheckPackageNameError);
        nativeDownloadModel.setTimeStamp(System.currentTimeMillis());
        nativeDownloadModel.setDownloadStatus(2);
        nativeDownloadModel.getModel().setPackageName(strCheckPackageNameError);
        mapCorrectNativeModelsPkgName.put(Long.valueOf(nativeDownloadModel.getId()), nativeDownloadModel);
        SharedPrefsManager.getInstance().saveNativeDownloadModels(mapCorrectNativeModelsPkgName.values());
        sendDownloadFinishEvent(nativeDownloadModel);
        DownloadRetainHelper.getInstance().removeUnFinishedRetainTimeStamp(nativeDownloadModel);
        if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeDownloadModel) && DownloadInsideHelper.checkTaskQueueOptOpen(nativeDownloadModel)) {
            DownloadTaskQueueManagementManager.getInstance().handleDownloadFinish(nativeDownloadModel);
        }
        if (nativeDownloadModel.getIsOrderDownload() == 1 && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("order_download_push_retain_opt", 0) == 1) {
            OrderDownloaderRetainHelper.getInstance().showOrderDownloadUnInstalledPush(nativeDownloadModel, downloadInfo);
        } else {
            DownloadRetainHelper.getInstance().delayNotifyInstallDownload(nativeDownloadModel.getModel(), downloadInfo);
        }
        nativeDownloadModel.setDownloadFinishTimeStamp(System.currentTimeMillis());
        DownloadDispatcher.getInstance().notifyDownloadFinished(downloadInfo, strCheckPackageNameError);
        if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType())) {
            DownloadInstallFinishChecker.getInstance().handleInstallFinishCheck(nativeDownloadModel, false);
            getInstance().tryRecordFileMd5(downloadInfo, nativeDownloadModel);
            if (nativeDownloadModel.enableBackDialog()) {
                AdDownloadDialogManager.Instance().addUninstalledInfo(downloadInfo.getId(), nativeDownloadModel.getId(), nativeDownloadModel.getExtValue(), strCheckPackageNameError, downloadInfo.getTitle(), nativeDownloadModel.getLogExtra(), downloadInfo.getTargetFilePath());
            }
        }
    }

    public synchronized void onAppInstalled(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (ToolUtils.isMainThread()) {
            TTDownloaderMonitor.inst().monitorDataError("handleAppInstalled in main thread.");
            return;
        }
        final NativeDownloadModel nativeModelByPkg = ModelManager.getInstance().getNativeModelByPkg(str);
        if (nativeModelByPkg == null) {
            InstalledAppManager.getInstance().add(str);
            return;
        }
        CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(nativeModelByPkg.getDownloadUrl());
        if (commonDownloadHandler != null) {
            commonDownloadHandler.notifyInstallFinish();
        }
        if (nativeModelByPkg.hasSendInstallFinish.get()) {
            return;
        }
        if (DownloadSetting.obtain(nativeModelByPkg.getDownloadId()).optInt("notification_opt_2") == 1) {
            DownloadNotificationManager.getInstance().cancelNotification(nativeModelByPkg.getDownloadId());
        }
        new AppInstallFinishInterceptor().invokeApp(nativeModelByPkg, new IAppDeepLinkCallback() { // from class: com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl.1
            @Override // com.ss.android.downloadlib.applink.IAppDeepLinkCallback
            public void onAppLink(boolean z) {
                String str2 = AdDownloadCompletedEventHandlerImpl.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appBackForeground->");
                sb.append(z);
                Logger.d(str2, StringBuilderCache.release(sb));
                if (z) {
                    if (AppLinkOptimiseHelper.invokeSwitchIsOpen(nativeModelByPkg) && nativeModelByPkg.hasDoingInstallFinishEvent.compareAndSet(false, true)) {
                        TTDownloaderLogger.INSTANCE.innerLogD(AdDownloadCompletedEventHandlerImpl.TAG, "onAppInstalled", "安装完成自动调起命中调起融合实验");
                        if (AdInstalledAppOpenSubManager.getInstance().tryAppLink(nativeModelByPkg, 4, str, GlobalInfo.getContext())) {
                            return;
                        }
                    }
                    if (AppLinkOptimiseHelper.dialogSwitchIsOpen(nativeModelByPkg) && nativeModelByPkg.getInstallScene() == 4) {
                        AdDownloadDialogManager.Instance().tryShowOpenAppDialog(nativeModelByPkg);
                        return;
                    }
                    return;
                }
                if ((Build.VERSION.SDK_INT >= 29 && DownloadSetting.obtainGlobal().optBugFix("not_auto_deeplink_above_androidq", true)) || !nativeModelByPkg.hasDoingInstallFinishEvent.compareAndSet(false, true)) {
                    return;
                }
                TTDownloaderLogger.INSTANCE.innerLogD(AdDownloadCompletedEventHandlerImpl.TAG, "onAppInstalled", "安装完成自动调起命中调起融合实验");
                if (AdInstalledAppOpenSubManager.getInstance().tryAppLink(nativeModelByPkg, 4, str, GlobalInfo.getContext()) || nativeModelByPkg.getInstallScene() != 4) {
                    return;
                }
                AdDownloadDialogManager.Instance().tryShowOpenAppDialog(nativeModelByPkg);
            }
        }, DownloadSettingUtils.getSetting(nativeModelByPkg).optInt("try_applink_delay_after_installed", 0));
        NotificationPusher.getInstance().delayNotifyOpenApp(nativeModelByPkg);
        if (nativeModelByPkg.getSendInstallFinishWay() == 0) {
            nativeModelByPkg.setSendInstallFinishWay(i);
        }
        trySendInstallFinishEvent(str, nativeModelByPkg);
        DownloadRetainHelper.getInstance().removeUnInstalledRetainTimeStamp(nativeModelByPkg);
        MarketDownloadRetainHelper.INSTANCE.recordMarketDownloadRecordPerRecord(nativeModelByPkg.getId(), 2);
        if (nativeModelByPkg.getInstalledDate() == 0) {
            nativeModelByPkg.getModel().setInstalledDate(System.currentTimeMillis());
        }
        AdDownloadDialogManager.Instance().resetReadyInstallPackage(str);
        DownloadInfo downloadInfo = getDownloadInfo(Downloader.getInstance(GlobalInfo.getContext()).getSuccessedDownloadInfosWithMimeType("application/vnd.android.package-archive"), str);
        if (downloadInfo != null) {
            if (DownloadSetting.obtain(downloadInfo.getId()).optInt("no_hide_notification") != 1) {
                DownloadNotificationManager.getInstance().hideNotification(downloadInfo.getId());
            }
            DownloadDispatcher.getInstance().notifyInstalled(downloadInfo, str);
            DownloadOptimizationManager.deleteFileWhenInstall(downloadInfo);
        } else {
            DownloadDispatcher.getInstance().notifyInstalled(null, str);
        }
    }

    public void trySendAndRefreshAdEvent(ConcurrentHashMap<Long, NativeDownloadModel> concurrentHashMap, int i) throws JSONException {
        int installScene;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (NativeDownloadModel nativeDownloadModel : concurrentHashMap.values()) {
            if (nativeDownloadModel.hasSendInstallFinish.get()) {
                if (jCurrentTimeMillis - nativeDownloadModel.getTimeStamp() >= DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("start_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(nativeDownloadModel.getId()));
                }
            } else if (nativeDownloadModel.getDownloadStatus() == 1) {
                if (trySendDownloadFailedFinallyEvent(nativeDownloadModel) <= 0 && jCurrentTimeMillis - nativeDownloadModel.getTimeStamp() >= DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("start_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(nativeDownloadModel.getId()));
                }
            } else if (nativeDownloadModel.getDownloadStatus() == 2) {
                if (ToolUtils.isInstalledApp(nativeDownloadModel)) {
                    TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
                    if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableUpdateDeleteForGame() == 1 && ToolUtils.isGameUnionLive(nativeDownloadModel.getExtra(), nativeDownloadModel.getModel().getId()) && !ToolUtils.isUpdateAppForGame(nativeDownloadModel)) {
                        return;
                    }
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    tTDownloaderLogger.innerLogD(TAG, "trySendAndRefreshAdEvent", "冷启兜底逻辑,检测到有安装完成的任务");
                    nativeDownloadModel.setSendInstallFinishWay(3);
                    String packageName = nativeDownloadModel.getPackageName();
                    if (nativeDownloadModel.getInstallScene() == 4) {
                        installScene = nativeDownloadModel.getInstallScene();
                    } else {
                        installScene = i;
                    }
                    JSONObject jSONObjectGenerateInstallFinishEventParams = generateInstallFinishEventParams(nativeDownloadModel, packageName, installScene);
                    ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_source", 4);
                    if (nativeDownloadModel.getMarketInstallFinishCheckTimeStamp() != 0) {
                        ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "market_install_finish_check_duration", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getMarketInstallFinishCheckTimeStamp()));
                    }
                    if (nativeDownloadModel.hasSendInstallFinish.compareAndSet(false, true)) {
                        ToolUtils.safePut(jSONObjectGenerateInstallFinishEventParams, "enable_applink_sdk", Integer.valueOf(nativeDownloadModel.isEnableAppLinkSdk() ? 1 : 0));
                        if (MiuiMarketServiceImpl.INSTANCE.needUnRegisterMiuiBroadcast(nativeDownloadModel)) {
                            tTDownloaderLogger.innerLogD(TAG, "handleLink", "需要对小米商店的广播进行解注册");
                            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11Xh
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AdDownloadCompletedEventHandlerImpl.lambda$trySendAndRefreshAdEvent$0();
                                }
                            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        }
                        AdEventHandler.getInstance().sendInstallFinishEvent(jSONObjectGenerateInstallFinishEventParams, nativeDownloadModel);
                    }
                    nativeDownloadModel.setIsListeningInstallFinish(false);
                    DownloadRetainHelper.getInstance().removeUnInstalledRetainTimeStamp(nativeDownloadModel);
                    MarketDownloadRetainHelper.INSTANCE.recordMarketDownloadRecordPerRecord(nativeDownloadModel.getId(), 2);
                    if (nativeDownloadModel.getInstalledDate() == 0) {
                        nativeDownloadModel.getModel().setInstalledDate(System.currentTimeMillis());
                    }
                    arrayList.add(Long.valueOf(nativeDownloadModel.getId()));
                    DownloadOptimizationManager.deleteDownloadFileWhenInstall(nativeDownloadModel);
                } else if (nativeDownloadModel.isListeningInstallFinish() && nativeDownloadModel.getInstallScene() == 4 && i == 1 && !ToolUtils.isInstalledApp(nativeDownloadModel)) {
                    TTDownloaderLogger.INSTANCE.innerLogD(TAG, "trySendAndRefreshAdEvent", "冷启兜底逻辑,对正在检测中的任务再进行一次检测");
                    DownloadInstallFinishChecker.getInstance().handleInstallFinishCheck(nativeDownloadModel, true);
                } else if (jCurrentTimeMillis - nativeDownloadModel.getTimeStamp() >= DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("finish_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(nativeDownloadModel.getId()));
                } else if (TextUtils.isEmpty(nativeDownloadModel.getPackageName())) {
                    arrayList.add(Long.valueOf(nativeDownloadModel.getId()));
                }
            } else {
                arrayList.add(Long.valueOf(nativeDownloadModel.getId()));
            }
        }
        ModelManager.getInstance().removeNativeModelsById(arrayList);
    }

    public void onAppJumpInstall(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel, int i) {
        onAppJumpInstall(downloadInfo, nativeDownloadModel, i, null);
    }

    public void tryListenInstallCorrect(NativeDownloadModel nativeDownloadModel, long j, boolean z) {
        checkIfInstallCanceled();
        if (z) {
            j = 5000;
        }
        DownloadComponentManager.getInstance().submitScheduledTask(new ListenInstallCorrectRunnable(nativeDownloadModel, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), j);
    }

    public static void checkPackageNameSame(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) throws JSONException {
        boolean z;
        try {
            PackageInfo packageInfo = AppDownloadUtils.getPackageInfo(downloadInfo, new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName()).getFile());
            int i = 1;
            if (packageInfo != null && m767x75bcc54b(packageInfo) != null && TextUtils.equals(m767x75bcc54b(packageInfo), nativeDownloadModel.getPackageName())) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i = 0;
            }
            jSONObject.putOpt("is_package_same", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "checkPackageNameSame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void tryListenInstallCorrect(NativeDownloadModel nativeDownloadModel, long j, int i) {
        JSONObject adSettingJson;
        if (!nativeDownloadModel.isListeningInstallCorrect()) {
            nativeDownloadModel.setIsListeningInstallCorrect(true);
            nativeDownloadModel.setInstallCorrectTimeStamp(j);
            DownloadInstallCorrectHelper.getInstance().saveInstallCorrectTimeStamp(nativeDownloadModel);
            if (!nativeDownloadModel.hasSendInstallCorrect.get()) {
                long jOptLong = DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("check_install_correct_delay_time", 1800000L);
                if (jOptLong == 1800000 && (adSettingJson = DownloadSettingUtils.getAdSettingJson()) != null) {
                    jOptLong = adSettingJson.optLong("check_install_correct_delay_time", 1800000L);
                }
                ListenInstallCorrectRunnable listenInstallCorrectRunnable = new ListenInstallCorrectRunnable(nativeDownloadModel, i);
                DownloadComponentManager.getInstance().submitScheduledTask(listenInstallCorrectRunnable, jOptLong);
                this.mListenInstallCorrectRunnable = listenInstallCorrectRunnable;
            }
        }
    }

    public JSONObject generateInstallFinishEventParams(NativeDownloadModel nativeDownloadModel, String str, int i) {
        int i2;
        int i3;
        Object obj;
        AhAttempt ahAttemptFromJson;
        JSONObject jSONObject = new JSONObject();
        try {
            DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId());
            jSONObject.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(i));
            EventAppendUtils.appendAhExtraInfo(jSONObject, nativeDownloadModel.getDownloadId());
            EventAppendUtils.appendPatchApplyArgJson(nativeDownloadModel, jSONObject);
            if (nativeDownloadModel.isUpdateDownload()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("is_update_download", i2);
            if (nativeDownloadModel.isInstallAfterBackApp()) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.put("install_after_back_app", i3);
            if (nativeDownloadModel.getSendInstallFinishWay() > 0) {
                jSONObject.putOpt("install_finish_send_way", Integer.valueOf(nativeDownloadModel.getSendInstallFinishWay()));
            }
            if (!TextUtils.isEmpty(nativeDownloadModel.getBeforeInstallFailedCodes())) {
                jSONObject.putOpt("before_install_failed_codes", nativeDownloadModel.getBeforeInstallFailedCodes());
            }
            if (nativeDownloadModel.isInstallAfterCleanSpace()) {
                obj = ProfileManager.VERSION;
            } else {
                obj = "2";
            }
            jSONObject.putOpt("clean_space_install_params", obj);
            jSONObject.putOpt("install_finish_check_loop_sum_time", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getStartInstallFinishLoopTimeStamp()));
            String string = null;
            if (downloadInfo != null) {
                monitorDownloadInfo(jSONObject, downloadInfo);
                try {
                    jSONObject.put("uninstall_resume_count", downloadInfo.getUninstallResumeCount());
                    if (nativeDownloadModel.getJumpInstallTime() > 0) {
                        jSONObject.put("install_time", System.currentTimeMillis() - nativeDownloadModel.getJumpInstallTime());
                    }
                    if (nativeDownloadModel.getFirstJumpInstallTime() > 0) {
                        jSONObject.putOpt("real_install_time", Long.valueOf(System.currentTimeMillis() - nativeDownloadModel.getFirstJumpInstallTime()));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "generateInstallFinishEventParams", "java/lang/Throwable", ProfileManager.VERSION);
                }
                String string2 = DownloadUtils.getString(downloadInfo.getTempCacheData().get("ah_attempt"), null);
                if (!TextUtils.isEmpty(string2) && (ahAttemptFromJson = AhAttempt.fromJson(string2)) != null) {
                    ahAttemptFromJson.appendJSONObject(jSONObject);
                }
            }
            try {
                int iCheckApkHijack = checkApkHijack(nativeDownloadModel, downloadInfo, str, jSONObject);
                jSONObject.put("fail_status", iCheckApkHijack);
                if (iCheckApkHijack == 3000) {
                    jSONObject.put("hijack", 2);
                } else if (iCheckApkHijack != 3001) {
                    jSONObject.put("hijack", 1);
                } else {
                    jSONObject.put("hijack", 0);
                }
                PackageManager packageManager = GlobalInfo.getContext().getPackageManager();
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, AppDownloadUtils.getPackageInfoFlag());
                if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                    string = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo).toString();
                }
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("installed_app_name", string);
                }
                nativeDownloadModel.setInstallFailedSendCount(nativeDownloadModel.getInstallFailedSendCount() + 1);
                jSONObject.put("install_failed_send_count", nativeDownloadModel.getInstallFailedSendCount());
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "generateInstallFinishEventParams", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return jSONObject;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private int checkApkHijack(NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo, String str, JSONObject jSONObject) {
        Context context = GlobalInfo.getContext();
        if (context == null) {
            return 3001;
        }
        int apkFileVersionCode = AppDownloadUtils.getApkFileVersionCode(context, downloadInfo);
        int versionCode = ToolUtils.getVersionCode(GlobalInfo.getContext(), str);
        if (apkFileVersionCode > 0 && versionCode > 0 && apkFileVersionCode != versionCode) {
            if (versionCode > apkFileVersionCode) {
                return 3011;
            }
            return 3010;
        }
        if (DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("install_finish_check_ttmd5", 1) == 1) {
            String string = KevaSpAopHook.getSharedPreferences(context, "sp_ttdownloader_md5", 0).getString(String.valueOf(nativeDownloadModel.getId()), null);
            if (TextUtils.isEmpty(string) && downloadInfo != null) {
                string = AntiHijackUtils.computeFileTTMd5(downloadInfo.getTargetFilePath());
            }
            int iCheckTTMd5 = AntiHijackUtils.checkTTMd5(string, AntiHijackUtils.getApkFilePath(str));
            try {
                jSONObject.put("ttmd5_status", iCheckTTMd5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "checkApkHijack", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (iCheckTTMd5 == 0) {
                return 3000;
            }
            if (iCheckTTMd5 == 1) {
                return 3002;
            }
        }
        return 3001;
    }

    public void onAppJumpInstall(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel, int i, BaseException baseException) {
        long jMax;
        if (downloadInfo != null && nativeDownloadModel != null) {
            checkIfInstallCanceled();
            if (nativeDownloadModel.getJumpInstallCount() == 0) {
                nativeDownloadModel.setFirstJumpInstallTime(System.currentTimeMillis());
            }
            nativeDownloadModel.setJumpInstallCount(nativeDownloadModel.getJumpInstallCount() + 1);
            DownloadDispatcher.getInstance().notifyJumpInstall(nativeDownloadModel);
            long jCurrentTimeMillis = System.currentTimeMillis();
            nativeDownloadModel.setJumpInstallTime(jCurrentTimeMillis);
            nativeDownloadModel.setAvailableSpaceBytes(ToolUtils.getAvailableSpaceBytes(Environment.getDataDirectory(), -1L));
            if (i != 2000) {
                jMax = 2000;
            } else {
                long jOptLong = DownloadSetting.obtain(downloadInfo.getId()).optLong("check_install_failed_delay_time", 120000L);
                if (jOptLong < 0) {
                    return;
                } else {
                    jMax = Math.max(jOptLong, 30000L);
                }
            }
            if (DownloadInsideHelper.isGameUnionLive(nativeDownloadModel.getModel()) && DownloadSetting.obtain(downloadInfo.getId()).optInt("check_install_correct", 1) == 1) {
                getInstance().tryListenInstallCorrect(nativeDownloadModel, jCurrentTimeMillis, i);
            }
            CheckInstallFailedRunnable checkInstallFailedRunnable = new CheckInstallFailedRunnable(nativeDownloadModel.getId(), downloadInfo.getId(), jCurrentTimeMillis, i, baseException);
            DownloadComponentManager.getInstance().submitScheduledTask(checkInstallFailedRunnable, jMax);
            this.mCheckInstallFailedRunnable = checkInstallFailedRunnable;
            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
        }
    }

    public void trySendClearSpaceEvent(DownloadInfo downloadInfo, long j, long j2, long j3, long j4, long j5, boolean z) throws JSONException {
        int i;
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo == null) {
            TTDownloaderMonitor.inst().monitorDataError("trySendClearSpaceEvent nativeModel null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("space_before", Double.valueOf(j / 1048576.0d));
            jSONObject.putOpt("space_cleaned", Double.valueOf((j2 - j) / 1048576.0d));
            jSONObject.putOpt("clean_up_time_cost", Long.valueOf(j4));
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("is_download_restarted", Integer.valueOf(i));
            jSONObject.putOpt("byte_required", Long.valueOf(j3));
            jSONObject.putOpt("byte_required_after", Double.valueOf((j3 - j2) / 1048576.0d));
            jSONObject.putOpt("clear_sleep_time", Long.valueOf(j5));
            EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
            AdEventHandler.getInstance().sendUnityEvent("cleanup", jSONObject, nativeModelByInfo);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.AdDownloadCompletedEventHandlerImpl", "trySendClearSpaceEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
