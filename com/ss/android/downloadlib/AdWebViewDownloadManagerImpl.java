package com.ss.android.downloadlib;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.config.IDownloadButtonClickListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.ComplianceDataItem;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.compliance.AppStoreComplianceManager;
import com.ss.android.downloadlib.addownload.compliance.EventSender;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AdAppLinkManager;
import com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.Safe;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdWebViewDownloadManagerImpl implements AdWebViewDownloadManager {
    public static String TAG = "AdWebViewDownloadManagerImpl";
    public static volatile AdWebViewDownloadManagerImpl sInstance;
    public DownloadModel mExistedDownloadModel;
    public TTDownloader mTTDownloader = TTDownloader.inst(GlobalInfo.getContext());
    public long startAppStorePermitRequestTimestamp;

    public static DownloadController createDownloadController() {
        return createDownloadController(false);
    }

    public Context getContext() {
        return GlobalInfo.getContext();
    }

    public static AdWebViewDownloadManagerImpl inst() {
        if (sInstance == null) {
            synchronized (AdWebViewDownloadManagerImpl.class) {
                if (sInstance == null) {
                    sInstance = new AdWebViewDownloadManagerImpl();
                }
            }
        }
        return sInstance;
    }

    private boolean shouldInterceptStartDownload() {
        if (System.currentTimeMillis() - this.startAppStorePermitRequestTimestamp <= DownloadSettingUtils.interceptInnerTryStartDownloadTimeMs()) {
            return true;
        }
        return false;
    }

    public static DownloadEventConfig createDefaultDownloadEventConfig() {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setIsEnableClickEvent(false);
        builder.setClickStartLabel("click_start_detail");
        builder.setClickPauseLabel("click_pause_detail");
        builder.setClickContinueLabel("click_continue_detail");
        builder.setClickInstallLabel("click_install_detail");
        builder.setStorageDenyLabel("storage_deny_detail");
        return builder.build();
    }

    public static DownloadEventConfig createDownloadEventConfigure() {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag("landing_h5_download_ad_button");
        builder.setClickItemTag("landing_h5_download_ad_button");
        builder.setClickStartLabel("click_start_detail");
        builder.setClickPauseLabel("click_pause_detail");
        builder.setClickContinueLabel("click_continue_detail");
        builder.setClickInstallLabel("click_install_detail");
        builder.setClickOpenLabel("click_open_detail");
        builder.setStorageDenyLabel("storage_deny_detail");
        builder.setDownloadScene(1);
        builder.setIsEnableClickEvent(false);
        builder.setIsEnableNoChargeClickEvent(true);
        builder.setIsEnableV3Event(false);
        return builder.build();
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public void action(long j) {
        action(j, true);
    }

    public static DownloadController createDownloadController(boolean z) {
        AdDownloadController.Builder builder = new AdDownloadController.Builder();
        builder.setLinkMode(0);
        builder.setIsEnableBackDialog(true);
        builder.setIsEnableMultipleDownload(false);
        builder.setShouldUseNewWebView(false);
        if (z) {
            builder.setDownloadMode(2);
        } else {
            builder.setDownloadMode(0);
        }
        return builder.build();
    }

    public static DownloadEventConfig createDefaultDownloadEventConfig(NativeDownloadModel nativeDownloadModel) {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(nativeDownloadModel.getEventTag());
        builder.setRefer(nativeDownloadModel.getEventRefer());
        builder.setIsEnableV3Event(nativeDownloadModel.isV3Event());
        builder.setIsEnableClickEvent(false);
        builder.setClickStartLabel("click_start_detail");
        builder.setClickPauseLabel("click_pause_detail");
        builder.setClickContinueLabel("click_continue_detail");
        builder.setClickInstallLabel("click_install_detail");
        builder.setStorageDenyLabel("storage_deny_detail");
        return builder.build();
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean isDownloadInfoExisted(long j) {
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        if (downloadModel != null) {
            this.mExistedDownloadModel = downloadModel;
            if (DownloadDispatcher.getInstance().getCommonDownloadHandler(downloadModel.getDownloadUrl()) == null) {
                TTDownloaderMonitor.inst().monitorDataError(false, "该下载链接对应的处理器不存在");
            }
            return true;
        }
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel == null) {
            return false;
        }
        this.mExistedDownloadModel = nativeDownloadModel.getModel();
        if (DownloadDispatcher.getInstance().getCommonDownloadHandler(nativeDownloadModel.getDownloadUrl()) == null) {
            TTDownloaderMonitor.inst().monitorDataError(false, "该下载链接对应的处理器不存在");
        }
        return true;
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean unbind(long j, int i) {
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        if (downloadModel != null) {
            this.mTTDownloader.unbind(downloadModel.getDownloadUrl(), i);
            return true;
        }
        return false;
    }

    private void updateDownloadModelFromDownloadManagement(DownloadModel downloadModel, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optInt("landing_page_use_existed_model", 0) == 1 && (downloadModel instanceof AdDownloadModel) && !downloadModel.isAd()) {
            if (downloadModel.getCallScene() == 9 || downloadModel.getCallScene() == 10) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "bind", "当前场景为下载管理页面回到落地页场景,手动改正DownloadModel的重要属性");
                AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
                adDownloadModel.setIsAd(true);
                adDownloadModel.setCallScene(100);
            }
        }
    }

    private void updateLogExtra(long j, String str) {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && nativeDownloadModel.getLogExtra() != null) {
            nativeDownloadModel.getModel().setLogExtra(str);
        }
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        if ((downloadModel instanceof AdDownloadModel) && downloadModel.getLogExtra() != null) {
            ((AdDownloadModel) downloadModel).setLogExtra(str);
        }
    }

    public void action(long j, boolean z) {
        boolean z2;
        boolean z3;
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (downloadModel == null) {
            if (nativeDownloadModel != null) {
                downloadModel = nativeDownloadModel.getModel();
            } else {
                return;
            }
        }
        if (downloadModel != null) {
            DownloadEventConfig downloadEventConfig = ModelManager.getInstance().getDownloadEventConfig(j);
            DownloadController downloadController = ModelManager.getInstance().getDownloadController(j);
            TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
            if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixWebTrackPoint() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((downloadEventConfig instanceof AdDownloadEventConfig) && ((AdDownloadEventConfig) downloadEventConfig).defaultEventConfigSign()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (nativeDownloadModel == null) {
                if (downloadEventConfig == null || (z2 && z3)) {
                    downloadEventConfig = createDownloadEventConfigure();
                }
                if (downloadController == null) {
                    downloadController = createDownloadController();
                }
            } else {
                if (downloadEventConfig == null || (z2 && z3)) {
                    downloadEventConfig = createDefaultDownloadEventConfig(nativeDownloadModel);
                }
                if (downloadController == null) {
                    downloadController = nativeDownloadModel.getController();
                }
            }
            if (!z && GlobalInfo.getDownloadSettings().optInt("enable_not_reuse_inner_download_event_config", 0) == 1) {
                downloadEventConfig = createDefaultDownloadEventConfig();
            }
            downloadEventConfig.setDownloadScene(1);
            if ((downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).isEnableDownloadHandlerTaskKey() && (downloadModel instanceof AdDownloadModel)) {
                AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
                if (!TextUtils.isEmpty(adDownloadModel.getDownloadHandlerTaskKey())) {
                    this.mTTDownloader.action(adDownloadModel.getDownloadHandlerTaskKey(), j, 2, downloadEventConfig, downloadController);
                }
            }
            this.mTTDownloader.action(downloadModel.getDownloadUrl(), j, 2, downloadEventConfig, downloadController);
        }
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public void action(long j, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        action(j, downloadEventConfig, downloadController, null);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean tryOpenMarket(Context context, Uri uri, DownloadModel downloadModel) {
        return tryOpenMarket(context, uri, downloadModel, null, null);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public void action(long j, DownloadEventConfig downloadEventConfig, DownloadController downloadController, JSONObject jSONObject) {
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (downloadModel == null && (nativeDownloadModel == null || (downloadModel = nativeDownloadModel.getModel()) == null)) {
            return;
        }
        if (downloadEventConfig != null && downloadController != null) {
            downloadEventConfig.setDownloadScene(1);
            if ((downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).isEnableDownloadHandlerTaskKey() && (downloadModel instanceof AdDownloadModel)) {
                AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel;
                if (!TextUtils.isEmpty(adDownloadModel.getDownloadHandlerTaskKey())) {
                    if (jSONObject != null) {
                        this.mTTDownloader.action(adDownloadModel.getDownloadHandlerTaskKey(), j, 2, downloadEventConfig, downloadController, jSONObject);
                        return;
                    } else {
                        this.mTTDownloader.action(adDownloadModel.getDownloadHandlerTaskKey(), j, 2, downloadEventConfig, downloadController);
                        return;
                    }
                }
            }
            if (jSONObject != null) {
                this.mTTDownloader.action(downloadModel.getDownloadUrl(), j, 2, downloadEventConfig, downloadController, jSONObject);
                return;
            } else {
                this.mTTDownloader.action(downloadModel.getDownloadUrl(), j, 2, downloadEventConfig, downloadController);
                return;
            }
        }
        action(j);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean bind(Context context, long j, String str, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        return bind(context, j, str, downloadStatusChangeListener, i, null);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean tryOpenMarket(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return tryOpenMarket(context, uri, downloadModel, downloadEventConfig, downloadController, null);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public Dialog tryStartDownload(Context context, String str, boolean z, DownloadModel downloadModel, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        return tryStartDownload(context, str, z, downloadModel, null, null, downloadStatusChangeListener, i);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean bind(Context context, long j, String str, DownloadStatusChangeListener downloadStatusChangeListener, int i, JSONObject jSONObject) {
        AdDownloadModel model;
        updateLogExtra(j, str);
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && !DownloadInsideHelper.isOrderDownload(nativeDownloadModel.getModel()) && (model = nativeDownloadModel.getModel()) != null) {
            updateDownloadModelFromDownloadManagement(model, jSONObject);
            this.mTTDownloader.bind(context, i, downloadStatusChangeListener, nativeDownloadModel.getModel());
            return true;
        }
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(j);
        if (downloadModel != null) {
            updateDownloadModelFromDownloadManagement(downloadModel, jSONObject);
            this.mTTDownloader.bind(context, i, downloadStatusChangeListener, downloadModel);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public boolean tryOpenMarket(final Context context, final Uri uri, final DownloadModel downloadModel, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        return ((Boolean) Safe.noCatch(new Safe.Run<Boolean>() { // from class: com.ss.android.downloadlib.AdWebViewDownloadManagerImpl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ss.android.downloadlib.exception.Safe.Run
            public Boolean run() {
                return Boolean.valueOf(AdWebViewDownloadManagerImpl.this.innerTryOpenMarket(context, uri, downloadModel, downloadEventConfig, downloadController, iDownloadButtonClickListener));
            }
        })).booleanValue();
    }

    public boolean innerTryOpenMarket(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) throws JSONException {
        NativeDownloadModel nativeDownloadModel;
        Context context2 = context;
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "innerTryOpenMarket", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ToolUtils.generateTLoggerReport(downloadModel, downloadController, downloadEventConfig)));
        if (!MarketUriUtils.isMarketUri(uri)) {
            return false;
        }
        if (context2 == null) {
            context2 = GlobalInfo.getContext();
        }
        String packageNameFromUri = MarketUriUtils.getPackageNameFromUri(uri);
        if (downloadModel == null && DownloadSettingUtils.shouldOpenMarketBySettings(true)) {
            if (OpenAppUtils.tryOpenMarket(context2, packageNameFromUri).getType() != 5) {
                return false;
            }
            return true;
        }
        if (TextUtils.isEmpty(packageNameFromUri) && !TextUtils.isEmpty(downloadModel.getComplianceData())) {
            packageNameFromUri = ComplianceDataItem.getComplianceDataItem(downloadModel.getComplianceData()).getPackageName();
        }
        if (!TextUtils.isEmpty(packageNameFromUri) && (downloadModel instanceof AdDownloadModel)) {
            ((AdDownloadModel) downloadModel).setPackageName(packageNameFromUri);
        }
        if ((downloadModel instanceof AdDownloadModel) && TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            ((AdDownloadModel) downloadModel).setDownloadUrl(uri.toString());
        }
        if (downloadModel != null && ModelManager.getInstance().getNativeDownloadModel(downloadModel.getId()) != null) {
            nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(downloadModel.getId());
            if (nativeDownloadModel == null) {
                return false;
            }
        } else {
            DownloadEventConfig downloadEventConfig2 = (DownloadEventConfig) ToolUtils.getNonNull(downloadEventConfig, createDownloadEventConfigure());
            DownloadController downloadController2 = (DownloadController) ToolUtils.getNonNull(downloadController, createDownloadController(false));
            nativeDownloadModel = new NativeDownloadModel(downloadModel, downloadEventConfig2, downloadController2);
            ModelManager.getInstance().addDownloadModel(downloadModel, 2);
            ModelManager.getInstance().addDownloadEventConfig(downloadModel.getId(), downloadEventConfig2);
            ModelManager.getInstance().addDownloadController(downloadModel.getId(), downloadController2);
        }
        if (ToolUtils.isInstalledApp(downloadModel) && AdInstalledAppOpenSubManager.getInstance().tryAppLink(nativeDownloadModel, 6, packageNameFromUri, context2)) {
            return true;
        }
        if (!DownloadSettingUtils.shouldOpenMarketBySettings(true)) {
            return false;
        }
        if (nativeDownloadModel.getEvent() != null) {
            JSONObject jSONObject = new JSONObject();
            ToolUtils.safePut(jSONObject, "market_url", uri.toString());
            nativeDownloadModel.getEvent().setExtraJson(ToolUtils.mergeJson(nativeDownloadModel.getEvent().getExtraJson(), jSONObject));
        }
        if (AppStoreComplianceManager.getInstance().shouldRequestAppstorePermit(nativeDownloadModel)) {
            this.startAppStorePermitRequestTimestamp = System.currentTimeMillis();
            AppStoreComplianceManager.getInstance().jumpMarketByRequestAppStorePermit(context2, uri, nativeDownloadModel);
            return true;
        }
        boolean zShouldRequestAppStorePermit = DownloadSettingUtils.shouldRequestAppStorePermit(nativeDownloadModel.getModel());
        AdAppLinkManager.getInstance().handleMarketLinkForWeb(null, context2, 2, nativeDownloadModel, zShouldRequestAppStorePermit, null);
        return zShouldRequestAppStorePermit;
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public Dialog tryStartDownload(Context context, String str, boolean z, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i) {
        return tryStartDownload(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, false);
    }

    public Dialog innerTryStartDownload(Context context, String str, boolean z, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2) {
        return innerTryStartDownload(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, null);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public Dialog tryStartDownload(Context context, String str, boolean z, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return tryStartDownload(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, false, iDownloadButtonClickListener);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public Dialog tryStartDownload(Context context, String str, boolean z, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2) {
        return tryStartDownload(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, null);
    }

    @Override // com.ss.android.downloadad.api.AdWebViewDownloadManager
    public Dialog tryStartDownload(final Context context, final String str, final boolean z, final DownloadModel downloadModel, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final DownloadStatusChangeListener downloadStatusChangeListener, final int i, final boolean z2, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        return (Dialog) Safe.noCatch(new Safe.Run<Dialog>() { // from class: com.ss.android.downloadlib.AdWebViewDownloadManagerImpl.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ss.android.downloadlib.exception.Safe.Run
            public Dialog run() {
                return AdWebViewDownloadManagerImpl.this.innerTryStartDownload(context, str, z, downloadModel, downloadEventConfig, downloadController, downloadStatusChangeListener, i, z2, iDownloadButtonClickListener);
            }
        });
    }

    public Dialog innerTryStartDownload(Context context, String str, boolean z, final DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, boolean z2, IDownloadButtonClickListener iDownloadButtonClickListener) throws JSONException {
        final DownloadController downloadController2;
        boolean z3;
        String str2;
        if (shouldInterceptStartDownload()) {
            EventSender.sendUnityEvent(206, downloadModel.getId());
            return null;
        }
        if (isDownloadInfoExisted(downloadModel.getId())) {
            DownloadModel downloadModel2 = this.mExistedDownloadModel;
            if (downloadModel2 != null && DownloadSettingUtils.enableLandingPageDownloadBugfix(downloadModel2, downloadModel)) {
                this.mTTDownloader.action(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig, downloadController, downloadModel);
                return null;
            }
            if (z2) {
                action(downloadModel.getId(), downloadEventConfig, downloadController);
                return null;
            }
            action(downloadModel.getId());
            return null;
        }
        if (context == null || TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
            return null;
        }
        this.mTTDownloader.bind(context, i, downloadStatusChangeListener, downloadModel);
        final DownloadEventConfig downloadEventConfig2 = (DownloadEventConfig) ToolUtils.getNonNull(downloadEventConfig, createDownloadEventConfigure());
        ComplianceDataItem complianceDataItem = ComplianceDataItem.getComplianceDataItem(downloadModel.getComplianceData());
        if (DownloadHelper.isMarketDownloadAd(downloadController, complianceDataItem)) {
            downloadController2 = (DownloadController) ToolUtils.getNonNull(downloadController, createDownloadController(true));
        } else {
            downloadController2 = (DownloadController) ToolUtils.getNonNull(downloadController, createDownloadController());
        }
        downloadEventConfig2.setDownloadScene(1);
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("disable_lp_dialog", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = z3 | z;
        if (!AdLpComplianceManager.getInstance().shouldRequestComplianceInfo(context, downloadModel, downloadController2, complianceDataItem) && !z4) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str3 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStartDownload show dialog appName:");
            sb.append(downloadModel.getDownloadUrl());
            tTDownloaderLogger.innerLogD(str3, "innerTryStartDownload", StringBuilderCache.release(sb));
            IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
            if (iAdHostUIProvider != null) {
                DownloadAlertDialogInfo.Builder builder = new DownloadAlertDialogInfo.Builder(context);
                builder.setTitle(downloadModel.getName());
                if (!TextUtils.equals(downloadModel.getMimeType(), "application/vnd.android.package-archive") && !TextUtils.isEmpty(downloadModel.getMimeType())) {
                    str2 = "确认要下载此文件吗？";
                } else {
                    str2 = "确认要下载此应用吗？";
                }
                builder.setMessage(str2);
                builder.setPositiveBtnText("确认");
                builder.setNegativeBtnText("取消");
                builder.setDialogStatusChangedListener(new DownloadAlertDialogInfo.OnDialogStatusChangedListener() { // from class: com.ss.android.downloadlib.AdWebViewDownloadManagerImpl.2
                    @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                    public void onCancel(DialogInterface dialogInterface) throws JSONException {
                        AdEventHandler.getInstance().sendEvent("landing_download_dialog_cancel", downloadModel, downloadEventConfig2, downloadController2);
                    }

                    @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                    public void onNegativeBtnClick(DialogInterface dialogInterface) throws JSONException {
                        AdEventHandler.getInstance().sendEvent("landing_download_dialog_cancel", downloadModel, downloadEventConfig2, downloadController2);
                        dialogInterface.dismiss();
                    }

                    @Override // com.ss.android.download.api.model.DownloadAlertDialogInfo.OnDialogStatusChangedListener
                    public void onPositiveBtnClick(DialogInterface dialogInterface) throws JSONException {
                        AdWebViewDownloadManagerImpl.this.mTTDownloader.action(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig2, downloadController2);
                        AdEventHandler.getInstance().sendEvent("landing_download_dialog_confirm", downloadModel, downloadEventConfig2, downloadController2);
                        dialogInterface.dismiss();
                    }
                });
                builder.setScene(0);
                Dialog dialogShowDialog = iAdHostUIProvider.showDialog(builder.build());
                if (dialogShowDialog != null) {
                    AdEventHandler.getInstance().sendEvent("landing_download_dialog_show", downloadModel, downloadEventConfig2, downloadController2);
                    return dialogShowDialog;
                }
                tTDownloaderLogger.innerLogD(TAG, "innerTryStartDownload", "获取dialog为空,不符合预期,但不阻碍原有链路");
                return dialogShowDialog;
            }
            tTDownloaderLogger.innerLogE(TAG, "innerTryStartDownload", "未获取到UI相关能力,无法展示dialog");
            return null;
        }
        this.mTTDownloader.action(downloadModel.getDownloadUrl(), downloadModel.getId(), 2, downloadEventConfig2, downloadController2);
        return null;
    }
}
