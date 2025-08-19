package com.tt.miniapphost.ad.site;

import android.app.Activity;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteCallback;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenListener;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteOpenModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.ad.ctrl.site.IAdSiteDxAppService;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadListener;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadModel;
import com.tt.miniapphost.ad.ipc.AdIpcListener;
import com.tt.miniapphost.ad.util.TTAdUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdSiteDxppServiceImpl implements IAdSiteDxAppService {
    public final Map<Integer, AdSiteDxppModel> mTokenToModelMaps = Collections.synchronizedMap(new HashMap());

    public static class ActionCallback implements AdIpcListener {
        public AdSiteCallback mCallback;
        public AdSiteDxppModel model;

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void onIpcSuccess() {
            this.mCallback.onSuccess();
        }

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void onIpcFailure() {
            this.mCallback.onFailure(-2, "ipc failure");
        }

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void doSomething() {
            if (this.model != null) {
                AdSiteOpenModel adSiteOpenModel = new AdSiteOpenModel();
                adSiteOpenModel.dxppModel = this.model;
                AdIpcActivity.openAdLandPage(TTAdUtils.getApplication(), adSiteOpenModel, null);
            }
        }

        public ActionCallback(AdSiteCallback adSiteCallback) {
            this.mCallback = adSiteCallback;
        }

        public ActionCallback(AdSiteCallback adSiteCallback, AdSiteDxppModel adSiteDxppModel) {
            this.mCallback = adSiteCallback;
            this.model = adSiteDxppModel;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void unsubscribeAppAds() {
        synchronized (this.mTokenToModelMaps) {
            Iterator<Map.Entry<Integer, AdSiteDxppModel>> it = this.mTokenToModelMaps.entrySet().iterator();
            while (it.hasNext()) {
                AdSiteDxppModel value = it.next().getValue();
                AdIpcBridge.unbindAdDownload(TTAdUtils.buildDownloadModelJson(value), buildToken(value), null);
                it.remove();
            }
        }
    }

    private AdIpcDownloadListener castAdIpcDownloadListener(final AdSiteDxppListener adSiteDxppListener) {
        return new AdIpcDownloadListener() { // from class: com.tt.miniapphost.ad.site.AdSiteDxppServiceImpl.1
            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadStart() {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onDownloadStart();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onIdle() {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onIdle();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadFailed(AdIpcDownloadModel adIpcDownloadModel) {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onDownloadFailure();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadFinished(AdIpcDownloadModel adIpcDownloadModel) {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onDownloadFinished();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onInstalled(AdIpcDownloadModel adIpcDownloadModel) {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onInstalled();
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadActive(AdIpcDownloadModel adIpcDownloadModel, int i) {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onDownloading(adIpcDownloadModel.totalBytes, adIpcDownloadModel.currentBytes);
                }
            }

            @Override // com.tt.miniapphost.ad.ipc.AdIpcDownloadListener
            public void onDownloadPaused(AdIpcDownloadModel adIpcDownloadModel, int i) {
                AdSiteDxppListener adSiteDxppListener2 = adSiteDxppListener;
                if (adSiteDxppListener2 != null) {
                    adSiteDxppListener2.onDownloadPaused(adIpcDownloadModel.totalBytes, adIpcDownloadModel.currentBytes);
                }
            }
        };
    }

    private int buildToken(AdSiteDxppModel adSiteDxppModel) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(adSiteDxppModel.downloadToken);
            stringBuffer.append("#");
            stringBuffer.append(adSiteDxppModel.currentMicroAppId);
            stringBuffer.append("#");
            stringBuffer.append(adSiteDxppModel.downloadUrl);
            return stringBuffer.toString().hashCode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.sit.ads25", "butok", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void adTrackUrls(List<String> list, JSONObject jSONObject) {
        AdIpcBridge.adTrackUrls(list, jSONObject);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void cancelDxppAd(AdSiteDxppModel adSiteDxppModel, AdSiteCallback adSiteCallback) {
        int iBuildToken = buildToken(adSiteDxppModel);
        AdIpcBridge.cancelAdDownload(TTAdUtils.buildDownloadModelJson(adSiteDxppModel), new ActionCallback(adSiteCallback));
        this.mTokenToModelMaps.remove(Integer.valueOf(iBuildToken));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void dxppAd(AdSiteDxppModel adSiteDxppModel, AdSiteCallback adSiteCallback) {
        AdIpcBridge.adDownload(TTAdUtils.buildDownloadModelJson(adSiteDxppModel), TTAdUtils.buildDownloadEventConfigJson(adSiteDxppModel), TTAdUtils.buildDownloadControllerJson(adSiteDxppModel), new ActionCallback(adSiteCallback, adSiteDxppModel));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void unsubscribeAppAd(AdSiteDxppModel adSiteDxppModel, AdSiteCallback adSiteCallback) {
        int iBuildToken = buildToken(adSiteDxppModel);
        AdIpcBridge.unbindAdDownload(TTAdUtils.buildDownloadModelJson(adSiteDxppModel), iBuildToken, new ActionCallback(adSiteCallback));
        this.mTokenToModelMaps.remove(Integer.valueOf(iBuildToken));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void openAdLandPageLinks(Activity activity, AdSiteOpenModel adSiteOpenModel, AdSiteOpenListener adSiteOpenListener) {
        AdIpcActivity.openAdLandPage(activity, adSiteOpenModel, adSiteOpenListener);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager
    public void subscribeAppAd(AdSiteDxppModel adSiteDxppModel, AdSiteDxppListener adSiteDxppListener, AdSiteCallback adSiteCallback) {
        int iBuildToken = buildToken(adSiteDxppModel);
        AdIpcBridge.bindAdDownload(TTAdUtils.buildDownloadModelJson(adSiteDxppModel), iBuildToken, castAdIpcDownloadListener(adSiteDxppListener), new ActionCallback(adSiteCallback));
        this.mTokenToModelMaps.put(Integer.valueOf(iBuildToken), adSiteDxppModel);
    }
}
