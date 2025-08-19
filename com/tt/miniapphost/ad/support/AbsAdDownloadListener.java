package com.tt.miniapphost.ad.support;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IDownloadStatus;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.track.TrackerManager;
import com.tt.miniapphost.ad.ipc.AdIpcActivity;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import com.tt.miniapphost.ad.ipc.AdIpcDownloadListener;
import com.tt.miniapphost.ad.ipc.AdIpcListener;
import com.tt.miniapphost.ad.util.TTAdUtils;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class AbsAdDownloadListener implements IDownloadListener {
    public final AdIpcListener DEFAULT_IPC_LISTENER = new AdIpcListener() { // from class: com.tt.miniapphost.ad.support.AbsAdDownloadListener.1
        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void doSomething() {
        }

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void onIpcFailure() {
        }

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void onIpcSuccess() {
        }
    };

    public abstract AdIpcDownloadListener castAdIpcDownloadListener(IDownloadStatus iDownloadStatus);

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public boolean isDownloaded(Activity activity, String str) {
        return false;
    }

    public class AdIpcListenerWraperToOpenWebURL implements AdIpcListener {
        public BaseAd baseAd;
        public Context context;

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void onIpcFailure() {
        }

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void onIpcSuccess() {
        }

        @Override // com.tt.miniapphost.ad.ipc.AdIpcListener
        public void doSomething() throws JSONException {
            String clickButtonTag;
            JSONObject extraJson;
            BaseAd baseAd = this.baseAd;
            if (baseAd != null) {
                AdIpcActivity.openWebUrl(this.context, baseAd.getOpenUrl(), this.baseAd.getWebUrl(), this.baseAd.getMicroAppUrl(), null, this.baseAd);
                ExcitingDownloadAdEventModel downloadEvent = this.baseAd.getDownloadEvent();
                if (downloadEvent != null && !TextUtils.isEmpty(downloadEvent.getClickButtonTag())) {
                    clickButtonTag = downloadEvent.getClickButtonTag();
                } else {
                    clickButtonTag = "detail_ad";
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("refer", "download_button");
                    jSONObject.put("is_ad_event", ProfileManager.VERSION);
                    jSONObject.put("log_extra", this.baseAd.getLogExtra());
                    if (downloadEvent != null) {
                        extraJson = downloadEvent.getExtraJson();
                    } else {
                        extraJson = null;
                    }
                    jSONObject.put("ad_extra_data", extraJson);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.ad.sup.abs68", "dosom1", "org/json/JSONException", ProfileManager.VERSION);
                }
                InnerVideoAd.inst().onAdEvent(this.context, clickButtonTag, "click", this.baseAd.getId(), jSONObject);
                if (this.baseAd.getClickTrackUrl() != null) {
                    BaseAd baseAd2 = this.baseAd;
                    TrackerManager.sendClick(baseAd2, baseAd2.getClickTrackUrl());
                }
            }
        }

        public AdIpcListenerWraperToOpenWebURL(BaseAd baseAd, Context context) {
            this.baseAd = baseAd;
            this.context = context;
        }
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public void unbind(Activity activity, String str, BaseAd baseAd) {
        AdIpcBridge.unbindAdDownload(TTAdUtils.buildDownloadModelJson(baseAd), baseAd.hashCode(), this.DEFAULT_IPC_LISTENER);
    }

    public void adDownload(final Context context, String str, final BaseAd baseAd) throws JSONException {
        final JSONObject jSONObjectBuildDownloadModelJson = TTAdUtils.buildDownloadModelJson(baseAd);
        final JSONObject jSONObjectBuildDownloadEventConfigJson = TTAdUtils.buildDownloadEventConfigJson(baseAd);
        final JSONObject jSONObjectBuildDownloadEventControllerJson = TTAdUtils.buildDownloadEventControllerJson(baseAd);
        Activity activityIfNecessary = TTAdUtils.getActivityIfNecessary(context);
        BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
        if (activityIfNecessary != null && !bdpPermissionService.hasPermission(activityIfNecessary, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
            linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
            bdpPermissionService.requestPermissions(activityIfNecessary, linkedHashSet, new PermissionRequestAction() { // from class: com.tt.miniapphost.ad.support.AbsAdDownloadListener.2
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public void onDenied(List<BdpPermissionResult> list) {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public void onGranted() {
                    AdIpcBridge.adDownload(jSONObjectBuildDownloadModelJson, jSONObjectBuildDownloadEventConfigJson, jSONObjectBuildDownloadEventControllerJson, AbsAdDownloadListener.this.new AdIpcListenerWraperToOpenWebURL(baseAd, context));
                }
            }, "bpea-miniapp_AbsAdDownload_permission");
            return;
        }
        AdIpcBridge.adDownload(jSONObjectBuildDownloadModelJson, jSONObjectBuildDownloadEventConfigJson, jSONObjectBuildDownloadEventControllerJson, new AdIpcListenerWraperToOpenWebURL(baseAd, context));
    }

    @Override // com.ss.android.excitingvideo.IDownloadListener
    public void bind(Activity activity, long j, String str, IDownloadStatus iDownloadStatus, BaseAd baseAd) {
        AdIpcBridge.bindAdDownload(TTAdUtils.buildDownloadModelJson(baseAd), baseAd.hashCode(), castAdIpcDownloadListener(iDownloadStatus), this.DEFAULT_IPC_LISTENER);
    }
}
