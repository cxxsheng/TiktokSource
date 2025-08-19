package com.ss.android.ugc.aweme.miniapp.ad;

import android.app.Application;
import android.os.Bundle;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHolder;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdHostIpcProviderImpl implements AdHostIpcProvider {
    public static final Companion LIZ = new Companion(0);

    /* loaded from: classes30.dex */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void unsubscribeLiveMessage(long j) {
        MiniAppLiveMessageManagerHolder.INSTANCE.unsubscribeLiveMessage(j);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void initPangleSdk(final IpcBaseCallback<Bundle> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        MiniAppPangleSdkUtil miniAppPangleSdkUtil = MiniAppPangleSdkUtil.LIZ;
        PangolinAdSdkServiceInitCallback pangolinAdSdkServiceInitCallback = new PangolinAdSdkServiceInitCallback() { // from class: com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProviderImpl.initPangleSdk.1
            @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
            public final void onSuccess() {
                callback.onResponse(100, null, null);
            }

            @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
            public final void onFail(int i, String str) {
                IpcBaseCallback<Bundle> ipcBaseCallback = callback;
                Bundle bundle = new Bundle();
                bundle.putInt("code", i);
                bundle.putString("msg", str);
                ipcBaseCallback.onResponse(103, null, bundle);
            }
        };
        miniAppPangleSdkUtil.getClass();
        MiniAppPangleSdkUtil.LIZ(pangolinAdSdkServiceInitCallback);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void onC2SEvent(String eventModel) {
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        IAdTrackerDepend iAdTrackerDepend = (IAdTrackerDepend) BDASdkServiceManager.Companion.getService(IAdTrackerDepend.class, null);
        if (iAdTrackerDepend != null) {
            Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), eventModel, (Class<Object>) AdTrackEventModel.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            iAdTrackerDepend.onC2SEvent((AdTrackEventModel) objFromJson);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void notifyLiveEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        RewardedAdLiveServiceImpl.LIZ.notifyLiveEventInMiniAppProcess(eventName, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void onEventV3(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            iAdEventDepend.onEventV3(eventName, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void addLiveMessageMethod(long j, String messageMethod, int i) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        MiniAppLiveMessageManagerHolder.INSTANCE.addLiveMessageMethod(j, messageMethod, i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void removeLiveMessageMethod(long j, String messageMethod, int i) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        MiniAppLiveMessageManagerHolder.INSTANCE.removeLiveMessageMethod(j, messageMethod, i);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void handleLiveJsBridge(String methodName, JSONObject jSONObject, final IpcBaseCallback<JSONObject> callback) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RewardedAdLiveServiceImpl.LIZ.handleLiveJsBridgeInMiniAppProcess(methodName, jSONObject, new MiniAppIpcListener<JSONObject>() { // from class: com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProviderImpl.handleLiveJsBridge.1
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener
            public final void onConnectError() {
                callback.onResponse(104, null, null);
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener
            public final void onResponse(JSONObject jSONObject2) {
                callback.onResponse(100, null, jSONObject2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public boolean subscribeLiveMessage(long j, String str, Map<String, String> map, int i, @Callback IpcBaseCallback<JSONObject> callback) {
        Application hostApplication;
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpContextService bdpContextService = (BdpContextService) BdpManager.getInst().getService(BdpContextService.class);
        if (bdpContextService != null) {
            hostApplication = bdpContextService.getHostApplication();
        } else {
            hostApplication = null;
        }
        return MiniAppLiveMessageManagerHolder.INSTANCE.subscribeLiveMessage(hostApplication, j, str, map, i, callback);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider
    public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            iAdEventDepend.onAdEvent(str, str2, j, j2, jSONObject, str3);
        }
    }
}
