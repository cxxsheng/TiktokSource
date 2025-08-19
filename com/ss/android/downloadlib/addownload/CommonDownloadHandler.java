package com.ss.android.downloadlib.addownload;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.config.IPermissionCallback;
import com.ss.android.download.api.config.OnItemClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.download.AppPkgInfo;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.chain.TTDownloadChain;
import com.ss.android.downloadlib.addownload.chain.intercept.AdBeginDownloadIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdComplianceIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdInstalledAppIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdLandingPageIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdOpenMarketIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdOrderDownloadIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdOtherDownloadIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdPauseDownloadIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdQuickAppIntercept;
import com.ss.android.downloadlib.addownload.chain.intercept.AdResumeDownloadIntercept;
import com.ss.android.downloadlib.addownload.compliance.AdComplianceChecker;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.addownload.pause.CancelPauseInterceptorManager;
import com.ss.android.downloadlib.addownload.pause.IPauseCallback;
import com.ss.android.downloadlib.addownload.pause.PauseInterceptorManager;
import com.ss.android.downloadlib.applink.AdAppLinkManager;
import com.ss.android.downloadlib.applink.IDownloadClickInterceptor;
import com.ss.android.downloadlib.downloader.NotificationPusher;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.AsyncTaskUtils;
import com.ss.android.downloadlib.utils.Chain;
import com.ss.android.downloadlib.utils.DirUtils;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.downloadlib.utils.WeakHandler;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.DownloadProcessDispatcher;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CommonDownloadHandler implements DownloadHandler, WeakHandler.IHandler {
    public static final String TAG = "CommonDownloadHandler";
    public CleanSpaceHelper mCleanHelper;
    public WeakReference<Context> mContextRef;
    public DownloadModel mCurrentDownloadModel;
    public long mCurrentId;
    public SoftReference<IDownloadButtonClickListener> mDownloadButtonClickListener;
    public DownloadController mDownloadController;
    public DownloadEventConfig mDownloadEventConfig;
    public DownloadInfo mDownloadInfo;
    public final WeakHandler mDownloadInfoChangeHandler;
    public final IDownloadListener mDownloadListener;
    public String mHandlerTaskKey;
    public DownloadHelper mHelper;
    public QueryDownloadInfoTaskWithNewDownloader mInfoTaskWithNewDownloader;
    public boolean mIsBind;
    public boolean mIsNormalScene;
    public SoftReference<OnItemClickListener> mItemClickListener;
    public long mLastWorkTime;
    public final Map<Integer, Object> mStatusChangeListenerMap;
    public DownloadShortInfo mTempDownloadShortInfo;

    public interface DownloadInvoker {
        void invoke();
    }

    public interface IFetchApkSizeListener {
        void onFetchEnd(long j);
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public boolean isSupportSilentDownload() {
        return false;
    }

    public class BindDownloadInfo {
        public DownloadInfo mDownloadInfo;
        public DownloadInstallInfo mDownloadInstallInfo;

        public DownloadInfo getDownloadInfo() {
            return this.mDownloadInfo;
        }

        public DownloadInstallInfo getDownloadInstallInfo() {
            return this.mDownloadInstallInfo;
        }

        public BindDownloadInfo(DownloadInfo downloadInfo, DownloadInstallInfo downloadInstallInfo) {
            this.mDownloadInfo = downloadInfo;
            this.mDownloadInstallInfo = downloadInstallInfo;
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public String getDownloadTaskKey() {
        return this.mHandlerTaskKey;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public long getLastWorkTime() {
        return this.mLastWorkTime;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public boolean isBind() {
        return this.mIsBind;
    }

    public Map<Integer, Object> getStatusChangeListenerMap() {
        return new ConcurrentHashMap(this.mStatusChangeListenerMap);
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public long getDownloadAdId() {
        DownloadModel downloadModel = this.mCurrentDownloadModel;
        if (downloadModel == null) {
            return -1L;
        }
        return downloadModel.getId();
    }

    public DownloadShortInfo getTempDownloadShortInfo() {
        if (this.mTempDownloadShortInfo == null) {
            this.mTempDownloadShortInfo = new DownloadShortInfo();
        }
        return this.mTempDownloadShortInfo;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public boolean isDownloadStarted() {
        DownloadInfo downloadInfo = this.mDownloadInfo;
        if (downloadInfo != null && downloadInfo.getStatus() != 0) {
            return true;
        }
        return false;
    }

    public void notifyInstallFinish() {
        this.mDownloadInfoChangeHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = DownloadHelper.getDownloadListeners(DownloadStatusChangeListener.class, CommonDownloadHandler.this.mStatusChangeListenerMap).iterator();
                while (it.hasNext()) {
                    ((DownloadStatusChangeListener) it.next()).onInstalled(CommonDownloadHandler.this.getTempDownloadShortInfo());
                }
            }
        });
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public void resetHandlerInfo() {
        ModelManager.getInstance().removeMemoryCaches(this.mCurrentId);
    }

    private DownloadController getDownloadController() {
        if (this.mDownloadController == null) {
            AdDownloadController.Builder builder = new AdDownloadController.Builder();
            builder.setDefaultControllerSign(true);
            this.mDownloadController = builder.build();
        }
        return this.mDownloadController;
    }

    private DownloadEventConfig getDownloadEventConfig() {
        DownloadEventConfig downloadEventConfig = this.mDownloadEventConfig;
        if (downloadEventConfig == null) {
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setDefaultEventConfigSign(true);
            return builder.build();
        }
        return downloadEventConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performButtonClickWithNewDownloader$1() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ToolUtils.safePut(jSONObject, "cancel_source", "local");
        cancelDownload(true, jSONObject);
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null && weakReference.get() != null) {
            return this.mContextRef.get();
        }
        return GlobalInfo.getContext();
    }

    public CommonDownloadHandler() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "CommonDownloadHandler_<init>_mDownloadInfoChangeHandler");
        WeakHandler weakHandler2 = weakHandler;
        this.mDownloadInfoChangeHandler = weakHandler2;
        this.mStatusChangeListenerMap = new ConcurrentHashMap();
        this.mDownloadListener = new DownloadHelper.AppDownloadListener(weakHandler2);
        this.mCurrentId = -1L;
        this.mCurrentDownloadModel = null;
        this.mDownloadEventConfig = null;
        this.mDownloadController = null;
        this.mHelper = new DownloadHelper();
        this.mCleanHelper = new CleanSpaceHelper(weakHandler2);
    }

    private boolean downloadButtonClickCallback() throws JSONException {
        SoftReference<IDownloadButtonClickListener> softReference = this.mDownloadButtonClickListener;
        if (softReference != null && softReference.get() != null) {
            this.mDownloadButtonClickListener.get().handleComplianceDialog(true);
            this.mDownloadButtonClickListener = null;
            return true;
        }
        TTDownloaderMonitor.inst().monitorPathError("mDownloadButtonClickListener has recycled");
        return false;
    }

    public void resetDownloadStatus() {
        if (this.mStatusChangeListenerMap.size() == 0) {
            return;
        }
        Iterator it = DownloadHelper.getDownloadListeners(DownloadStatusChangeListener.class, this.mStatusChangeListenerMap).iterator();
        while (it.hasNext()) {
            ((DownloadStatusChangeListener) it.next()).onIdle();
        }
        DownloadInfo downloadInfo = this.mDownloadInfo;
        if (downloadInfo != null) {
            downloadInfo.setStatus(-4);
        }
    }

    private void handleClickIdService() {
        if ((this.mCurrentDownloadModel instanceof AdDownloadModel) && (this.mDownloadController instanceof AdDownloadController) && GlobalInfo.getContext() != null) {
            DownloadClickIdManager.getInstance().insertByContentProvider((AdDownloadModel) this.mCurrentDownloadModel, (AdDownloadController) this.mDownloadController, new IDownloadContentProviderCallback() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.2
                @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback
                public void onFail(JSONObject jSONObject) throws JSONException {
                    TTDownloaderLogger.INSTANCE.innerLogD(CommonDownloadHandler.TAG, "handleDownload", "clickId通过ContentProvider注入失败");
                    ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 5);
                    AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, CommonDownloadHandler.this.mHelper.nativeDownloadModel);
                    CommonDownloadHandler commonDownloadHandler = CommonDownloadHandler.this;
                    commonDownloadHandler.doClearContentProvider(commonDownloadHandler.mHelper.nativeDownloadModel);
                }

                @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback
                public void onSuccess(JSONObject jSONObject) throws JSONException {
                    TTDownloaderLogger.INSTANCE.innerLogD(CommonDownloadHandler.TAG, "handleDownload", "clickId通过ContentProvider注入成功");
                    ((AdDownloadModel) CommonDownloadHandler.this.mCurrentDownloadModel).setHasSendClickIdByContentProvider(true);
                    ToolUtils.safePut(jSONObject, "content_provider_click_id_event_result", 0);
                    AdEventHandler.getInstance().sendContentProviderClickIdEvent(jSONObject, CommonDownloadHandler.this.mHelper.nativeDownloadModel);
                    CommonDownloadHandler commonDownloadHandler = CommonDownloadHandler.this;
                    commonDownloadHandler.doClearContentProvider(commonDownloadHandler.mHelper.nativeDownloadModel);
                }
            }, this.mHelper.nativeDownloadModel);
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleDownload", "尝试发送包含clickId的粘性广播");
            DownloadClickIdManager.getInstance().sendStickyBroadcast((AdDownloadModel) this.mCurrentDownloadModel);
        }
    }

    public boolean needBeginDownload() {
        DownloadInfo downloadInfo = this.mDownloadInfo;
        if (downloadInfo == null) {
            return true;
        }
        if ((downloadInfo.getStatus() == -3 && this.mDownloadInfo.getCurBytes() <= 0) || this.mDownloadInfo.getStatus() == 0 || this.mDownloadInfo.getStatus() == -4) {
            return true;
        }
        try {
            if (DownloadUtils.isDownloadSuccessAndFileNotExist(this.mDownloadInfo.getStatus(), this.mDownloadInfo.getSavePath(), this.mDownloadInfo.getName())) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com108", "neebegdow", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public void onBind() {
        this.mIsBind = true;
        ModelManager.getInstance().addDownloadEventConfig(this.mCurrentId, getDownloadEventConfig());
        ModelManager.getInstance().addDownloadController(this.mCurrentId, getDownloadController());
        this.mHelper.setAdId(this.mCurrentId);
        resumeDownload();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_empty_listener", 1) == 1 && this.mStatusChangeListenerMap.get(Integer.MIN_VALUE) == null) {
            addStatusChangeListener(Integer.MIN_VALUE, (DownloadStatusChangeListener) new AbsDownloadStatusChangeListener());
        }
    }

    public void openLandingPage() {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "openLandingPage", "进入跳转落地页的逻辑");
        SoftReference<OnItemClickListener> softReference = this.mItemClickListener;
        if (softReference != null && softReference.get() != null) {
            this.mItemClickListener.get().onItemClick(this.mCurrentDownloadModel, getDownloadEventConfig(), getDownloadController());
            this.mItemClickListener = null;
        } else {
            IAdDownloadActionProvider iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class);
            if (iAdDownloadActionProvider != null) {
                iAdDownloadActionProvider.onItemClick(getContext(), this.mCurrentDownloadModel, getDownloadController(), getDownloadEventConfig());
            }
        }
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId);
        if (nativeDownloadModel != null && TextUtils.isEmpty(nativeDownloadModel.getWebUrl())) {
            DownloadInsideHelper.processWhenWebUrlNull();
        }
        AdEventHandler.getInstance().sendOpenWebEvent("open_web", this.mCurrentId);
    }

    public void resumeDownload() {
        QueryDownloadInfoTaskWithNewDownloader queryDownloadInfoTaskWithNewDownloader = this.mInfoTaskWithNewDownloader;
        if (queryDownloadInfoTaskWithNewDownloader != null && queryDownloadInfoTaskWithNewDownloader.getStatus() != AsyncTask.Status.FINISHED) {
            this.mInfoTaskWithNewDownloader.cancel(true);
        }
        this.mInfoTaskWithNewDownloader = new QueryDownloadInfoTaskWithNewDownloader();
        if (!TextUtils.isEmpty(this.mHandlerTaskKey)) {
            AsyncTaskUtils.executeAsyncTask(this.mInfoTaskWithNewDownloader, this.mCurrentDownloadModel.getDownloadUrl(), this.mCurrentDownloadModel.getPackageName(), this.mHandlerTaskKey);
        } else {
            AsyncTaskUtils.executeAsyncTask(this.mInfoTaskWithNewDownloader, this.mCurrentDownloadModel.getDownloadUrl(), this.mCurrentDownloadModel.getPackageName());
        }
    }

    public void tryPerformItemClick(boolean z) throws JSONException {
        performItemClickWithNewDownloader(z);
    }

    public class QueryDownloadInfoTaskWithNewDownloader extends PthreadAsyncTask<String, Void, BindDownloadInfo> {
        public QueryDownloadInfoTaskWithNewDownloader() {
        }

        @Override // android.os.AsyncTask
        public BindDownloadInfo doInBackground(String... strArr) {
            String str;
            DownloadInfo appDownloadInfo;
            String filePath = null;
            if (strArr == null || (strArr.length >= 1 && TextUtils.isEmpty(strArr[0]))) {
                return null;
            }
            if (strArr.length >= 3 && !TextUtils.isEmpty(strArr[2])) {
                str = strArr[2];
            } else {
                str = "";
            }
            String str2 = strArr[0];
            if (!TextUtils.isEmpty(CommonDownloadHandler.this.mCurrentDownloadModel.getFilePath())) {
                if (CommonDownloadHandler.this.mCurrentDownloadModel != null && !TextUtils.isEmpty(str)) {
                    appDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(Downloader.getInstance(GlobalInfo.getContext()).getDownloadId(str, CommonDownloadHandler.this.mCurrentDownloadModel.getFilePath()));
                } else {
                    appDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(str2, CommonDownloadHandler.this.mCurrentDownloadModel.getFilePath());
                }
            } else {
                appDownloadInfo = null;
            }
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(CommonDownloadHandler.this.mCurrentDownloadModel.getId());
            if (nativeDownloadModel != null) {
                filePath = nativeDownloadModel.getFilePath();
            }
            if (appDownloadInfo == null) {
                String taskKeyByUrl = DownloadTaskKeyManager.getInstance().getTaskKeyByUrl(str2);
                if (!TextUtils.isEmpty(taskKeyByUrl)) {
                    if (!TextUtils.isEmpty(filePath)) {
                        appDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(str2, filePath);
                    } else {
                        appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(GlobalInfo.getContext(), str2);
                    }
                    if (appDownloadInfo == null) {
                        if (!TextUtils.isEmpty(filePath)) {
                            appDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(taskKeyByUrl, filePath);
                        } else {
                            appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(GlobalInfo.getContext(), taskKeyByUrl);
                        }
                    }
                } else if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(filePath)) {
                        appDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(str, filePath);
                    } else {
                        appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(GlobalInfo.getContext(), str);
                    }
                } else {
                    appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(GlobalInfo.getContext(), str2);
                }
            }
            if (nativeDownloadModel != null && !nativeDownloadModel.isManualPaused() && appDownloadInfo != null && appDownloadInfo.getStatus() == -2) {
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str3 = CommonDownloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("---开始检测非主观暂停行为，包名为：");
                sb.append(CommonDownloadHandler.this.mCurrentDownloadModel.getPackageName());
                sb.append(" ，当前时间为：");
                sb.append(System.currentTimeMillis());
                tTDownloaderLogger.innerLogD(str3, "doInBackground", StringBuilderCache.release(sb));
                DownloadRetainHelper.getInstance().delayNotifyResumeDownload(CommonDownloadHandler.this.mCurrentDownloadModel, appDownloadInfo, false);
            }
            return CommonDownloadHandler.this.new BindDownloadInfo(appDownloadInfo, ToolUtils.getInstalledAppInfo(CommonDownloadHandler.this.mCurrentDownloadModel.getPackageName(), CommonDownloadHandler.this.mCurrentDownloadModel.getVersionCode(), CommonDownloadHandler.this.mCurrentDownloadModel.getVersionName()));
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[Catch: Exception -> 0x0166, TryCatch #0 {Exception -> 0x0166, blocks: (B:8:0x0012, B:10:0x001c, B:14:0x003d, B:20:0x0049, B:37:0x00fa, B:39:0x0108, B:41:0x011d, B:43:0x0124, B:44:0x0128, B:45:0x013f, B:46:0x0149, B:24:0x0053, B:26:0x0061, B:27:0x0070, B:29:0x0076, B:31:0x00a4, B:32:0x00d7, B:33:0x00e5, B:35:0x00eb, B:36:0x00f5), top: B:51:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a4 A[Catch: Exception -> 0x0166, TryCatch #0 {Exception -> 0x0166, blocks: (B:8:0x0012, B:10:0x001c, B:14:0x003d, B:20:0x0049, B:37:0x00fa, B:39:0x0108, B:41:0x011d, B:43:0x0124, B:44:0x0128, B:45:0x013f, B:46:0x0149, B:24:0x0053, B:26:0x0061, B:27:0x0070, B:29:0x0076, B:31:0x00a4, B:32:0x00d7, B:33:0x00e5, B:35:0x00eb, B:36:0x00f5), top: B:51:0x0012 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00d7 A[Catch: Exception -> 0x0166, TryCatch #0 {Exception -> 0x0166, blocks: (B:8:0x0012, B:10:0x001c, B:14:0x003d, B:20:0x0049, B:37:0x00fa, B:39:0x0108, B:41:0x011d, B:43:0x0124, B:44:0x0128, B:45:0x013f, B:46:0x0149, B:24:0x0053, B:26:0x0061, B:27:0x0070, B:29:0x0076, B:31:0x00a4, B:32:0x00d7, B:33:0x00e5, B:35:0x00eb, B:36:0x00f5), top: B:51:0x0012 }] */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onPostExecute(com.ss.android.downloadlib.addownload.CommonDownloadHandler.BindDownloadInfo r8) {
            /*
                Method dump skipped, instructions count: 374
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.CommonDownloadHandler.QueryDownloadInfoTaskWithNewDownloader.onPostExecute(com.ss.android.downloadlib.addownload.CommonDownloadHandler$BindDownloadInfo):void");
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public /* bridge */ /* synthetic */ DownloadHandler setContext(Context context) {
        setContext(context);
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public /* bridge */ /* synthetic */ DownloadHandler setDownloadController(DownloadController downloadController) {
        setDownloadController(downloadController);
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public /* bridge */ /* synthetic */ DownloadHandler setDownloadEventConfig(DownloadEventConfig downloadEventConfig) {
        setDownloadEventConfig(downloadEventConfig);
        return this;
    }

    public void doClearContentProvider(final NativeDownloadModel nativeDownloadModel) {
        DownloadClickIdManager.getInstance().clearExpiredContentProvider(new IDownloadContentProviderCallback() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.1
            @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback
            public void onFail(JSONObject jSONObject) {
                AdEventHandler.getInstance().sendContentProviderClickIdClearEvent(jSONObject, nativeDownloadModel);
            }

            @Override // com.ss.android.downloadlib.addownload.IDownloadContentProviderCallback
            public void onSuccess(JSONObject jSONObject) {
                AdEventHandler.getInstance().sendContentProviderClickIdClearEvent(jSONObject, nativeDownloadModel);
            }
        });
    }

    public void sendUiChangeMessage(DownloadInfo downloadInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = downloadInfo;
        this.mDownloadInfoChangeHandler.sendMessage(messageObtain);
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public CommonDownloadHandler setContext(Context context) {
        if (context != null) {
            this.mContextRef = new WeakReference<>(context);
        }
        GlobalInfo.makeSureContext(context);
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public DownloadHandler setDownloadButtonClickListener(IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (iDownloadButtonClickListener == null) {
            this.mDownloadButtonClickListener = null;
            return this;
        }
        this.mDownloadButtonClickListener = new SoftReference<>(iDownloadButtonClickListener);
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public DownloadHandler setDownloadTaskKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mHandlerTaskKey = str;
        }
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public DownloadHandler setOnItemClickListener(OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            this.mItemClickListener = null;
            return this;
        }
        this.mItemClickListener = new SoftReference<>(onItemClickListener);
        return this;
    }

    public void download(final boolean z) {
        this.mCleanHelper.setDownloadModelInfo(this.mCurrentDownloadModel, getDownloadEventConfig(), getDownloadController());
        this.mCleanHelper.handleSpaceBeforeDownload(0, 0L, 0L, new DownloadInvoker() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.7
            @Override // com.ss.android.downloadlib.addownload.CommonDownloadHandler.DownloadInvoker
            public void invoke() throws JSONException {
                if (CommonDownloadHandler.this.mCleanHelper.isDownloadActionCanceled()) {
                    return;
                }
                if (DownloadSettingUtils.getSetting(CommonDownloadHandler.this.mCurrentDownloadModel).optInt("start_download_to_sub_thread", 1) == 1) {
                    CommonDownloadHandler.this.beginDownloadWithSubThread(z);
                } else {
                    CommonDownloadHandler.this.beginDownloadWithNewDownloader(z);
                }
            }
        });
    }

    @Override // com.ss.android.downloadlib.utils.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null && this.mIsBind && message.what == 3) {
            this.mDownloadInfo = (DownloadInfo) message.obj;
            this.mHelper.handleUiChangeMessage(message, getTempDownloadShortInfo(), this.mStatusChangeListenerMap);
        }
    }

    private void beginExecuteDownload(final int i) {
        AdAppLinkManager.getInstance().handleLink(this.mHelper.nativeDownloadModel, i, 1, this.mIsNormalScene, this, this.mCurrentDownloadModel, this.mDownloadInfo, getContext(), this.mHelper.downloadExtraInfo, new IDownloadClickInterceptor() { // from class: X.11ZB
            @Override // com.ss.android.downloadlib.applink.IDownloadClickInterceptor
            public final void onInterceptClick(boolean z, int i2) throws JSONException {
                this.LIZ.lambda$beginExecuteDownload$0(i, z, i2);
            }
        });
    }

    public void beginDownloadWithSubThread(final boolean z) {
        Iterator it = DownloadHelper.getDownloadListeners(DownloadStatusChangeListener.class, this.mStatusChangeListenerMap).iterator();
        while (it.hasNext()) {
            ((DownloadStatusChangeListener) it.next()).onDownloadStart(this.mCurrentDownloadModel, getDownloadController());
        }
        Chain.createOnIo(new Chain.IRun<Object, Integer>() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ss.android.downloadlib.utils.Chain.IRun
            /* renamed from: run */
            public Integer mo769run(Object obj) {
                return Integer.valueOf(CommonDownloadHandler.this.mHelper.startDownloadWithNewDownloader(GlobalInfo.getContext(), CommonDownloadHandler.this.mDownloadListener));
            }
        }, null).nextOnMain(new Chain.IRun<Integer, Object>() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.8
            @Override // com.ss.android.downloadlib.utils.Chain.IRun
            /* renamed from: run, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Object mo769run(Integer num) throws JSONException {
                NativeDownloadModel nativeModelByUrl;
                int iIntValue = num.intValue();
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str = CommonDownloadHandler.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("beginDownloadWithNewDownloader id:");
                sb.append(iIntValue);
                tTDownloaderLogger.innerLogD(str, "beginDownloadWithSubThread", StringBuilderCache.release(sb));
                if (iIntValue != 0) {
                    if (z) {
                        DownloadModel downloadModel = CommonDownloadHandler.this.mCurrentDownloadModel;
                        if ((downloadModel instanceof AdDownloadModel) && !TextUtils.isEmpty(((AdDownloadModel) downloadModel).getDownloadHandlerTaskKey())) {
                            nativeModelByUrl = ModelManager.getInstance().getNativeModelByTaskKey(((AdDownloadModel) CommonDownloadHandler.this.mCurrentDownloadModel).getDownloadHandlerTaskKey());
                        } else {
                            nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(CommonDownloadHandler.this.mCurrentDownloadModel.getDownloadUrl());
                        }
                        if (nativeModelByUrl != null) {
                            if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByUrl)) {
                                DownloadTaskQueueManagementManager.getInstance().handleDownloadStart(nativeModelByUrl);
                            }
                            if (nativeModelByUrl.getDownloadStartDate() == 0) {
                                nativeModelByUrl.getModel().setDownloadStartDate(System.currentTimeMillis());
                            }
                            if (nativeModelByUrl.getIsOrderDownload() == 1 && DownloadSettingUtils.getSetting(nativeModelByUrl).optInt("order_download_message_retain_opt", 0) == 1 && DownloadSettingUtils.checkPackageNameEnableOrderMessage(nativeModelByUrl)) {
                                OrderDownloaderRetainHelper.getInstance().showOrderDownloadUnInstalledMessage(nativeModelByUrl, iIntValue);
                            }
                        }
                        if (CommonDownloadHandler.this.mDownloadInfo != null) {
                            AdEventHandler.getInstance().sendUserEvent("bdal_click_start_with_download_info", new JSONObject(), nativeModelByUrl);
                        }
                        CommonDownloadHandler.this.mHelper.sendClickStartEventAfterReceivedProgress();
                    }
                } else {
                    DownloadInfo downloadInfoBuild = new DownloadInfo.Builder(CommonDownloadHandler.this.mCurrentDownloadModel.getDownloadUrl()).build();
                    downloadInfoBuild.setStatus(-1);
                    CommonDownloadHandler.this.sendUiChangeMessage(downloadInfoBuild);
                    AdEventHandler.getInstance().sendDownloadFailedEvent(CommonDownloadHandler.this.mCurrentId, new BaseException(2, "start download failed, id=0"));
                    TTDownloaderMonitor.inst().monitorPathError("beginDownloadWithNewDownloader");
                }
                if (DownloadInsideHelper.shouldResponseItemClick(CommonDownloadHandler.this.isDownloadStarted(), CommonDownloadHandler.this.mHelper.nativeDownloadModel)) {
                    tTDownloaderLogger.innerLogD(str, "beginDownloadWithSubThread", "beginDownloadWithNewDownloader onItemClick id:" + iIntValue);
                    CommonDownloadHandler.this.openLandingPage();
                    return null;
                }
                return null;
            }
        }).start();
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public void handleDownload(int i) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "handleDownload", "进入下载SDK的处理逻辑");
        if (i != 1 && i != 2) {
            TTDownloaderMonitor.inst().monitorDataError("error actionType");
        }
        this.mHelper.setAdId(this.mCurrentId);
        handleClickIdService();
        if (DownloadSettingUtils.checkEnableDownloadChainOpt()) {
            tTDownloaderLogger.innerLogD(str, "handleDownload", "命中下载调用流程链式调用优化策略");
            beginExecuteDownloadNew(i);
        } else {
            tTDownloaderLogger.innerLogD(str, "handleDownload", "未开启链式调用开关，走原有逻辑");
            beginExecuteDownload(i);
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public void setDownloadExtra(JSONObject jSONObject) {
        DownloadModel downloadModel;
        if (jSONObject != null && (downloadModel = this.mCurrentDownloadModel) != null && (downloadModel instanceof AdDownloadModel)) {
            ((AdDownloadModel) downloadModel).setExtra(jSONObject);
            ModelManager.getInstance().addDownloadModel(this.mCurrentDownloadModel, 1);
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId);
            if (nativeDownloadModel != null) {
                nativeDownloadModel.getModel().setExtra(jSONObject);
                ModelManager.getInstance().putNativeModel(nativeDownloadModel);
            }
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public DownloadHandler setModelId(long j) {
        if (j != 0) {
            DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
            if (downloadModel != null) {
                this.mCurrentDownloadModel = downloadModel;
                this.mCurrentId = j;
                this.mHelper.setAdId(j);
            }
            return this;
        }
        TTDownloaderMonitor.inst().monitorDataError(false, false, "setModelId");
        return this;
    }

    private void handleDownloadNoIntercept(int i) throws JSONException {
        if (this.mHelper.handleOrderDownload(i, this.mIsNormalScene, this)) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleDownloadNoIntercept", "点击行为来自个性化下载入口的合规弹窗,后续不能再执行是否展示合规弹窗的判断逻辑");
                    tryPerformButtonClick(true, false);
                    return;
                }
                return;
            }
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleDownload id:");
            sb.append(this.mCurrentId);
            sb.append(",tryPerformButtonClick");
            tTDownloaderLogger.innerLogD(str, "handleDownloadNoIntercept", StringBuilderCache.release(sb));
            if (DownloadSettingUtils.getSetting(this.mCurrentDownloadModel).optInt("fix_lp_send_extra_click_event", 0) == 1) {
                tryPerformButtonClick(this.mIsNormalScene, true);
                return;
            } else {
                tryPerformButtonClick(true, true);
                return;
            }
        }
        TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleDownload id:");
        sb2.append(this.mCurrentId);
        sb2.append(",tryPerformItemClick");
        tTDownloaderLogger2.innerLogD(str2, "handleDownloadNoIntercept", StringBuilderCache.release(sb2));
        tryPerformItemClick(true);
    }

    private void performItemClickWithNewDownloader(boolean z) throws JSONException {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "performItemClickWithNewDownloader", "performItemClickWithNewDownloader");
        if (this.mHelper.shouldStartInstallView(this.mDownloadInfo)) {
            if (z && DownloadSettingUtils.getSetting(this.mCurrentDownloadModel).optInt("fix_install_send_extra_click_event", 0) == 0) {
                AdEventHandler.getInstance().sendClickEvent(this.mCurrentId, 1);
            }
            tTDownloaderLogger.innerLogD(str, "performItemClickWithNewDownloader", "performItemClickWithNewDownloader ButtonClick");
            performButtonClickWithNewDownloader(false, true);
            return;
        }
        if (z) {
            AdEventHandler.getInstance().sendClickEvent(this.mCurrentId, 1);
        }
        tTDownloaderLogger.innerLogD(str, "performItemClickWithNewDownloader", "performItemClickWithNewDownloader onItemClick");
        openLandingPage();
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public boolean deleteModel(String str) throws JSONException {
        NativeDownloadModel nativeModelByUrl;
        try {
            if (this.mDownloadInfo != null) {
                nativeModelByUrl = ModelManager.getInstance().getNativeModelByInfo(this.mDownloadInfo);
            } else {
                nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(str);
            }
            if (nativeModelByUrl != null) {
                ModelManager.getInstance().removeNativeModel(nativeModelByUrl);
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("执行删除model方法成功，cid = ");
                sb.append(nativeModelByUrl.getId());
                tTDownloaderLogger.innerLogD(str2, "deleteModel", StringBuilderCache.release(sb));
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com108", "deleteModel", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
            String str3 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("执行删除model方法出现crash，msg=");
            sb2.append(e.getMessage());
            tTDownloaderLogger2.innerLogD(str3, "deleteModel", StringBuilderCache.release(sb2));
            TTDownloaderMonitor.inst().monitorException(false, true, e, "删除下载数据model错误");
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "deleteModel", "执行删除model方法失败");
        return false;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public boolean onUnbind(int i) {
        if (i == 0) {
            this.mStatusChangeListenerMap.clear();
        } else {
            this.mStatusChangeListenerMap.remove(Integer.valueOf(i));
        }
        if (this.mStatusChangeListenerMap.isEmpty()) {
            this.mIsBind = false;
            this.mLastWorkTime = System.currentTimeMillis();
            if (this.mDownloadInfo != null) {
                Downloader.getInstance(GlobalInfo.getContext()).removeTaskMainListener(this.mDownloadInfo.getId());
            }
            QueryDownloadInfoTaskWithNewDownloader queryDownloadInfoTaskWithNewDownloader = this.mInfoTaskWithNewDownloader;
            if (queryDownloadInfoTaskWithNewDownloader != null && queryDownloadInfoTaskWithNewDownloader.getStatus() != AsyncTask.Status.FINISHED) {
                this.mInfoTaskWithNewDownloader.cancel(true);
            }
            this.mHelper.resetData(this.mDownloadInfo);
            QmiHandler.removeCallbacksAndMessages2(this.mDownloadInfoChangeHandler, null);
            this.mTempDownloadShortInfo = null;
            this.mDownloadInfo = null;
            return true;
        }
        if (this.mStatusChangeListenerMap.size() == 1 && this.mStatusChangeListenerMap.containsKey(Integer.MIN_VALUE)) {
            this.mHelper.sendClickStartWhenUnbind(this.mDownloadInfo);
        }
        return false;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public CommonDownloadHandler setDownloadController(DownloadController downloadController) {
        if (downloadController instanceof AdDownloadController) {
            ((AdDownloadController) downloadController).setDefaultControllerSign(false);
        }
        this.mDownloadController = downloadController;
        if (DownloadSettingUtils.getSetting(this.mCurrentDownloadModel).optInt("force_auto_open") == 1) {
            getDownloadController().setLinkMode(1);
        }
        JSONObject extra = this.mCurrentDownloadModel.getExtra();
        if (extra != null && extra.optInt("subprocess") > 0) {
            getDownloadController().setEnableNewActivity(false);
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前的mDownloadController为:");
        sb.append(ToolUtils.generateTLoggerReport(null, this.mDownloadController, null));
        tTDownloaderLogger.innerLogD(str, "setDownloadController", StringBuilderCache.release(sb));
        ModelManager.getInstance().addDownloadController(this.mCurrentId, getDownloadController());
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public CommonDownloadHandler setDownloadEventConfig(DownloadEventConfig downloadEventConfig) {
        boolean z = false;
        if (downloadEventConfig instanceof AdDownloadEventConfig) {
            ((AdDownloadEventConfig) downloadEventConfig).setDefaultEventConfigSign(false);
        }
        this.mDownloadEventConfig = downloadEventConfig;
        if (getDownloadEventConfig().getDownloadScene() == 0) {
            z = true;
        }
        this.mIsNormalScene = z;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mDownloadEventConfig为:");
        sb.append(ToolUtils.generateTLoggerReport(null, null, this.mDownloadEventConfig));
        tTDownloaderLogger.innerLogD(str, "setDownloadEventConfig", StringBuilderCache.release(sb));
        ModelManager.getInstance().addDownloadEventConfig(this.mCurrentId, getDownloadEventConfig());
        return this;
    }

    private void beginExecuteDownloadNew(int i) {
        boolean z;
        NativeDownloadModel nativeDownloadModel = this.mHelper.nativeDownloadModel;
        nativeDownloadModel.setEnableDownloadProcessChainOpt(true);
        Context context = getContext();
        DownloadInfo downloadInfo = this.mDownloadInfo;
        boolean z2 = this.mIsNormalScene;
        SoftReference<OnItemClickListener> softReference = this.mItemClickListener;
        SoftReference<IDownloadButtonClickListener> softReference2 = this.mDownloadButtonClickListener;
        IDownloadListener iDownloadListener = this.mDownloadListener;
        Map<Integer, Object> map = this.mStatusChangeListenerMap;
        JSONObject jSONObject = new JSONObject();
        DownloadHelper downloadHelper = this.mHelper;
        WeakHandler weakHandler = this.mDownloadInfoChangeHandler;
        if (i != 3) {
            z = true;
        } else {
            z = false;
        }
        TTDownloadChain tTDownloadChain = new TTDownloadChain(new RealChainInfo(context, nativeDownloadModel, downloadInfo, i, z2, 1, softReference, softReference2, iDownloadListener, map, jSONObject, downloadHelper, weakHandler, false, null, z), getContext());
        tTDownloadChain.addIntercept(new AdInstalledAppIntercept());
        tTDownloadChain.addIntercept(new AdOpenMarketIntercept()).addIntercept(new AdQuickAppIntercept()).addIntercept(new AdOrderDownloadIntercept()).addIntercept(new AdComplianceIntercept()).addIntercept(new AdBeginDownloadIntercept()).addIntercept(new AdResumeDownloadIntercept()).addIntercept(new AdPauseDownloadIntercept()).addIntercept(new AdOtherDownloadIntercept()).addIntercept(new AdLandingPageIntercept()).proceed(0);
    }

    public void beginDownloadWithNewDownloader(boolean z) throws JSONException {
        Iterator it = DownloadHelper.getDownloadListeners(DownloadStatusChangeListener.class, this.mStatusChangeListenerMap).iterator();
        while (it.hasNext()) {
            ((DownloadStatusChangeListener) it.next()).onDownloadStart(this.mCurrentDownloadModel, getDownloadController());
        }
        int iStartDownloadWithNewDownloader = this.mHelper.startDownloadWithNewDownloader(GlobalInfo.getContext(), this.mDownloadListener);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beginDownloadWithNewDownloader id:");
        sb.append(iStartDownloadWithNewDownloader);
        tTDownloaderLogger.innerLogD(str, "beginDownloadWithNewDownloader", StringBuilderCache.release(sb));
        if (iStartDownloadWithNewDownloader != 0) {
            NativeDownloadModel nativeModelByInfoId = ModelManager.getInstance().getNativeModelByInfoId(iStartDownloadWithNewDownloader);
            if (nativeModelByInfoId != null && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfoId)) {
                DownloadTaskQueueManagementManager.getInstance().handleDownloadStart(nativeModelByInfoId);
            }
            if (z) {
                if (nativeModelByInfoId != null) {
                    if (nativeModelByInfoId.getDownloadStartDate() == 0) {
                        nativeModelByInfoId.getModel().setDownloadStartDate(System.currentTimeMillis());
                    }
                    if (nativeModelByInfoId.getIsOrderDownload() == 1 && DownloadSettingUtils.getSetting(nativeModelByInfoId).optInt("order_download_message_retain_opt", 0) == 1 && DownloadSettingUtils.checkPackageNameEnableOrderMessage(nativeModelByInfoId)) {
                        OrderDownloaderRetainHelper.getInstance().showOrderDownloadUnInstalledMessage(nativeModelByInfoId, iStartDownloadWithNewDownloader);
                    }
                }
                if (this.mDownloadInfo != null) {
                    AdEventHandler.getInstance().sendUserEvent("bdal_click_start_with_download_info", new JSONObject(), nativeModelByInfoId);
                }
                this.mHelper.sendClickStartEventAfterReceivedProgress();
            }
        } else {
            DownloadInfo downloadInfoBuild = new DownloadInfo.Builder(this.mCurrentDownloadModel.getDownloadUrl()).build();
            downloadInfoBuild.setStatus(-1);
            sendUiChangeMessage(downloadInfoBuild);
            AdEventHandler.getInstance().sendDownloadFailedEvent(this.mCurrentId, new BaseException(2, "start download failed, id=0"));
            TTDownloaderMonitor.inst().monitorPathError("beginDownloadWithNewDownloader");
        }
        if (DownloadInsideHelper.shouldResponseItemClick(isDownloadStarted(), this.mHelper.nativeDownloadModel)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("beginDownloadWithNewDownloader onItemClick id:");
            sb2.append(iStartDownloadWithNewDownloader);
            tTDownloaderLogger.innerLogD(str, "beginDownloadWithNewDownloader", StringBuilderCache.release(sb2));
            openLandingPage();
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public /* bridge */ /* synthetic */ DownloadHandler addStatusChangeListener(int i, DownloadStatusChangeListener downloadStatusChangeListener) {
        addStatusChangeListener(i, downloadStatusChangeListener);
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public /* bridge */ /* synthetic */ DownloadHandler setDownloadModel(DownloadModel downloadModel, int i) {
        setDownloadModel(downloadModel, i);
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public CommonDownloadHandler addStatusChangeListener(int i, DownloadStatusChangeListener downloadStatusChangeListener) {
        if (downloadStatusChangeListener != null) {
            this.mStatusChangeListenerMap.put(Integer.valueOf(i), new SoftReference(downloadStatusChangeListener));
        }
        return this;
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public void cancelDownload(boolean z, JSONObject jSONObject) {
        if (this.mDownloadInfo != null) {
            DownloadInsideHelper.handleCancelDownload(ModelManager.getInstance().getNativeModelByInfo(this.mDownloadInfo), this.mDownloadInfo, z, jSONObject, this.mCurrentDownloadModel);
        }
    }

    public void handleStatusClick(int i, int i2) {
        if (i2 != -3 && !DownloadProcessDispatcher.getInstance().canResume(i)) {
            innerStartDownload(false, false);
            return;
        }
        DownloadInfo downloadInfo = this.mDownloadInfo;
        if (downloadInfo != null && DownloadFileUtils.isMediaUri(downloadInfo.getSavePath()) && !DownloadFileUtils.checkUriInsert(this.mDownloadInfo.getSavePath())) {
            innerStartDownload(false, false);
        } else {
            AppDownloader.getInstance().handleStatusClick(GlobalInfo.getContext(), i, i2);
        }
    }

    public void tryPerformButtonClick(boolean z, boolean z2) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryPerformButtonClick", "处理按钮区域点击事件");
        if (DownloadSettingUtils.getSetting(this.mCurrentDownloadModel).optInt("notification_opt_2") == 1 && this.mDownloadInfo != null) {
            DownloadNotificationManager.getInstance().cancelNotification(this.mDownloadInfo.getId());
        }
        performButtonClickWithNewDownloader(z, z2);
    }

    private void showComplianceDialogInFeed(boolean z, int i) {
        JSONObject appPkgInfo = this.mDownloadEventConfig.getAppPkgInfo();
        if (appPkgInfo != null) {
            AppPkgInfo appPkgInfoObject = AppPkgInfo.getAppPkgInfoObject(appPkgInfo);
            if (!AppPkgInfo.checkAppPkgInfoComplete(appPkgInfoObject)) {
                if (z) {
                    AdEventHandler.getInstance().sendClickEvent(this.mCurrentId, 2);
                }
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "performButtonClickWithNewDownloader", "六要素展示不全，走兜底落地页逻辑");
                openLandingPage();
                return;
            }
            appPkgInfoObject.setIconUrl(this.mCurrentDownloadModel.getAppIcon());
            AdLpComplianceManager.getInstance().showAppInfoDialogInFeed(AppPkgInfo.generateAppPkgInfoJson(appPkgInfoObject), this.mCurrentDownloadModel, this.mDownloadInfo, i);
        }
    }

    public void innerStartDownload(boolean z, final boolean z2) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "innerStartDownload", "处理开始下载的逻辑");
        if (z) {
            AdEventHandler.getInstance().sendClickEvent(this.mCurrentId, 2);
        }
        if (!ToolUtils.checkWritePermission() && !getDownloadController().enableNewActivity()) {
            String defaultExtPrivatePath = DownloadDirUtils.getDefaultExtPrivatePath();
            DownloadSettingUtils.getAdSettingJson();
            TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
            if (this.mCurrentDownloadModel.isAd() && tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableBusinessDownloadFile() == 1) {
                String businessPrivatePath = DirUtils.getBusinessPrivatePath();
                if (!TextUtils.isEmpty(businessPrivatePath)) {
                    defaultExtPrivatePath = businessPrivatePath;
                }
            }
            this.mCurrentDownloadModel.setFilePath(defaultExtPrivatePath);
        }
        if (DownloadSettingUtils.getSavePathType(this.mCurrentDownloadModel) == 0) {
            tTDownloaderLogger.innerLogD(str, "innerStartDownload", "performButtonClickWithNewDownloader not start");
            this.mHelper.checkConditionBeforeDownload(new IPermissionCallback() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.6
                @Override // com.ss.android.download.api.config.IPermissionCallback
                public void onGranted() {
                    TTDownloaderLogger.INSTANCE.innerLogD(CommonDownloadHandler.TAG, "innerStartDownload", "performButtonClickWithNewDownloader start download");
                    CommonDownloadHandler.this.download(z2);
                }

                @Override // com.ss.android.download.api.config.IPermissionCallback
                public void onDenied(String str2) {
                    TTDownloaderLogger.INSTANCE.innerLogD(CommonDownloadHandler.TAG, "innerStartDownload", "performButtonClickWithNewDownloader onDenied");
                }
            });
        } else {
            download(z2);
        }
    }

    @Override // com.ss.android.downloadlib.addownload.DownloadHandler
    public CommonDownloadHandler setDownloadModel(DownloadModel downloadModel, int i) {
        NativeDownloadModel nativeDownloadModel;
        NativeDownloadModel nativeDownloadModel2;
        if (downloadModel != null) {
            if (downloadModel.isAd() && (downloadModel.getId() <= 0 || TextUtils.isEmpty(downloadModel.getLogExtra()))) {
                TTDownloaderMonitor.inst().monitorDataError("setDownloadModel ad error");
            }
            if (downloadModel.getId() == 0 && (downloadModel instanceof AdDownloadModel)) {
                TTDownloaderMonitor.inst().monitorDataError(false, false, "setDownloadModel id=0");
                if (downloadModel.getDownloadUrl() != null) {
                    ((AdDownloadModel) downloadModel).setId(downloadModel.getDownloadUrl().hashCode());
                } else {
                    ((AdDownloadModel) downloadModel).setId(0L);
                }
            }
            if ((downloadModel instanceof AdDownloadModel) && TextUtils.isEmpty(downloadModel.getPackageName())) {
                String packageNameFromComplianceData = DownloadInsideHelper.getPackageNameFromComplianceData(downloadModel);
                if (!TextUtils.isEmpty(packageNameFromComplianceData)) {
                    ((AdDownloadModel) downloadModel).setPackageName(packageNameFromComplianceData);
                }
            }
            ModelManager.getInstance().addDownloadModel(downloadModel, i);
            this.mCurrentId = downloadModel.getId();
            this.mCurrentDownloadModel = downloadModel;
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前的mCurrentDownloadModel为:");
            sb.append(ToolUtils.generateTLoggerReport(this.mCurrentDownloadModel, null, null));
            tTDownloaderLogger.innerLogD(str, "setDownloadModel", StringBuilderCache.release(sb));
            if (downloadModel.getCallScene() != 9 && downloadModel.getCallScene() != 10) {
                ((AdDownloadModel) downloadModel).setIsDownloadManagement(false);
                NativeDownloadModel nativeDownloadModel3 = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId);
                if (nativeDownloadModel3 != null) {
                    nativeDownloadModel3.getModel().setIsDownloadManagement(false);
                }
            } else {
                ((AdDownloadModel) downloadModel).setIsDownloadManagement(true);
                NativeDownloadModel nativeDownloadModel4 = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId);
                if (nativeDownloadModel4 != null) {
                    nativeDownloadModel4.getModel().setIsDownloadManagement(true);
                }
            }
            AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
            if (adDownloadModel.getTaskKeyObject() != null && (nativeDownloadModel2 = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId)) != null) {
                nativeDownloadModel2.getModel().setTaskKeyObject(adDownloadModel.getTaskKeyObject());
            }
            if (DownloadInsideHelper.isRecommendAd(downloadModel)) {
                adDownloadModel.setExtraValue(3L);
                NativeDownloadModel nativeDownloadModel5 = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId);
                if (nativeDownloadModel5 != null && nativeDownloadModel5.getExtValue() != 3) {
                    nativeDownloadModel5.getModel().setExtraValue(3L);
                    SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel5);
                }
            }
            if (DownloadInsideHelper.isGame(downloadModel) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId)) != null && downloadModel.getExtra() != null) {
                nativeDownloadModel.getModel().setExtra(downloadModel.getExtra());
                SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
            }
        }
        return this;
    }

    public void performButtonClickWithNewDownloader(final boolean z, boolean z2) throws JSONException {
        boolean zWhetherTopActivitySingleTask;
        IDeleteBtnListener iDeleteBtnListener;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "开始处理点击按钮的操作");
        boolean zNeedBeginDownload = needBeginDownload();
        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "判断是否需要在特殊场景展示合规弹窗");
        int iNeedShowComplianceDialogInFeed = AdComplianceChecker.INSTANCE.needShowComplianceDialogInFeed(zNeedBeginDownload, this.mIsNormalScene, this.mCurrentDownloadModel, this.mDownloadController, this.mDownloadEventConfig, this.mDownloadInfo, z2);
        if (iNeedShowComplianceDialogInFeed > 0) {
            tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "需要展示合规弹窗,拦截原有的点击操作");
            showComplianceDialogInFeed(z, iNeedShowComplianceDialogInFeed);
            return;
        }
        if (needBeginDownload()) {
            tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "需要执行开始下载的操作");
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId);
            if (this.mHelper.shouldOpenWeb(this.mIsNormalScene)) {
                if (z) {
                    AdEventHandler.getInstance().sendClickEvent(this.mCurrentId, 2);
                }
                tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "需要跳转兜底落地页");
                openLandingPage();
                return;
            }
            if (this.mIsNormalScene) {
                tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "外卡场景，第一次下载");
                if (this.mCurrentDownloadModel.isAd() && this.mDownloadButtonClickListener != null) {
                    if (downloadButtonClickCallback() && nativeDownloadModel.getController() != null && nativeDownloadModel.getController().isAutoDownloadOnCardShow()) {
                        innerStartDownload(z, true);
                        return;
                    }
                    return;
                }
                innerStartDownload(z, true);
                return;
            }
            tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "落地页场景，第一次下载");
            if (AdLpComplianceManager.getInstance().shouldRequestComplianceInfo(getContext(), nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getComplianceItem())) {
                AdLpComplianceManager.getInstance().requestComplianceData(nativeDownloadModel, getContext());
                return;
            } else {
                innerStartDownload(z, true);
                return;
            }
        }
        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "非第一次开始下载");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performButtonClickWithNewDownloader continue download, status:");
        sb.append(this.mDownloadInfo.getStatus());
        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", StringBuilderCache.release(sb));
        DownloadInfo downloadInfo = this.mDownloadInfo;
        if (downloadInfo != null) {
            DownloadModel downloadModel = this.mCurrentDownloadModel;
            if (downloadModel != null) {
                downloadInfo.setOnlyWifi(downloadModel.isNeedWifi());
                BizLineType bizLineType = this.mCurrentDownloadModel.getBizLineType();
                if (bizLineType != null) {
                    this.mDownloadInfo.setInstallBizType(bizLineType.toString());
                }
            }
            DownloadController downloadController = this.mDownloadController;
            if (downloadController != null) {
                String bizParamsJson = downloadController.getBizParamsJson();
                if (!TextUtils.isEmpty(bizParamsJson)) {
                    this.mDownloadInfo.setInstallBizParamsJson(bizParamsJson);
                }
                String certId = this.mDownloadController.getCertId();
                if (!TextUtils.isEmpty(certId)) {
                    this.mDownloadInfo.setInstallCertId(certId);
                }
            }
        }
        final int status = this.mDownloadInfo.getStatus();
        final int id = this.mDownloadInfo.getId();
        final NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(this.mDownloadInfo);
        if (status != -2 && status != -1) {
            if (ReverseWifiHelper.willPause(status)) {
                tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "当前状态为下载暂停");
                if (!this.mCurrentDownloadModel.enablePause()) {
                    AdEventHandler.getInstance().sendUserEvent("bdal_download_not_enable_pause", new JSONObject(), nativeModelByInfo);
                    return;
                }
                this.mCleanHelper.setDownloadActionCanceled(true);
                if (nativeModelByInfo != null) {
                    NotificationPusher.getInstance().delayNotifyContinueDownload(ModelManager.getInstance().getNativeDownloadModel(this.mCurrentId));
                    if (this.mCurrentDownloadModel instanceof AdDownloadModel) {
                        nativeModelByInfo.getModel().setIsDownloadManagement(((AdDownloadModel) this.mCurrentDownloadModel).isFromDownloadManagement());
                    }
                    if (DownloadSetting.obtain(nativeModelByInfo.getDownloadId()).optInt("fix_task_affinity_change_error", 0) == 1) {
                        zWhetherTopActivitySingleTask = ToolUtils.whetherTopActivitySingleTask();
                    } else {
                        zWhetherTopActivitySingleTask = false;
                    }
                    if (DownloadSettingUtils.checkJumpManagementOpen(nativeModelByInfo)) {
                        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "命中了新的下载暂停挽留弹窗逻辑");
                        CancelPauseInterceptorManager.getInstance().setPauseOptimiseCount(DownloadSettingUtils.getPauseOptimiseCount(nativeModelByInfo));
                        DownloadEventConfig downloadEventConfig = this.mDownloadEventConfig;
                        if ((downloadEventConfig != null && !TextUtils.isEmpty(downloadEventConfig.getRefer()) && TextUtils.equals(this.mDownloadEventConfig.getRefer(), "download_center")) || !z2) {
                            nativeModelByInfo.setIsDisableShowDialog(true);
                        }
                        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
                        if (DownloadSettingUtils.getSetting(nativeModelByInfo).optInt("cancel_pause_optimise_button_do_delete", 0) == 1 || (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_button_do_delete", 0) == 1)) {
                            tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "点击取消按钮直接删除下载任务,不需要跳转应用管理中心页面");
                            iDeleteBtnListener = new IDeleteBtnListener() { // from class: X.11ZC
                                @Override // com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener
                                public final void delete() throws JSONException {
                                    this.LIZ.lambda$performButtonClickWithNewDownloader$1();
                                }
                            };
                        } else {
                            iDeleteBtnListener = null;
                        }
                        CancelPauseInterceptorManager.getInstance().handlePauseWithCancel(nativeModelByInfo, status, new IPauseCallback() { // from class: X.11Z7
                            @Override // com.ss.android.downloadlib.addownload.pause.IPauseCallback
                            public final void pause(NativeDownloadModel nativeDownloadModel2) throws JSONException {
                                this.LIZ.lambda$performButtonClickWithNewDownloader$2(id, z, nativeModelByInfo, status, nativeDownloadModel2);
                            }
                        }, iDeleteBtnListener, zWhetherTopActivitySingleTask, getContext());
                        return;
                    }
                    tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "命中了旧的下载暂停挽留弹窗逻辑");
                    PauseInterceptorManager.getInstance().handlePause(nativeModelByInfo, status, new IPauseCallback() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.5
                        @Override // com.ss.android.downloadlib.addownload.pause.IPauseCallback
                        public void pause(NativeDownloadModel nativeDownloadModel2) throws JSONException {
                            nativeDownloadModel2.setIsManualPaused(true);
                            CommonDownloadHandler commonDownloadHandler = CommonDownloadHandler.this;
                            if (commonDownloadHandler.mDownloadInfo == null) {
                                commonDownloadHandler.mDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(id);
                            }
                            CommonDownloadHandler commonDownloadHandler2 = CommonDownloadHandler.this;
                            commonDownloadHandler2.mHelper.sendEventWithNewDownloader(commonDownloadHandler2.mDownloadInfo, z);
                            if (CommonDownloadHandler.this.mDownloadInfo != null && DownloadUtils.isWifi(GlobalInfo.getContext()) && CommonDownloadHandler.this.mDownloadInfo.isPauseReserveOnWifi()) {
                                CommonDownloadHandler.this.mDownloadInfo.stopPauseReserveOnWifi();
                                AdEventHandler.getInstance().sendEvent("pause_reserve_wifi_cancel_on_wifi", nativeModelByInfo);
                                return;
                            }
                            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                            String str2 = CommonDownloadHandler.TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("---开始检测主观暂停行为, 包名为： ");
                            sb2.append(CommonDownloadHandler.this.mCurrentDownloadModel.getPackageName());
                            sb2.append(" ，当前时间为：");
                            sb2.append(System.currentTimeMillis());
                            tTDownloaderLogger2.innerLogD(str2, "performButtonClickWithNewDownloader", StringBuilderCache.release(sb2));
                            DownloadRetainHelper downloadRetainHelper = DownloadRetainHelper.getInstance();
                            CommonDownloadHandler commonDownloadHandler3 = CommonDownloadHandler.this;
                            downloadRetainHelper.delayNotifyResumeDownload(commonDownloadHandler3.mCurrentDownloadModel, commonDownloadHandler3.mDownloadInfo, true);
                            nativeDownloadModel2.setDownloadPauseTimeStamp(System.currentTimeMillis());
                            if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo) && nativeModelByInfo.isFromGameUnionLive() && nativeModelByInfo.getActionManually() != 1) {
                                nativeModelByInfo.setIsActionManually(DownloadInsideHelper.isActionManuallyInGameUnion(CommonDownloadHandler.this.mCurrentDownloadModel.getExtra()));
                                if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo) && nativeModelByInfo.getActionManually() != 0) {
                                    DownloadTaskQueueManagementManager.getInstance().handleDownloadPause(nativeModelByInfo);
                                }
                            }
                            CommonDownloadHandler.this.handleStatusClick(id, status);
                        }
                    }, zWhetherTopActivitySingleTask, getContext());
                    return;
                }
                return;
            }
            tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "当前为其他的下载状态");
            this.mHelper.sendEventWithNewDownloader(this.mDownloadInfo, z);
            handleStatusClick(id, status);
            return;
        }
        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", "当前状态为下载暂停/失败");
        this.mHelper.sendEventWithNewDownloader(this.mDownloadInfo, z);
        if (nativeModelByInfo != null) {
            nativeModelByInfo.setClickDownloadTime(System.currentTimeMillis());
            nativeModelByInfo.setClickDownloadSize(this.mDownloadInfo.getCurBytes());
        }
        this.mDownloadInfo.setDownloadFromReserveWifi(false);
        this.mCleanHelper.setDownloadModelInfo(this.mCurrentDownloadModel, getDownloadEventConfig(), getDownloadController());
        this.mCleanHelper.handleSpaceBeforeDownload(id, this.mDownloadInfo.getCurBytes(), this.mDownloadInfo.getTotalBytes(), new DownloadInvoker() { // from class: com.ss.android.downloadlib.addownload.CommonDownloadHandler.4
            @Override // com.ss.android.downloadlib.addownload.CommonDownloadHandler.DownloadInvoker
            public void invoke() {
                if (CommonDownloadHandler.this.mCleanHelper.isDownloadActionCanceled()) {
                    return;
                }
                CommonDownloadHandler.this.handleStatusClick(id, status);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$beginExecuteDownload$0(int i, boolean z, int i2) throws JSONException {
        ToolUtils.safePut(this.mHelper.downloadExtraInfo, "applink_intercept_result_code", Integer.valueOf(i2));
        if (z) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleDownload", "下载请求已成功处理, 对该点击事件进行拦截");
            return;
        }
        if (i2 == 4) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleDownload", "调起失败, 但是该场景不继续执行点击逻辑");
            try {
                AdEventHandler.getInstance().sendUserEvent("bdal_applink_final_failed", new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.mHelper.downloadExtraInfo)), this.mHelper.nativeDownloadModel);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com108", "lam110exedow14", "org/json/JSONException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "发送调起失败用户侧埋点时json解析失败");
                AdEventHandler.getInstance().sendUserEvent("bdal_applink_final_failed", new JSONObject(), this.mHelper.nativeDownloadModel);
                return;
            }
        }
        handleDownloadNoIntercept(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performButtonClickWithNewDownloader$2(int i, boolean z, NativeDownloadModel nativeDownloadModel, int i2, NativeDownloadModel nativeDownloadModel2) throws JSONException {
        nativeDownloadModel2.setIsManualPaused(true);
        if (this.mDownloadInfo == null) {
            this.mDownloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
        }
        this.mHelper.sendEventWithNewDownloader(this.mDownloadInfo, z);
        if (this.mDownloadInfo != null && DownloadUtils.isWifi(GlobalInfo.getContext()) && this.mDownloadInfo.isPauseReserveOnWifi()) {
            this.mDownloadInfo.stopPauseReserveOnWifi();
            AdEventHandler.getInstance().sendUnityEvent("cancel_pause_reserve_wifi_cancel_on_wifi", nativeDownloadModel);
            return;
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---开始检测主观暂停行为，包名为: ");
        sb.append(this.mCurrentDownloadModel.getPackageName());
        sb.append(" ，当前时间为：");
        sb.append(System.currentTimeMillis());
        tTDownloaderLogger.innerLogD(str, "performButtonClickWithNewDownloader", StringBuilderCache.release(sb));
        DownloadRetainHelper.getInstance().delayNotifyResumeDownload(this.mCurrentDownloadModel, this.mDownloadInfo, true);
        nativeDownloadModel2.setDownloadPauseTimeStamp(System.currentTimeMillis());
        if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeDownloadModel) && nativeDownloadModel.isFromGameUnionLive() && nativeDownloadModel.getActionManually() != 1) {
            nativeDownloadModel.setIsActionManually(DownloadInsideHelper.isActionManuallyInGameUnion(this.mCurrentDownloadModel.getExtra()));
            if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeDownloadModel) && nativeDownloadModel.getActionManually() != 0) {
                DownloadTaskQueueManagementManager.getInstance().handleDownloadPause(nativeDownloadModel);
            }
        }
        handleStatusClick(i, i2);
    }
}
