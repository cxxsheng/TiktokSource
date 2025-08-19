package com.ss.android.downloadlib.addownload.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DelayInstallModel;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.Chain;
import com.ss.android.downloadlib.utils.TLogger;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdDownloadDialogManager {
    public static final String TAG = "AdDownloadDialogManager";
    public static AdDownloadDialogManager sInstance;
    public boolean mHasShownInstallDialog;
    public String mReadyInstallPackage;
    public AdDownloadDialogSpHelper mSpHelper;
    public CopyOnWriteArrayList<DelayInstallModel> mUnInstalledInfoList;

    public interface OnExitClickListener {
        void onExitClick();
    }

    public void resetInstallDialogHasShown() {
        this.mHasShownInstallDialog = false;
    }

    public static AdDownloadDialogManager Instance() {
        if (sInstance == null) {
            sInstance = new AdDownloadDialogManager();
        }
        return sInstance;
    }

    public AdDownloadDialogManager() {
        AdDownloadDialogSpHelper adDownloadDialogSpHelper = new AdDownloadDialogSpHelper();
        this.mSpHelper = adDownloadDialogSpHelper;
        this.mUnInstalledInfoList = adDownloadDialogSpHelper.loadInfoFromSp("sp_ad_install_back_dialog", "key_uninstalled_list");
    }

    public boolean isPackageReadyToInstall(String str) {
        return TextUtils.equals(this.mReadyInstallPackage, str);
    }

    public void resetReadyInstallPackage(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mReadyInstallPackage = "";
        } else {
            if (!TextUtils.equals(this.mReadyInstallPackage, str)) {
                return;
            }
            this.mReadyInstallPackage = "";
        }
    }

    public void tryShowOpenAppDialog(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_open_app_dialog", 0) == 1 && !nativeDownloadModel.isShowAppDialog() && nativeDownloadModel.enableNewActivity()) {
            nativeDownloadModel.setIsShowAppDialog(true);
            TTDelegateActivity.showOpenAppDialog(nativeDownloadModel);
        }
    }

    public DownloadInfo findSuitableDownloadedMiniApk(Context context) {
        long lastActiveTimpstamp;
        IAdSDKSettingsProvider iAdSDKSettingsProvider;
        List<DownloadInfo> successedDownloadInfosWithMimeType;
        DownloadInfo downloadInfo = null;
        try {
            lastActiveTimpstamp = TTDownloader.inst(context).getLastActiveTimpstamp();
            iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.AdDownloadDialogManager", "findSuitableDownloadedMiniApk", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_miniapp_dialog", 0) == 0 || (successedDownloadInfosWithMimeType = Downloader.getInstance(context).getSuccessedDownloadInfosWithMimeType("application/vnd.android.package-archive")) == null || successedDownloadInfosWithMimeType.isEmpty()) {
            return null;
        }
        long j = 0;
        for (DownloadInfo downloadInfo2 : successedDownloadInfosWithMimeType) {
            if (downloadInfo2 != null && !ToolUtils.isInstalledApp(context, downloadInfo2.getPackageName()) && ToolUtils.exists(downloadInfo2.getTargetFilePath())) {
                long jLastModified = new File(downloadInfo2.getTargetFilePath()).lastModified();
                if (jLastModified >= lastActiveTimpstamp && downloadInfo2.getExtra() != null) {
                    try {
                        if (new JSONObject(downloadInfo2.getExtra()).has("isMiniApp") && (j == 0 || jLastModified > j)) {
                            downloadInfo = downloadInfo2;
                            j = jLastModified;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.di.AdDownloadDialogManager", "findSuitableDownloadedMiniApk", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
        }
        return downloadInfo;
    }

    public boolean tryShowInstallDialogSync(Activity activity, boolean z, OnExitClickListener onExitClickListener) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if ((iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_install_app_dialog") != 1) && !this.mHasShownInstallDialog) {
            return showInstallDialog(activity, findSuitableDownloadedMiniApk(activity), z, onExitClickListener);
        }
        return false;
    }

    public Chain<DownloadInfo, Boolean> tryShowInstallDialog(final Activity activity, final boolean z, final OnExitClickListener onExitClickListener) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowInstallDialog canBackRefresh:");
        sb.append(z);
        TLogger.v(str, StringBuilderCache.release(sb), null);
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if ((iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_install_app_dialog") != 1) && !this.mHasShownInstallDialog) {
            return Chain.createOnCpu(new Chain.IRun<Object, DownloadInfo>() { // from class: com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ss.android.downloadlib.utils.Chain.IRun
                /* renamed from: run */
                public DownloadInfo mo769run(Object obj) {
                    return AdDownloadDialogManager.this.findSuitableDownloadedMiniApk(GlobalInfo.getContext());
                }
            }, null).nextOnMain(new Chain.IRun<DownloadInfo, Boolean>() { // from class: com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.2
                @Override // com.ss.android.downloadlib.utils.Chain.IRun
                /* renamed from: run, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public Boolean mo769run(DownloadInfo downloadInfo) {
                    return Boolean.valueOf(AdDownloadDialogManager.this.showInstallDialog(activity, downloadInfo, z, onExitClickListener));
                }
            });
        }
        return Chain.createOnMain(new Chain.IRun<DownloadInfo, Boolean>() { // from class: com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.1
            @Override // com.ss.android.downloadlib.utils.Chain.IRun
            /* renamed from: run, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Boolean mo769run(DownloadInfo downloadInfo) {
                return Boolean.FALSE;
            }
        }, null);
    }

    public void showPopDialog(Context context, DelayInstallModel delayInstallModel, boolean z, OnExitClickListener onExitClickListener) throws JSONException {
        this.mUnInstalledInfoList.clear();
        showBackInstallDialog(context, delayInstallModel, onExitClickListener, z);
        this.mHasShownInstallDialog = true;
        TTDownloader.inst(context).updateLastActiveTimpstamp();
        this.mSpHelper.cleanSpKey("sp_ad_install_back_dialog", "key_uninstalled_list");
        TLogger.v(TAG, "tryShowInstallDialog isShow:true", null);
    }

    private void showBackInstallDialog(final Context context, final DelayInstallModel delayInstallModel, final OnExitClickListener onExitClickListener, boolean z) throws JSONException {
        String str;
        String appName;
        String str2;
        final NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(delayInstallModel.getAdId());
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("showBackInstallDialog nativeModel null");
            return;
        }
        IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        if (iAdHostUIProvider != null) {
            DownloadAlertDialogInfo.Builder builder = new DownloadAlertDialogInfo.Builder(context);
            if (z) {
                str = "应用安装确认";
            } else {
                str = "退出确认";
            }
            builder.setTitle(str);
            Object[] objArr = new Object[1];
            if (TextUtils.isEmpty(delayInstallModel.getAppName())) {
                appName = "刚刚下载的应用";
            } else {
                appName = delayInstallModel.getAppName();
            }
            objArr[0] = appName;
            builder.setMessage(String.format("%1$s下载完成，是否立即安装？", objArr));
            builder.setPositiveBtnText("立即安装");
            if (z) {
                str2 = "暂不安装";
            } else {
                str2 = String.format("退出%1$s", context.getResources().getString(context.getApplicationContext().getApplicationInfo().labelRes));
            }
            builder.setNegativeBtnText(str2);
            builder.setCancelableOnTouchOutside(false);
            builder.setIcon(ToolUtils.getApkIconFromApk(context, delayInstallModel.getFileName()));
            builder.setDialogStatusChangedListener(new DownloadAlertDialogInfo.OnDialogStatusChangedListener() { // from class: com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.4
                @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                public void onCancel(DialogInterface dialogInterface) {
                    AdDownloadDialogManager.this.resetReadyInstallPackage("");
                }

                @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                public void onNegativeBtnClick(DialogInterface dialogInterface) throws JSONException {
                    AdEventHandler.getInstance().sendEvent("backdialog_exit", nativeDownloadModel);
                    OnExitClickListener onExitClickListener2 = onExitClickListener;
                    if (onExitClickListener2 != null) {
                        onExitClickListener2.onExitClick();
                    }
                    AdDownloadDialogManager.this.resetReadyInstallPackage("");
                    dialogInterface.dismiss();
                }

                @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                public void onPositiveBtnClick(DialogInterface dialogInterface) throws JSONException {
                    AdEventHandler.getInstance().sendEvent("backdialog_install", nativeDownloadModel);
                    AppDownloader.startInstall(context, (int) delayInstallModel.getDownloadId());
                    dialogInterface.dismiss();
                }
            });
            builder.setScene(1);
            if (iAdHostUIProvider.showDialog(builder.build()) != null) {
                AdEventHandler.getInstance().sendEvent("backdialog_show", nativeDownloadModel);
            }
        } else {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "showBackInstallDialog", "未获取到UI相关能力,无法展示dialog");
        }
        this.mReadyInstallPackage = delayInstallModel.getPackageName();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019 A[Catch: Exception -> 0x00f6, TryCatch #0 {Exception -> 0x00f6, blocks: (B:4:0x0003, B:8:0x000e, B:12:0x0019, B:14:0x0021, B:17:0x0054, B:18:0x0061, B:19:0x006b, B:21:0x0071, B:23:0x0079, B:25:0x0087, B:27:0x0091, B:31:0x009e, B:33:0x00ab, B:34:0x00ae, B:35:0x00c5), top: B:40:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: Exception -> 0x00f6, TryCatch #0 {Exception -> 0x00f6, blocks: (B:4:0x0003, B:8:0x000e, B:12:0x0019, B:14:0x0021, B:17:0x0054, B:18:0x0061, B:19:0x006b, B:21:0x0071, B:23:0x0079, B:25:0x0087, B:27:0x0091, B:31:0x009e, B:33:0x00ab, B:34:0x00ae, B:35:0x00c5), top: B:40:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean showInstallDialog(android.app.Activity r12, com.ss.android.socialbase.downloader.model.DownloadInfo r13, boolean r14, com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.OnExitClickListener r15) {
        /*
            r11 = this;
            r10 = 0
            if (r13 != 0) goto Lc
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.download.api.model.DelayInstallModel> r0 = r11.mUnInstalledInfoList     // Catch: java.lang.Exception -> Lf6
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> Lf6
            if (r0 == 0) goto Lc
            return r10
        Lc:
            if (r12 == 0) goto L105
            boolean r0 = r12.isFinishing()     // Catch: java.lang.Exception -> Lf6
            if (r0 != 0) goto L105
            r4 = 1
            r0 = 0
            if (r13 == 0) goto L51
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.download.api.model.DelayInstallModel> r2 = r11.mUnInstalledInfoList     // Catch: java.lang.Exception -> Lf6
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Exception -> Lf6
            if (r2 == 0) goto L54
            com.ss.android.download.api.model.DelayInstallModel$Builder r5 = new com.ss.android.download.api.model.DelayInstallModel$Builder     // Catch: java.lang.Exception -> Lf6
            r5.<init>()     // Catch: java.lang.Exception -> Lf6
            int r2 = r13.getId()     // Catch: java.lang.Exception -> Lf6
            long r2 = (long) r2     // Catch: java.lang.Exception -> Lf6
            r5.downloadId(r2)     // Catch: java.lang.Exception -> Lf6
            r5.adId(r0)     // Catch: java.lang.Exception -> Lf6
            r5.extValue(r0)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = r13.getPackageName()     // Catch: java.lang.Exception -> Lf6
            r5.packageName(r0)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = r13.getTitle()     // Catch: java.lang.Exception -> Lf6
            r5.appName(r0)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = r13.getFilePackageName()     // Catch: java.lang.Exception -> Lf6
            r5.fileName(r0)     // Catch: java.lang.Exception -> Lf6
            com.ss.android.download.api.model.DelayInstallModel r0 = r5.build()     // Catch: java.lang.Exception -> Lf6
            r11.showPopDialog(r12, r0, r14, r15)     // Catch: java.lang.Exception -> Lf6
            return r4
        L51:
            r8 = 0
            goto L61
        L54:
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> Lf6
            java.lang.String r2 = r13.getTargetFilePath()     // Catch: java.lang.Exception -> Lf6
            r3.<init>(r2)     // Catch: java.lang.Exception -> Lf6
            long r8 = r3.lastModified()     // Catch: java.lang.Exception -> Lf6
        L61:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.download.api.model.DelayInstallModel> r3 = r11.mUnInstalledInfoList     // Catch: java.lang.Exception -> Lf6
            int r2 = r3.size()     // Catch: java.lang.Exception -> Lf6
            java.util.ListIterator r5 = r3.listIterator(r2)     // Catch: java.lang.Exception -> Lf6
        L6b:
            boolean r2 = r5.hasPrevious()     // Catch: java.lang.Exception -> Lf6
            if (r2 == 0) goto L9c
            java.lang.Object r7 = r5.previous()     // Catch: java.lang.Exception -> Lf6
            com.ss.android.download.api.model.DelayInstallModel r7 = (com.ss.android.download.api.model.DelayInstallModel) r7     // Catch: java.lang.Exception -> Lf6
            if (r7 == 0) goto L6b
            android.content.Context r3 = com.ss.android.downloadlib.addownload.GlobalInfo.getContext()     // Catch: java.lang.Exception -> Lf6
            java.lang.String r2 = r7.getPackageName()     // Catch: java.lang.Exception -> Lf6
            boolean r2 = com.ss.android.downloadlib.utils.ToolUtils.isInstalledApp(r3, r2)     // Catch: java.lang.Exception -> Lf6
            if (r2 != 0) goto L6b
            java.lang.String r2 = r7.getFileName()     // Catch: java.lang.Exception -> Lf6
            boolean r2 = com.ss.android.downloadlib.utils.ToolUtils.exists(r2)     // Catch: java.lang.Exception -> Lf6
            if (r2 == 0) goto L6b
            java.lang.String r3 = r7.getFileName()     // Catch: java.lang.Exception -> Lf6
            boolean r2 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> Lf6
            if (r2 == 0) goto L9e
            return r10
        L9c:
            r4 = 0
            goto Lae
        L9e:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> Lf6
            r2.<init>(r3)     // Catch: java.lang.Exception -> Lf6
            long r5 = r2.lastModified()     // Catch: java.lang.Exception -> Lf6
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 < 0) goto Lc5
            r11.showPopDialog(r12, r7, r14, r15)     // Catch: java.lang.Exception -> Lf6
        Lae:
            java.lang.String r2 = com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.TAG     // Catch: java.lang.Exception -> Lf6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = "tryShowInstallDialog isShow:"
            r1.append(r0)     // Catch: java.lang.Exception -> Lf6
            r1.append(r4)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lf6
            r0 = 0
            com.ss.android.downloadlib.utils.TLogger.v(r2, r1, r0)     // Catch: java.lang.Exception -> Lf6
            goto Lf5
        Lc5:
            com.ss.android.download.api.model.DelayInstallModel$Builder r5 = new com.ss.android.download.api.model.DelayInstallModel$Builder     // Catch: java.lang.Exception -> Lf6
            r5.<init>()     // Catch: java.lang.Exception -> Lf6
            int r2 = r13.getId()     // Catch: java.lang.Exception -> Lf6
            long r2 = (long) r2     // Catch: java.lang.Exception -> Lf6
            r5.downloadId(r2)     // Catch: java.lang.Exception -> Lf6
            r5.adId(r0)     // Catch: java.lang.Exception -> Lf6
            r5.extValue(r0)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = r13.getPackageName()     // Catch: java.lang.Exception -> Lf6
            r5.packageName(r0)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = r13.getTitle()     // Catch: java.lang.Exception -> Lf6
            r5.appName(r0)     // Catch: java.lang.Exception -> Lf6
            java.lang.String r0 = r13.getTargetFilePath()     // Catch: java.lang.Exception -> Lf6
            r5.fileName(r0)     // Catch: java.lang.Exception -> Lf6
            com.ss.android.download.api.model.DelayInstallModel r0 = r5.build()     // Catch: java.lang.Exception -> Lf6
            r11.showPopDialog(r12, r0, r14, r15)     // Catch: java.lang.Exception -> Lf6
            goto Lae
        Lf5:
            return r4
        Lf6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.dow1.add1.di.AdDownloadDialogManager"
            java.lang.String r0 = "showInstallDialog"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L105:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.showInstallDialog(android.app.Activity, com.ss.android.socialbase.downloader.model.DownloadInfo, boolean, com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager$OnExitClickListener):boolean");
    }

    public void addUninstalledInfo(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        for (int i = 0; i < this.mUnInstalledInfoList.size(); i++) {
            DelayInstallModel delayInstallModel = this.mUnInstalledInfoList.get(i);
            if (delayInstallModel != null && delayInstallModel.getAdId() == j2) {
                CopyOnWriteArrayList<DelayInstallModel> copyOnWriteArrayList = this.mUnInstalledInfoList;
                DelayInstallModel.Builder builder = new DelayInstallModel.Builder();
                builder.downloadId(j);
                builder.adId(j2);
                builder.extValue(j3);
                builder.packageName(str);
                builder.appName(str2);
                builder.logExtra(str3);
                builder.fileName(str4);
                copyOnWriteArrayList.set(i, builder.build());
                this.mSpHelper.updateInfoToSp("sp_ad_install_back_dialog", "key_uninstalled_list", this.mUnInstalledInfoList);
                return;
            }
        }
        CopyOnWriteArrayList<DelayInstallModel> copyOnWriteArrayList2 = this.mUnInstalledInfoList;
        DelayInstallModel.Builder builder2 = new DelayInstallModel.Builder();
        builder2.downloadId(j);
        builder2.adId(j2);
        builder2.extValue(j3);
        builder2.packageName(str);
        builder2.appName(str2);
        builder2.logExtra(str3);
        builder2.fileName(str4);
        copyOnWriteArrayList2.add(builder2.build());
        this.mSpHelper.updateInfoToSp("sp_ad_install_back_dialog", "key_uninstalled_list", this.mUnInstalledInfoList);
    }
}
