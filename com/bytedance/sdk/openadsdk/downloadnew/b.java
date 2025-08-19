package com.bytedance.sdk.openadsdk.downloadnew;

import O.O;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTDownloadEventLogger;
import com.bytedance.sdk.openadsdk.downloadnew.core.DialogBuilder;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import com.bytedance.sdk.openadsdk.downloadnew.core.IDialogStatusChangedListener;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTDownloadAdapter;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTDownloadVisitor;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTPermissionCallback;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadEventModel;
import com.bytedance.sdk.openadsdk.downloadnew.z;
import com.ss.android.download.api.DownloadConfigure;
import com.ss.android.download.api.config.AppStatusChangeListener;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.DownloadPermissionChecker;
import com.ss.android.download.api.config.DownloadSettings;
import com.ss.android.download.api.config.DownloadUIFactory;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.config.IEncryptor;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.config.IPermissionCallback;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.download.api.model.DownloadEventModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.MarketUriUtils;
import com.ss.android.downloadlib.utils.AntiHijackUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.depend.IDownloadSettings;
import com.ss.android.socialbase.downloader.depend.IInstallAppHandler;
import com.ss.android.socialbase.downloader.downloader.DownloaderBuilder;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class b {
    public static Map<Integer, ITTDownloadAdapter.OnEventLogHandler> dz;
    public static final DownloadCompletedListener q;
    public static Context rh;
    public static volatile String yv;
    public static ITTDownloadVisitor z;
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static boolean fo = true;

    /* renamed from: com.bytedance.sdk.openadsdk.downloadnew.b$4, reason: invalid class name */
    public static class AnonymousClass4 implements IInstallAppHandler {
        @Override // com.ss.android.socialbase.downloader.depend.IInstallAppHandler
        public boolean installApp(Intent intent) {
            return false;
        }
    }

    public static Map<Integer, ITTDownloadAdapter.OnEventLogHandler> z() {
        return dz;
    }

    public static void yv(Context context) {
        if (context == null && (context = TTAppContextHolder.getContext()) == null) {
            return;
        }
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (b.class) {
            if (!atomicBoolean.get()) {
                rh = context.getApplicationContext();
                if (rh() != null) {
                    String strInitPath = rh().initPath(fo);
                    if (!TextUtils.isEmpty(strInitPath)) {
                        yv = strInitPath;
                    }
                }
                atomicBoolean.set(fo(rh));
            }
        }
    }

    public static TTDownloader yv() {
        yv(getContext());
        return TTDownloader.inst(getContext());
    }

    public static boolean yv(String str, String str2, JSONObject jSONObject, Object obj) {
        Map<Integer, ITTDownloadAdapter.OnEventLogHandler> mapZ;
        boolean z2 = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && jSONObject != null && (mapZ = z()) != null) {
            for (Map.Entry<Integer, ITTDownloadAdapter.OnEventLogHandler> entry : mapZ.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                ITTDownloadAdapter.OnEventLogHandler value = entry.getValue();
                if (value != null) {
                    boolean zOnEventLog = value.onEventLog(iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str, str2, obj);
                    if (!z2 && !zOnEventLog) {
                        z2 = true;
                    }
                }
            }
        }
        return z2;
    }

    public static boolean yv(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            List<DownloadInfo> downloadingDownloadInfosWithMimeType = AppDownloader.getInstance().getDownloadingDownloadInfosWithMimeType(context);
            if (!downloadingDownloadInfosWithMimeType.isEmpty()) {
                for (DownloadInfo downloadInfo : downloadingDownloadInfosWithMimeType) {
                    if (downloadInfo != null && str.equals(downloadInfo.getUrl())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static Context getContext() {
        Context context = rh;
        if (context == null) {
            return TTAppContextHolder.getContext();
        }
        return context;
    }

    public static void fo() {
        yv().clearAllData();
        if (rh() != null) {
            rh().clearAllData(yv);
        }
    }

    public static ITTDownloadVisitor rh() {
        ITTDownloadVisitor iTTDownloadVisitor = z;
        if (iTTDownloadVisitor == null) {
            TTAdManager adManager = TTAdSdk.getAdManager();
            if (adManager == null) {
                return null;
            }
            return (ITTDownloadVisitor) adManager.getExtra(ITTDownloadVisitor.class, com.bytedance.sdk.openadsdk.downloadnew.fo.yv(1));
        }
        return iTTDownloadVisitor;
    }

    static {
        try {
            yv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(getContext(), Environment.DIRECTORY_DOWNLOADS).getPath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.downloadnew.b", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        q = new DownloadCompletedListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.6
            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public void onCanceled(DownloadInfo downloadInfo) {
                com.bytedance.sdk.openadsdk.api.fo.fo("TTDownloadVisitor", "completeListener: onCanceled");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public void onDownloadFinished(DownloadInfo downloadInfo, String str) {
                com.bytedance.sdk.openadsdk.api.fo.fo("TTDownloadVisitor", "completeListener: onDownloadFinished");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public void onInstalled(DownloadInfo downloadInfo, String str) {
                com.bytedance.sdk.openadsdk.api.fo.fo("TTDownloadVisitor", "completeListener: onInstalled");
                b.z(str);
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) {
                com.bytedance.sdk.openadsdk.api.fo.fo("TTDownloadVisitor", "completeListener: onDownloadFailed");
            }

            @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
            public void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                com.bytedance.sdk.openadsdk.api.fo.fo("TTDownloadVisitor", "completeListener: onDownloadStart");
            }
        };
    }

    /* renamed from: com.bytedance.sdk.openadsdk.downloadnew.b$b, reason: collision with other inner class name */
    public static class C0127b implements DownloadUIFactory {
        public final WeakReference<Context> yv;

        @Override // com.ss.android.download.api.config.DownloadUIFactory
        public Notification buildNotification(NotificationCompat.Builder builder) {
            return builder.build();
        }

        public C0127b(Context context) {
            this.yv = new WeakReference<>(context);
        }

        private DialogBuilder fo(final DownloadAlertDialogInfo downloadAlertDialogInfo) {
            DialogBuilder dialogBuilderBuilder = DialogBuilder.builder();
            dialogBuilderBuilder.setTitle(downloadAlertDialogInfo.mTitle);
            dialogBuilderBuilder.setMessage(downloadAlertDialogInfo.mMessage);
            dialogBuilderBuilder.setNegativeBtnText(downloadAlertDialogInfo.mNegativeBtnText);
            dialogBuilderBuilder.setPositiveBtnText(downloadAlertDialogInfo.mPositiveBtnText);
            dialogBuilderBuilder.setIcon(downloadAlertDialogInfo.mIcon);
            dialogBuilderBuilder.setDialogStatusChangedListener(new IDialogStatusChangedListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.b.1
                @Override // com.bytedance.sdk.openadsdk.downloadnew.core.IDialogStatusChangedListener
                public void onCancel(DialogInterface dialogInterface) {
                    DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                    if (onDialogStatusChangedListener != null) {
                        onDialogStatusChangedListener.onCancel(dialogInterface);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.downloadnew.core.IDialogStatusChangedListener
                public void onPositiveBtnClick(DialogInterface dialogInterface) {
                    DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                    if (onDialogStatusChangedListener != null) {
                        onDialogStatusChangedListener.onPositiveBtnClick(dialogInterface);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.downloadnew.core.IDialogStatusChangedListener
                public void onNegativeBtnClick(DialogInterface dialogInterface) {
                    DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                    if (onDialogStatusChangedListener != null) {
                        try {
                            onDialogStatusChangedListener.onNegativeBtnClick(dialogInterface);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.downloadnew.b$b$1", "onNegativeBtnClick", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
            return dialogBuilderBuilder;
        }

        @Override // com.ss.android.download.api.config.DownloadUIFactory
        /* renamed from: yv, reason: merged with bridge method [inline-methods] */
        public AlertDialog showAlertDialog(DownloadAlertDialogInfo downloadAlertDialogInfo) {
            if (downloadAlertDialogInfo != null && b.rh() != null) {
                Context context = downloadAlertDialogInfo.mContext;
                boolean z = false;
                if (context == null || !(context instanceof Activity)) {
                    ITTDownloadVisitor iTTDownloadVisitorRh = b.rh();
                    WeakReference<Context> weakReference = this.yv;
                    if (downloadAlertDialogInfo.mScene == 1) {
                        z = true;
                    }
                    iTTDownloadVisitorRh.showDialogByDelegate(weakReference, z, fo(downloadAlertDialogInfo));
                } else {
                    ITTDownloadVisitor iTTDownloadVisitorRh2 = b.rh();
                    Activity activity = (Activity) downloadAlertDialogInfo.mContext;
                    if (downloadAlertDialogInfo.mScene == 1) {
                        z = true;
                    }
                    return iTTDownloadVisitorRh2.showDialogBySelf(activity, z, fo(downloadAlertDialogInfo));
                }
            }
            return null;
        }

        @Override // com.ss.android.download.api.config.DownloadUIFactory
        public void showToastWithDuration(int i, Context context, DownloadModel downloadModel, String str, Drawable drawable, int i2) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.downloadnew.b$b", "showToastWithDuration", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("LibUIFactory", O.C("showToastWithDuration e ", e.getMessage()));
            }
        }
    }

    public static class yv implements DownloadEventLogger {
        @Override // com.ss.android.download.api.config.DownloadEventLogger
        public void onEvent(DownloadEventModel downloadEventModel) {
            com.bytedance.sdk.openadsdk.api.fo.fo("LibEventLogger", "onEvent called");
            yv(downloadEventModel, false);
            yv(downloadEventModel);
        }

        @Override // com.ss.android.download.api.config.DownloadEventLogger
        public void onV3Event(DownloadEventModel downloadEventModel) {
            com.bytedance.sdk.openadsdk.api.fo.fo("LibEventLogger", "onV3Event");
            yv(downloadEventModel, true);
        }

        private void yv(DownloadEventModel downloadEventModel) {
            JSONObject jSONObject;
            boolean z;
            if (downloadEventModel == null) {
                return;
            }
            Object extraObject = downloadEventModel.getExtraObject();
            if (extraObject instanceof JSONObject) {
                jSONObject = (JSONObject) extraObject;
            } else {
                jSONObject = null;
            }
            TTDownloadEventModel tTDownloadEventModelBuilder = TTDownloadEventModel.builder();
            tTDownloadEventModelBuilder.setTag(downloadEventModel.getTag());
            tTDownloadEventModelBuilder.setExtJson(downloadEventModel.getExtJson());
            tTDownloadEventModelBuilder.setMaterialMeta(jSONObject);
            tTDownloadEventModelBuilder.setLabel(downloadEventModel.getLabel());
            if (!"download_notification".equals(downloadEventModel.getTag()) && !"landing_h5_download_ad_button".equals(downloadEventModel.getTag())) {
                z = false;
            } else {
                z = true;
            }
            if (b.rh() != null) {
                b.rh().executeLogUpload(tTDownloadEventModelBuilder, z);
            }
        }

        private void yv(DownloadEventModel downloadEventModel, boolean z) {
            TTDownloadEventLogger tTDownloadEventLogger;
            if (b.rh() != null && (tTDownloadEventLogger = b.rh().getTTDownloadEventLogger()) != null && downloadEventModel != null) {
                if (tTDownloadEventLogger.shouldFilterOpenSdkLog() && b.rh().isOpenSdkEvent(downloadEventModel.toString())) {
                    return;
                }
                if (z) {
                    tTDownloadEventLogger.onV3Event(b.fo(downloadEventModel));
                } else {
                    tTDownloadEventLogger.onEvent(b.fo(downloadEventModel));
                }
            }
        }
    }

    public static boolean yv(Uri uri) {
        return MarketUriUtils.isMarketUri(uri);
    }

    public static void z(String str) {
        NativeDownloadModel nativeModelByPkg;
        JSONObject extra;
        if (!TextUtils.isEmpty(str) && (nativeModelByPkg = ModelManager.getInstance().getNativeModelByPkg(str)) != null && (extra = nativeModelByPkg.getExtra()) != null && rh() != null) {
            rh().checkAutoControl(extra, str);
        }
    }

    public static JSONObject fo(DownloadEventModel downloadEventModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", downloadEventModel.getCategory());
            jSONObject.put("tag", downloadEventModel.getTag());
            jSONObject.put("label", downloadEventModel.getLabel());
            jSONObject.put("isAd", downloadEventModel.isAd());
            jSONObject.put("adId", downloadEventModel.getAdId());
            jSONObject.put("logExtra", downloadEventModel.getLogExtra());
            jSONObject.put("extValue", downloadEventModel.getExtValue());
            jSONObject.put("extJson", downloadEventModel.getExtJson());
            jSONObject.put("paramsJson", downloadEventModel.getParamsJson());
            jSONObject.put("eventSource", downloadEventModel.getEventSource());
            jSONObject.put("extraObject", downloadEventModel.getExtraObject());
            jSONObject.put("clickTrackUrl", downloadEventModel.getClickTrackUrl());
            jSONObject.put("isV3", downloadEventModel.isV3());
            jSONObject.put("V3EventName", downloadEventModel.getV3EventName());
            jSONObject.put("V3EventParams", downloadEventModel.getV3EventParams());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.downloadnew.b", "fo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static boolean fo(Context context) {
        JSONObject jSONObject;
        TTDownloadEventLogger tTDownloadEventLogger;
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = "";
        }
        DownloadConfigure downloadConfigure = TTDownloader.inst(applicationContext).getDownloadConfigure("pangolin");
        if (downloadConfigure == null) {
            return false;
        }
        AppInfo.Builder builder = new AppInfo.Builder();
        builder.appId("143");
        builder.appName("open_news");
        builder.appVersion(BuildConfig.VERSION_NAME);
        builder.versionCode(String.valueOf(BuildConfig.VERSION_CODE));
        DownloadConfigure encryptor = downloadConfigure.setDownloadPermissionChecker(new z()).setEventLogger(new yv()).setDownloadUIFactory(new C0127b(applicationContext)).setDownloadNetworkFactory(new fo()).setDownloadSettings(new DownloadSettings() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.3
            @Override // com.ss.android.download.api.config.DownloadSettings
            public JSONObject get() {
                if (b.rh() != null) {
                    return b.rh().getDownloadSettings();
                }
                return new JSONObject();
            }
        }).setAppStatusChangeListener(new AppStatusChangeListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.2
            @Override // com.ss.android.download.api.config.AppStatusChangeListener
            public boolean isAppInBackground() {
                if (b.rh() != null) {
                    return b.rh().getAppIsBackground();
                }
                return false;
            }
        }).setAppInfo(builder.build()).setEncryptor(new IEncryptor() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.1
            @Override // com.ss.android.download.api.config.IEncryptor
            public byte[] encrypt(byte[] bArr, int i) {
                return new byte[0];
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append(packageName);
        sb.append(".TTFileProvider");
        DownloadConfigure fileProviderAuthority = encryptor.setFileProviderAuthority(StringBuilderCache.release(sb));
        if (rh() != null) {
            jSONObject = rh().getDownloadSettings();
        } else {
            jSONObject = new JSONObject();
        }
        fileProviderAuthority.initDownloader(yv(applicationContext, jSONObject)).configEnd();
        AntiHijackUtils.tryHookAms();
        if (rh() != null && (tTDownloadEventLogger = rh().getTTDownloadEventLogger()) != null) {
            tTDownloadEventLogger.onDownloadConfigReady();
            return true;
        }
        return true;
    }

    public static void yv(int i) {
        Map<Integer, ITTDownloadAdapter.OnEventLogHandler> map = dz;
        if (map != null) {
            map.remove(Integer.valueOf(i));
        }
    }

    public static void yv(String str) {
        if (!TextUtils.isEmpty(str)) {
            yv = str;
        }
    }

    public static class z implements DownloadPermissionChecker {
        @Override // com.ss.android.download.api.config.DownloadPermissionChecker
        public void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
        }

        @Override // com.ss.android.download.api.config.DownloadPermissionChecker
        public boolean hasPermission(Context context, String str) {
            if (b.rh() != null) {
                return b.rh().hasPermission(context, str);
            }
            return false;
        }

        @Override // com.ss.android.download.api.config.DownloadPermissionChecker
        public void requestPermission(Activity activity, String[] strArr, final IPermissionCallback iPermissionCallback) {
            if (b.rh() != null) {
                b.rh().requestPermission(activity, strArr, new ITTPermissionCallback() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.z.1
                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.ITTPermissionCallback
                    public void onGranted() {
                        IPermissionCallback iPermissionCallback2 = iPermissionCallback;
                        if (iPermissionCallback2 != null) {
                            iPermissionCallback2.onGranted();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.ITTPermissionCallback
                    public void onDenied(String str) {
                        IPermissionCallback iPermissionCallback2 = iPermissionCallback;
                        if (iPermissionCallback2 != null) {
                            iPermissionCallback2.onDenied(str);
                        }
                    }
                });
            }
        }
    }

    public static DownloaderBuilder yv(Context context, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("download_exp_switch_temp", 1040187391);
        DownloaderBuilder downloaderBuilder = new DownloaderBuilder(context);
        downloaderBuilder.downloadSetting(new IDownloadSettings() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.5
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadSettings
            public JSONObject get() {
                if (b.rh() != null) {
                    return b.rh().getDownloadSettings();
                }
                return new JSONObject();
            }
        });
        downloaderBuilder.downloadExpSwitch(iOptInt);
        downloaderBuilder.httpService(new rh());
        return downloaderBuilder;
    }

    public static boolean yv(Activity activity, final ExitInstallListener exitInstallListener) {
        return AdDownloadDialogManager.Instance().tryShowInstallDialogSync(activity, false, new AdDownloadDialogManager.OnExitClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.7
            @Override // com.ss.android.downloadlib.addownload.dialog.AdDownloadDialogManager.OnExitClickListener
            public void onExitClick() {
                ExitInstallListener exitInstallListener2 = exitInstallListener;
                if (exitInstallListener2 != null) {
                    exitInstallListener2.onExitInstall();
                }
            }
        });
    }

    public static void yv(int i, ITTDownloadAdapter.OnEventLogHandler onEventLogHandler) {
        if (onEventLogHandler != null) {
            if (dz == null) {
                dz = Collections.synchronizedMap(new WeakHashMap());
            }
            dz.put(Integer.valueOf(i), onEventLogHandler);
        }
    }

    /* loaded from: classes3.dex */
    public static class rh implements IDownloadHttpService {
        @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpService
        public IDownloadHttpConnection downloadWithConnection(int i, String str, List<HttpHeader> list) {
            final z.yv yvVarYv = com.bytedance.sdk.openadsdk.downloadnew.z.yv(str, list);
            if (yvVarYv != null) {
                return new IDownloadHttpConnection() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.rh.1
                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
                    public void cancel() {
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
                    public InputStream getInputStream() {
                        return yvVarYv.yv;
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
                    public int getResponseCode() {
                        return yvVarYv.z;
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpConnection
                    public void end() {
                        try {
                            yvVarYv.b.disconnect();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.downloadnew.b$rh$1", "end", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection
                    public String getResponseHeaderField(String str2) {
                        Map<String, String> map = yvVarYv.fo;
                        if (map != null) {
                            return map.get(str2);
                        }
                        return null;
                    }
                };
            }
            return null;
        }
    }

    public static class fo implements DownloadNetworkFactory {
        public fo() {
        }

        @Override // com.ss.android.download.api.config.DownloadNetworkFactory
        public void execute(String str, String str2, Map<String, Object> map, final IHttpCallback iHttpCallback) {
            str.getClass();
            int i = 0;
            if (!str.equals("GET") && str.equals("POST")) {
                i = 1;
            }
            if (b.rh() != null) {
                b.rh().execute(i, str2, map, new ITTHttpCallback() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.fo.1
                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback
                    public void onError(Throwable th) {
                        IHttpCallback iHttpCallback2 = iHttpCallback;
                        if (iHttpCallback2 != null) {
                            iHttpCallback2.onError(th);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback
                    public void onResponse(String str3) {
                        IHttpCallback iHttpCallback2 = iHttpCallback;
                        if (iHttpCallback2 != null) {
                            iHttpCallback2.onResponse(str3);
                        }
                    }
                });
            }
        }

        @Override // com.ss.android.download.api.config.DownloadNetworkFactory
        public void postBody(String str, byte[] bArr, String str2, int i, final IHttpCallback iHttpCallback) {
            if (b.rh() != null) {
                b.rh().postBody(str, bArr, str2, new ITTHttpCallback() { // from class: com.bytedance.sdk.openadsdk.downloadnew.b.fo.2
                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback
                    public void onError(Throwable th) {
                        IHttpCallback iHttpCallback2 = iHttpCallback;
                        if (iHttpCallback2 != null) {
                            iHttpCallback2.onError(th);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback
                    public void onResponse(String str3) {
                        IHttpCallback iHttpCallback2 = iHttpCallback;
                        if (iHttpCallback2 != null) {
                            iHttpCallback2.onResponse(str3);
                        }
                    }
                });
            }
        }
    }

    public static boolean yv(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return yv().getAdWebViewDownloadManager().tryOpenMarket(context, uri, downloadModel, downloadEventConfig, downloadController);
    }

    public static boolean yv(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return yv().getAdWebViewDownloadManager().tryOpenMarket(context, uri, downloadModel, downloadEventConfig, downloadController, iDownloadButtonClickListener);
    }
}
