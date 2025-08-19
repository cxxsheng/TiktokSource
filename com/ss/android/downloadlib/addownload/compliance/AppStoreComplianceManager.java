package com.ss.android.downloadlib.addownload.compliance;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.AdAppLinkManager;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppStoreComplianceManager {
    public static final String TAG = "AppStoreComplianceManager";

    public static class Holder {
        public static final AppStoreComplianceManager INSTANCE = new AppStoreComplianceManager();
    }

    public String getBaseUrl() {
        return "https://apps.bytesfield.com/customer/api/app/appstore_permit";
    }

    public AppStoreComplianceManager() {
    }

    public static AppStoreComplianceManager getInstance() {
        return Holder.INSTANCE;
    }

    public ComplianceResult parseResponse(String str) {
        return ComplianceResult.fromJson(str);
    }

    public boolean shouldRequestAppstorePermit(NativeDownloadModel nativeDownloadModel) {
        if ((TextUtils.isEmpty(nativeDownloadModel.getComplianceItem().getComplianceDataString()) && !nativeDownloadModel.getModel().isAd() && nativeDownloadModel.getCallScene() <= 0) || DownloadHelper.isMarketDownloadAd(nativeDownloadModel.getController(), nativeDownloadModel.getComplianceItem())) {
            return false;
        }
        return DownloadSettingUtils.shouldRequestAppStorePermit(nativeDownloadModel.getModel());
    }

    public void setMarketOnlineStatus(NativeDownloadModel nativeDownloadModel, int i) {
        nativeDownloadModel.getComplianceItem().setMarketOnlineStatus(i);
        NativeDownloadModel nativeDownloadModel2 = ModelManager.getInstance().getNativeDownloadModel(nativeDownloadModel.getId());
        if (nativeDownloadModel2 != null) {
            nativeDownloadModel2.getComplianceItem().setMarketOnlineStatus(i);
        }
    }

    public void requestAppStoreCompliance(final NativeDownloadModel nativeDownloadModel, final IHttpCallback iHttpCallback) {
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        if (iAdNetworkProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError("未获取到网络能力");
        } else {
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.compliance.AppStoreComplianceManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AppStoreComplianceManager appStoreComplianceManager = AppStoreComplianceManager.this;
                    appStoreComplianceManager.postApiByComplianceData(appStoreComplianceManager.getBaseUrl(), AppStoreComplianceManager.this.getRequestBody(nativeDownloadModel, false, -1), iHttpCallback, iAdNetworkProvider);
                }
            });
        }
    }

    public void setAppStorePermit(NativeDownloadModel nativeDownloadModel, int i) {
        int i2;
        nativeDownloadModel.getComplianceItem().setAppStorePermit(i);
        NativeDownloadModel nativeDownloadModel2 = ModelManager.getInstance().getNativeDownloadModel(nativeDownloadModel.getId());
        if (1 == i) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if (nativeDownloadModel.getController() != null) {
            nativeDownloadModel.getController().setDownloadMode(i2);
        }
        if (nativeDownloadModel2 != null) {
            nativeDownloadModel2.getComplianceItem().setAppStorePermit(i);
            nativeDownloadModel2.getController().setDownloadMode(i2);
        }
    }

    public void jumpMarketByRequestAppStorePermit(final Context context, final Uri uri, final NativeDownloadModel nativeDownloadModel) {
        requestAppStoreCompliance(nativeDownloadModel, new IHttpCallback() { // from class: com.ss.android.downloadlib.addownload.compliance.AppStoreComplianceManager.1
            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onError(Throwable th) {
                AppStoreComplianceManager.this.setAppStorePermit(nativeDownloadModel, 0);
                AdLpComplianceManager.getInstance().requestComplianceData(nativeDownloadModel, context);
                EventSender.sendLpAppstoreErrorEvent(305, nativeDownloadModel);
            }

            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onResponse(String str) throws JSONException {
                if (TextUtils.isEmpty(str)) {
                    EventSender.sendLpAppstoreErrorEvent(303, nativeDownloadModel);
                    AdLpComplianceManager.getInstance().requestComplianceData(nativeDownloadModel, context);
                    AppStoreComplianceManager.this.setAppStorePermit(nativeDownloadModel, 0);
                    return;
                }
                ComplianceResult response = AppStoreComplianceManager.this.parseResponse(str);
                AppStoreComplianceManager.this.setAppStorePermit(nativeDownloadModel, response.getAppstorePermit());
                AppStoreComplianceManager.this.setMarketOnlineStatus(nativeDownloadModel, response.getMarketOnlineStatus());
                if (DownloadHelper.canOpenMarketJudgeByServer(response)) {
                    JSONObject jSONObject = new JSONObject();
                    ToolUtils.safePut(jSONObject, "market_url", uri.toString());
                    AdAppLinkManager.getInstance().handleMarketLinkForWeb(jSONObject, context, 2, nativeDownloadModel, true, null);
                } else {
                    EventSender.sendLpAppstoreErrorEvent(302, nativeDownloadModel);
                    AdLpComplianceManager.getInstance().requestComplianceData(nativeDownloadModel, context);
                }
            }
        });
    }

    public byte[] getRequestBody(NativeDownloadModel nativeDownloadModel, boolean z, int i) throws JSONException {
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
            jSONObject.put("id", String.valueOf(nativeDownloadModel.getId()));
            jSONObject.put("download_url", originUrl);
            jSONObject.put(Constants.PACKAGE_NAME, nativeDownloadModel.getPackageName());
            jSONObject.put("compliance_data", nativeDownloadModel.getModel().getComplianceData());
            if (z) {
                jSONObject.put("sender_package_name", GlobalInfo.getContext().getPackageName());
                jSONObject.put("sender_version", versionCode);
                if (i > 0) {
                    jSONObject.put("store", i);
                }
            }
            if (nativeDownloadModel.getModel().getDeepLink() != null) {
                if (TextUtils.isEmpty(nativeDownloadModel.getModel().getDeepLink().getWebUrl())) {
                    TTDownloaderMonitor.inst().monitorDataError(false, "web_url is null");
                    EventSender.sendUnityEvent(202, nativeDownloadModel.getId());
                }
                jSONObject.put("web_url", nativeDownloadModel.getModel().getDeepLink().getWebUrl());
            } else {
                TTDownloaderMonitor.inst().monitorDataError(false, "deeplink is null");
                EventSender.sendUnityEvent(201, nativeDownloadModel.getId());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.AppStoreComplianceManager", "getRequestBody", "java/lang/Exception", ProfileManager.VERSION);
            EventSender.sendLpAppstoreErrorEvent(301, nativeDownloadModel.getId());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRequestBody: paramsStr: ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        tTDownloaderLogger.innerLogD(str, "getRequestBody", StringBuilderCache.release(sb));
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes();
    }

    public void postApiByComplianceData(String str, byte[] bArr, IHttpCallback iHttpCallback, IAdNetworkProvider iAdNetworkProvider) {
        iAdNetworkProvider.postBody(str, bArr, "application/json; charset=utf-8", 0, iHttpCallback);
    }
}
