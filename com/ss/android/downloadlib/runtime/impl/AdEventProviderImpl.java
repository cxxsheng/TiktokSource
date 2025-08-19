package com.ss.android.downloadlib.runtime.impl;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.download.api.config.DownloadBusinessInterceptor;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.download.api.config.DownloadUserEventLogger;
import com.ss.android.download.api.model.DownloadEventModel;
import com.ss.android.download.api.runtime.IAdEventProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdEventProviderImpl implements IAdEventProvider {
    public static final Companion Companion = new Companion();
    public final boolean enableRuntimeForAdEvent;
    public final boolean enableRuntimeForUserEvent;

    public static final class Companion {
    }

    @Override // com.ss.android.download.api.runtime.IAdEventProvider
    public void onAdV3Event(DownloadEventModel downloadEventModel) {
        if (this.enableRuntimeForAdEvent) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdEventProviderImpl", "onEventV3", "采用Runtime的能力,发送下载SDK的v3广告埋点");
            if (!GlobalInfo.getDownloadBusinessInterceptor().checkInterceptAdEvent(downloadEventModel)) {
                DownloadBusinessInterceptor downloadBusinessInterceptor = GlobalInfo.getDownloadBusinessInterceptor();
                if (downloadBusinessInterceptor != null) {
                    downloadBusinessInterceptor.beforeSendAdEvent(downloadEventModel);
                }
                IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
                if (iAdEventDepend != null) {
                    String v3EventName = downloadEventModel.getV3EventName();
                    Intrinsics.checkExpressionValueIsNotNull(v3EventName, "eventModel.v3EventName");
                    iAdEventDepend.onEventV3(v3EventName, downloadEventModel.getV3EventParams());
                }
            }
            DownloadBusinessInterceptor downloadBusinessInterceptor2 = GlobalInfo.getDownloadBusinessInterceptor();
            if (downloadBusinessInterceptor2 != null) {
                downloadBusinessInterceptor2.onSendAdEvent(downloadEventModel);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdEventProviderImpl", "onEventV3", "未采用Runtime能力,使用初始化注入的能力,发送下载SDK的v3广告侧埋点");
        DownloadEventLogger downloadEventLogger = GlobalInfo.getDownloadEventLogger();
        if (downloadEventLogger == null) {
            return;
        }
        downloadEventLogger.onV3Event(downloadEventModel);
    }

    @Override // com.ss.android.download.api.runtime.IAdEventProvider
    public void onAdEvent(DownloadEventModel downloadEventModel) throws JSONException {
        JSONObject jSONObject;
        if (this.enableRuntimeForAdEvent) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdEventProviderImpl", "onEvent", "采用Runtime的能力,发送下载SDK的广告埋点");
            if (!downloadEventModel.getLabel().equals("click")) {
                JSONObject extJson = downloadEventModel.getExtJson();
                JSONObject adExtraDataObject = downloadEventModel.getAdExtraDataObject();
                if (adExtraDataObject != null) {
                    Object objOpt = extJson.opt("ad_extra_data");
                    if (objOpt instanceof JSONObject) {
                        jSONObject = (JSONObject) objOpt;
                    } else if (objOpt instanceof String) {
                        jSONObject = new JSONObject((String) objOpt);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    Iterator<String> itKeys = adExtraDataObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, adExtraDataObject.opt(next));
                    }
                    extJson.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
                if (iAdEventDepend != null) {
                    iAdEventDepend.onAdEvent(downloadEventModel.getTag(), downloadEventModel.getLabel(), downloadEventModel.getAdId(), downloadEventModel.getExtValue(), extJson, downloadEventModel.getCategory());
                }
            }
            DownloadBusinessInterceptor downloadBusinessInterceptor = GlobalInfo.getDownloadBusinessInterceptor();
            if (downloadBusinessInterceptor != null) {
                downloadBusinessInterceptor.onSendAdEvent(downloadEventModel);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdEventProviderImpl", "onEvent", "未采用Runtime能力,使用初始化注入的能力,发送下载SDK的广告侧埋点");
        DownloadEventLogger downloadEventLogger = GlobalInfo.getDownloadEventLogger();
        if (downloadEventLogger != null) {
            downloadEventLogger.onEvent(downloadEventModel);
        }
    }

    public AdEventProviderImpl(boolean z, boolean z2) {
        this.enableRuntimeForUserEvent = z;
        this.enableRuntimeForAdEvent = z2;
    }

    @Override // com.ss.android.download.api.runtime.IAdEventProvider
    public void sendUserEvent(String str, JSONObject jSONObject) throws JSONException {
        if (this.enableRuntimeForUserEvent) {
            TTDownloaderLogger.INSTANCE.innerLogD("AdEventProviderImpl", "sendUserEvent", "采用Runtime的能力,发送下载SDK的用户侧埋点");
            ToolUtils.safePut(jSONObject, "enable_ad_runtime", 1);
            IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
            if (iAdEventDepend != null) {
                iAdEventDepend.onEventV3(str, jSONObject);
                return;
            }
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD("AdEventProviderImpl", "sendUserEvent", "未采用Runtime能力,使用初始化注入的能力,发送下载SDK的用户侧埋点");
        DownloadUserEventLogger downloadUserEventLogger = GlobalInfo.getDownloadUserEventLogger();
        if (downloadUserEventLogger == null) {
            return;
        }
        downloadUserEventLogger.onUserEvent(str, jSONObject);
    }
}
