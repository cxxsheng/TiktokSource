package com.ss.android.downloadlib.addownload.compliance;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.ComplianceDataItem;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.activity.AppInfoDialogActivity;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.CommonDownloadHandler;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AdAppLinkManager;
import com.ss.android.downloadlib.applink.AdInstalledAppOpenSubManager;
import com.ss.android.downloadlib.applink.IDownloadClickInterceptor;
import com.ss.android.downloadlib.applink.MarketUriUtils;
import com.ss.android.downloadlib.constants.MimeType;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdLpComplianceManager {
    public static final String TAG = "AdLpComplianceManager";
    public long beforeJumpDownloadId;
    public String beforeJumpDownloadUrl;
    public SoftReference<Activity> dialogActivityRef;
    public WeakReference<Activity> dialogActivityRefWeak;
    public long lastClickTimeMs;
    public WeakReference<Context> mContextRef;
    public final Map<String, Long> requestStartTimeMap;
    public final AtomicInteger retryPostCount;

    public static class SingleTonHolder {
        public static AdLpComplianceManager INSTANCE = new AdLpComplianceManager();
    }

    public static AdLpComplianceManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void toastMessageWhenNoDownloadHandler() {
        toastMessageWhenAdpDialogUnShown("发生未知错误,请返回下载页面继续操作");
    }

    public AdLpComplianceManager() {
        this.requestStartTimeMap = new HashMap();
        this.beforeJumpDownloadId = -1L;
        this.retryPostCount = new AtomicInteger(0);
    }

    public String getBaseUrl() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.retryPostCount.get() < 3) {
            str = "https://apps.bytesfield.com";
        } else {
            str = "https://apps.bytesfield-b.com";
        }
        sb.append(str);
        sb.append("/customer/api/app/uniform");
        return StringBuilderCache.release(sb);
    }

    public Activity popDialogActivity() {
        SoftReference<Activity> softReference = this.dialogActivityRef;
        if (softReference != null) {
            Activity activity = softReference.get();
            this.dialogActivityRef = null;
            return activity;
        }
        WeakReference<Activity> weakReference = this.dialogActivityRefWeak;
        if (weakReference == null) {
            return null;
        }
        Activity activity2 = weakReference.get();
        this.dialogActivityRefWeak = null;
        return activity2;
    }

    private boolean shouldInterceptMistakeClick() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        long jOptLong = 500;
        if (iAdSDKSettingsProvider != null) {
            jOptLong = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optLong("intercept_mistake_click", 500L);
        }
        if (System.currentTimeMillis() - this.lastClickTimeMs < jOptLong) {
            return true;
        }
        this.lastClickTimeMs = System.currentTimeMillis();
        return false;
    }

    public void toastMessageWhenAdpDialogUnShown() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        String strOptString = "获取应用信息不全，暂时无法下载";
        if (iAdSDKSettingsProvider != null) {
            strOptString = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("ad_lp_not_response_toast", "获取应用信息不全，暂时无法下载");
        }
        toastMessageWhenAdpDialogUnShown(strOptString);
    }

    private boolean shouldReplaceDownloadUrl(ComplianceResult complianceResult) {
        if (complianceResult == null || complianceResult.getHijackPermit() != 1) {
            return false;
        }
        return true;
    }

    public void showAppInfoDialog(long j) {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            AppInfoDialogActivity.showAppInfoDialog(weakReference.get(), j);
        } else {
            TTDelegateActivity.showAppInfoDialog(j);
        }
    }

    public void toastMessageWhenAdpDialogUnShown(final String str) {
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                if (iAdHostUIProvider2 != null) {
                    iAdHostUIProvider2.showToast(6, GlobalInfo.getContext(), null, str, null, 0);
                }
            }
        });
    }

    private void setMimeTypeToApk(NativeDownloadModel nativeDownloadModel) {
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(nativeDownloadModel.getId());
        NativeDownloadModel nativeDownloadModel2 = ModelManager.getInstance().getNativeDownloadModel(nativeDownloadModel.getId());
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setMimeType("application/vnd.android.package-archive");
        }
        if (nativeDownloadModel2 != null) {
            nativeDownloadModel2.getModel().setMimeType("application/vnd.android.package-archive");
        }
    }

    public long getRequestDuration(NativeDownloadModel nativeDownloadModel) {
        Long l = this.requestStartTimeMap.get(nativeDownloadModel.getDownloadUrl());
        if (l != null && l.longValue() != 0) {
            this.requestStartTimeMap.remove(nativeDownloadModel.getDownloadUrl());
            return System.currentTimeMillis() - l.longValue();
        }
        return -1L;
    }

    public void pushDialogActivity(Activity activity) {
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixSoftListener() == 1) {
            this.dialogActivityRefWeak = new WeakReference<>(activity);
        } else {
            this.dialogActivityRef = new SoftReference<>(activity);
        }
    }

    public int shouldMoveListenerToOtherHandler(DownloadModel downloadModel) {
        if (this.beforeJumpDownloadUrl == null || downloadModel == null || TextUtils.isEmpty(downloadModel.getDownloadUrl()) || ((downloadModel.getDownloadUrl().equals(this.beforeJumpDownloadUrl) || this.beforeJumpDownloadId != downloadModel.getId() || !downloadModel.getDownloadUrl().startsWith("https://apps.bytesfield.com")) && !downloadModel.getDownloadUrl().startsWith("https://apps.bytesfield-b.com"))) {
            return 0;
        }
        OriginUrlCache.getInstance().putOriginUrl(this.beforeJumpDownloadUrl, downloadModel.getDownloadUrl());
        this.beforeJumpDownloadUrl = null;
        this.beforeJumpDownloadId = -1L;
        return 1;
    }

    public void startDownload(long j) throws JSONException {
        String downloadUrl;
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel == null) {
            return;
        }
        setMimeTypeToApk(nativeDownloadModel);
        if (nativeDownloadModel.getModel() != null) {
            downloadUrl = nativeDownloadModel.getModel().getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("stop_download_when_url_is_market_link", 1) == 1 && !TextUtils.isEmpty(downloadUrl) && MarketUriUtils.isMarketUri(Uri.parse(downloadUrl))) {
            EventSender.sendErrorEvent(113, j);
            toastMessageWhenAdpDialogUnShown();
            return;
        }
        CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(downloadUrl);
        if (commonDownloadHandler != null) {
            commonDownloadHandler.innerStartDownload(true, true);
        } else {
            EventSender.sendErrorEvent(112, j);
            TTDownloaderMonitor.inst().monitorPathError("startDownload handler null");
        }
    }

    public static boolean isAppInfoError(long j, ComplianceResult.AuthInfo authInfo) {
        if (authInfo != null && !TextUtils.isEmpty(authInfo.getAppName()) && !TextUtils.isEmpty(authInfo.getVersionName()) && !TextUtils.isEmpty(authInfo.getDeveloperName())) {
            if (TextUtils.isEmpty(authInfo.getPackageName()) || TextUtils.isEmpty(authInfo.getPolicyUrl()) || authInfo.getPermissions() == null || authInfo.getPermissions().isEmpty() || TextUtils.isEmpty(authInfo.getDescUrl())) {
                EventSender.sendUnityEvent(204, j);
                return false;
            }
            return false;
        }
        return true;
    }

    public boolean replaceDownloadUrl(NativeDownloadModel nativeDownloadModel, ComplianceResult complianceResult) {
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(nativeDownloadModel.getId());
        String downloadUrl = downloadModel.getDownloadUrl();
        ComplianceResultCache.getInstance().removeComplianceResult(downloadUrl);
        if (!(downloadModel instanceof AdDownloadModel)) {
            return false;
        }
        ((AdDownloadModel) downloadModel).setDownloadUrl(complianceResult.getHijackUrl());
        OriginUrlCache.getInstance().putOriginUrl(downloadUrl, complianceResult.getHijackUrl());
        if (!TextUtils.isEmpty(OriginUrlCache.getInstance().getOriginUrl(downloadUrl))) {
            OriginUrlCache.getInstance().putOriginUrl(OriginUrlCache.getInstance().getOriginUrl(downloadUrl), complianceResult.getHijackUrl());
        }
        nativeDownloadModel.getModel().setDownloadUrl(complianceResult.getHijackUrl());
        if (!DownloadDispatcher.getInstance().reBindHandler(downloadUrl, downloadModel)) {
            return false;
        }
        ComplianceResultCache.getInstance().putComplianceResult(complianceResult.getHijackUrl(), complianceResult);
        return true;
    }

    public void requestComplianceData(final NativeDownloadModel nativeDownloadModel, Context context) {
        this.mContextRef = new WeakReference<>(context);
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
            toastMessageWhenAdpDialogUnShown();
        } else if (shouldInterceptMistakeClick()) {
            EventSender.sendUnityEvent(205, nativeDownloadModel.getId());
        } else {
            this.requestStartTimeMap.put(nativeDownloadModel.getDownloadUrl(), Long.valueOf(System.currentTimeMillis()));
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AdLpComplianceManager adLpComplianceManager = AdLpComplianceManager.this;
                    adLpComplianceManager.postApiByComplianceData(nativeDownloadModel, adLpComplianceManager.getBaseUrl(), AdLpComplianceManager.this.getRequestBody(nativeDownloadModel, false, -1, -1), iAdNetworkProvider);
                }
            });
        }
    }

    private boolean openDetailLp(NativeDownloadModel nativeDownloadModel, ComplianceResult complianceResult) throws JSONException {
        if (nativeDownloadModel == null || complianceResult == null || TextUtils.isEmpty(complianceResult.getBackWebUrl()) || DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("jump_back_web_url", 0) != 1 || complianceResult.getDownloadPermit() != 0) {
            return false;
        }
        this.beforeJumpDownloadUrl = nativeDownloadModel.getDownloadUrl();
        this.beforeJumpDownloadId = nativeDownloadModel.getId();
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(nativeDownloadModel.getId());
        DeepLink deepLink = downloadModel.getDeepLink();
        if (deepLink != null) {
            deepLink.setWebUrl(complianceResult.getBackWebUrl());
            deepLink.setWebTitle("应用详情页");
            deepLink.setJumpToDetailPage(true);
        } else {
            deepLink = new DeepLink();
            deepLink.setWebUrl(complianceResult.getBackWebUrl());
            deepLink.setWebTitle("应用详情页");
            deepLink.setJumpToDetailPage(true);
            if (downloadModel instanceof AdDownloadModel) {
                ((AdDownloadModel) downloadModel).setDeepLink(deepLink);
            }
        }
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setDeepLink(deepLink);
            DeepLink deepLink2 = nativeDownloadModel.getModel().getDeepLink();
            if (deepLink2 != null) {
                deepLink2.setWebUrl(complianceResult.getBackWebUrl());
            }
            CommonDownloadHandler commonDownloadHandler = DownloadDispatcher.getInstance().getCommonDownloadHandler(nativeDownloadModel.getDownloadUrl());
            if (commonDownloadHandler == null) {
                IAdDownloadActionProvider iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class);
                if (iAdDownloadActionProvider != null) {
                    iAdDownloadActionProvider.onItemClick(GlobalInfo.getContext(), nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
                }
                if (TextUtils.isEmpty(nativeDownloadModel.getWebUrl())) {
                    DownloadInsideHelper.processWhenWebUrlNull();
                }
                AdEventHandler.getInstance().sendOpenWebEvent("open_web", nativeDownloadModel.getId());
            } else {
                commonDownloadHandler.openLandingPage();
            }
            EventSender.sendErrorEvent(-3, nativeDownloadModel.getId());
            return true;
        }
        return false;
    }

    public void handlePackageDownload(NativeDownloadModel nativeDownloadModel, ComplianceResult complianceResult) throws JSONException {
        if (complianceResult.getDownloadPermit() != 1) {
            EventSender.sendErrorEvent(102, nativeDownloadModel.getId());
            if (!openDetailLp(nativeDownloadModel, complianceResult)) {
                toastMessageWhenAdpDialogUnShown(complianceResult.getMessage());
                return;
            }
            return;
        }
        if (shouldReplaceDownloadUrl(complianceResult)) {
            if (TextUtils.isEmpty(complianceResult.getHijackUrl())) {
                toastMessageWhenAdpDialogUnShown(complianceResult.getMessage());
                EventSender.sendErrorEvent(104, nativeDownloadModel.getId());
                return;
            } else if (!replaceDownloadUrl(nativeDownloadModel, complianceResult)) {
                toastMessageWhenAdpDialogUnShown();
                EventSender.sendErrorEvent(111, nativeDownloadModel.getId());
                return;
            }
        }
        if (isAppInfoError(nativeDownloadModel.getId(), complianceResult.getAuthInfo())) {
            toastMessageWhenAdpDialogUnShown(complianceResult.getMessage());
            EventSender.sendErrorEvent(106, nativeDownloadModel.getId());
            return;
        }
        if (complianceResult.getShowAuth()) {
            BitmapCache.getInstance().loadBitmap(ComplianceResultCache.getResultId(nativeDownloadModel.getDownloadUrl()), nativeDownloadModel.getId(), complianceResult.getAuthInfo().getIconUrl());
            EventSender.sendComplianceTryShowEvent(nativeDownloadModel);
            showAppInfoDialog(ComplianceResultCache.getResultId(nativeDownloadModel.getDownloadUrl()));
        } else {
            startDownload(nativeDownloadModel.getId());
        }
        EventSender.sendErrorEvent(-2, nativeDownloadModel.getId());
    }

    public void parseResponse(final NativeDownloadModel nativeDownloadModel, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                toastMessageWhenAdpDialogUnShown();
                EventSender.sendErrorEvent(103, nativeDownloadModel.getId());
                return;
            }
            this.retryPostCount.set(0);
            final ComplianceResult complianceResultFromJson = ComplianceResult.fromJson(str);
            complianceResultFromJson.setId(nativeDownloadModel.getId());
            complianceResultFromJson.setRequestDuration(getRequestDuration(nativeDownloadModel));
            ComplianceResultCache.getInstance().putComplianceResult(nativeDownloadModel.getDownloadUrl(), complianceResultFromJson);
            if (complianceResultFromJson.getCode() != 0) {
                EventSender.sendErrorEvent(105, nativeDownloadModel.getId());
                if (!openDetailLp(nativeDownloadModel, complianceResultFromJson)) {
                    toastMessageWhenAdpDialogUnShown(complianceResultFromJson.getMessage());
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(complianceResultFromJson.getPackageName()) && TextUtils.isEmpty(nativeDownloadModel.getPackageName())) {
                DownloadHelper.setPackageName(nativeDownloadModel, complianceResultFromJson.getPackageName());
            }
            if (ToolUtils.isInstalledApp(nativeDownloadModel.getModel()) && AdInstalledAppOpenSubManager.getInstance().tryAppLink(nativeDownloadModel, 5, nativeDownloadModel.getPackageName(), GlobalInfo.getContext())) {
                return;
            }
            if (DownloadHelper.canOpenMarketJudgeByServer(complianceResultFromJson) && DownloadSettingUtils.shouldOpenMarketBySettings(false)) {
                if (!RomUtils.isMiui() || (RomUtils.isMiui() && !TextUtils.isEmpty(complianceResultFromJson.getMarketDeepLink()))) {
                    AdAppLinkManager.getInstance().handleMarketLinkForWeb(null, GlobalInfo.getContext(), 2, nativeDownloadModel, false, new IDownloadClickInterceptor() { // from class: com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager.4
                        @Override // com.ss.android.downloadlib.applink.IDownloadClickInterceptor
                        public void onInterceptClick(boolean z, int i) throws JSONException {
                            if (!z) {
                                AdLpComplianceManager.this.handlePackageDownload(nativeDownloadModel, complianceResultFromJson);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            handlePackageDownload(nativeDownloadModel, complianceResultFromJson);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AdLpComplianceManager", "pares1", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "AdLpComplianceManager parseResponse");
        }
    }

    public void postApiByComplianceData(final NativeDownloadModel nativeDownloadModel, final String str, final byte[] bArr, final IAdNetworkProvider iAdNetworkProvider) {
        iAdNetworkProvider.postBody(str, bArr, "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager.2
            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onResponse(String str2) {
                AdLpComplianceManager.this.parseResponse(nativeDownloadModel, str2);
            }

            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onError(Throwable th) {
                AdLpComplianceManager.this.retryRequest(nativeDownloadModel, str, bArr, iAdNetworkProvider);
            }
        });
    }

    public void retryRequest(NativeDownloadModel nativeDownloadModel, String str, byte[] bArr, IAdNetworkProvider iAdNetworkProvider) {
        if (this.retryPostCount.get() < 6) {
            this.retryPostCount.incrementAndGet();
            postApiByComplianceData(nativeDownloadModel, str, bArr, iAdNetworkProvider);
        } else {
            toastMessageWhenAdpDialogUnShown("当前网络不佳，请稍后再试");
            this.retryPostCount.set(0);
            EventSender.sendErrorEvent(107, nativeDownloadModel.getId());
        }
    }

    public void showAppInfoDialogInFeed(JSONObject jSONObject, DownloadModel downloadModel, DownloadInfo downloadInfo, int i) {
        int status;
        int status2;
        long resultId = ComplianceResultCache.getResultId(downloadModel.getDownloadUrl());
        BitmapCache.getInstance().loadBitmap(resultId, downloadModel.getId(), downloadModel.getAppIcon());
        if (jSONObject != null) {
            WeakReference<Context> weakReference = this.mContextRef;
            if (weakReference != null) {
                Context context = weakReference.get();
                long id = downloadModel.getId();
                if (downloadInfo == null) {
                    status2 = 0;
                } else {
                    status2 = downloadInfo.getStatus();
                }
                AppInfoDialogActivity.showAppInfoDialog(context, jSONObject, id, resultId, status2, i);
                return;
            }
            long id2 = downloadModel.getId();
            if (downloadInfo == null) {
                status = 0;
            } else {
                status = downloadInfo.getStatus();
            }
            TTDelegateActivity.showAppInfoDialog(jSONObject, id2, resultId, status, i);
        }
    }

    public byte[] getRequestBody(NativeDownloadModel nativeDownloadModel, boolean z, int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        String versionCode = "0";
        if (iAdUserInfoProvider != null && iAdUserInfoProvider.getAppUserInfo() != null) {
            versionCode = iAdUserInfoProvider.getAppUserInfo().getVersionCode();
        }
        try {
            String originUrl = OriginUrlCache.getInstance().getOriginUrl(nativeDownloadModel.getDownloadUrl());
            if (TextUtils.isEmpty(originUrl)) {
                originUrl = nativeDownloadModel.getDownloadUrl();
            }
            jSONObject.put("download_url", originUrl);
            jSONObject.put(Constants.PACKAGE_NAME, nativeDownloadModel.getPackageName());
            jSONObject.put("call_scene", nativeDownloadModel.getCallScene());
            if (z) {
                jSONObject.put("sender_package_name", GlobalInfo.getContext().getPackageName());
                jSONObject.put("sender_version", versionCode);
                if (i2 != -1) {
                    jSONObject.put("detail_style", i2);
                }
                if (i > 0) {
                    jSONObject.put("store", i);
                }
            } else {
                jSONObject.put("id", String.valueOf(nativeDownloadModel.getId()));
                jSONObject.put("compliance_data", nativeDownloadModel.getModel().getComplianceData());
                if (nativeDownloadModel.getModel().getDeepLink() != null) {
                    if (TextUtils.isEmpty(nativeDownloadModel.getModel().getDeepLink().getWebUrl())) {
                        TTDownloaderMonitor.inst().monitorDataError("web_url is null");
                        EventSender.sendUnityEvent(202, nativeDownloadModel.getId());
                    }
                    jSONObject.put("web_url", nativeDownloadModel.getModel().getDeepLink().getWebUrl());
                } else {
                    TTDownloaderMonitor.inst().monitorDataError("deeplink is null");
                    EventSender.sendUnityEvent(201, nativeDownloadModel.getId());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AdLpComplianceManager", "getRequestBody", "java/lang/Exception", ProfileManager.VERSION);
            EventSender.sendErrorEvent(101, nativeDownloadModel.getId());
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
    }

    public boolean shouldRequestComplianceInfo(Context context, DownloadModel downloadModel, DownloadController downloadController, ComplianceDataItem complianceDataItem) {
        this.mContextRef = new WeakReference<>(context);
        if (downloadModel == null || downloadController == null) {
            return false;
        }
        if (TextUtils.isEmpty(downloadModel.getComplianceData()) && !downloadModel.isAd() && downloadModel.getCallScene() <= 0) {
            return false;
        }
        if (complianceDataItem == null) {
            complianceDataItem = new ComplianceDataItem(downloadModel.getComplianceData());
        }
        if (!com.ss.android.download.api.utils.ToolUtils.isApkDownloadUrl(downloadModel.getDownloadUrl()) && downloadModel.getMimeType() != null && DownloadSettingUtils.getSetting(downloadModel).optInt("not_apk_should_request") == 0) {
            Iterator<String> it = MimeType.NOT_APK_TYPE.iterator();
            while (it.hasNext()) {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AdLpComplianceManager", "shouldRequestComplianceInfo", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("判断是否是apk失败:");
                    sb.append(e.getMessage());
                    tTDownloaderLogger.innerLogE(str, "shouldRequestComplianceInfo", StringBuilderCache.release(sb));
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(it.next()).matcher(downloadModel.getMimeType()).matches()) {
                    return false;
                }
            }
        }
        if (DownloadHelper.isMarketDownloadAd(downloadController, complianceDataItem)) {
            return true;
        }
        if (complianceDataItem.getDownloadUniform() == 1 && DownloadSettingUtils.getSetting(downloadModel).optInt("ad_lp_should_request_info", 1) == 0) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "shouldRequestComplianceInfo", "形式合规，且请求合规信息开关关闭，豁免不出六要素弹窗");
            return false;
        }
        return downloadController.enableShowComplianceDialog();
    }
}
