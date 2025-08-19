package com.ss.android.ugc.aweme.minigame.merge.ad;

import android.app.Application;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.ss.android.ugc.aweme.miniapp.live.MiniAppLiveMessageManagerHolder;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdHostIpcProviderImpl implements AdHostIpcProvider {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
    public void unsubscribeLiveMessage(long j) {
        MiniAppLiveMessageManagerHolder.INSTANCE.unsubscribeLiveMessage(j);
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
    public void notifyLiveEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        RewardedAdLiveServiceImpl.LIZ.notifyLiveEventInMiniAppProcess(eventName, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
    public void addLiveMessageMethod(long j, String messageMethod, int i) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        MiniAppLiveMessageManagerHolder.INSTANCE.addLiveMessageMethod(j, messageMethod, i);
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
    public void removeLiveMessageMethod(long j, String messageMethod, int i) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        MiniAppLiveMessageManagerHolder.INSTANCE.removeLiveMessageMethod(j, messageMethod, i);
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
    public void handleLiveJsBridge(String methodName, JSONObject jSONObject, final IpcBaseCallback<JSONObject> callback) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RewardedAdLiveServiceImpl.LIZ.handleLiveJsBridgeInMiniAppProcess(methodName, jSONObject, new MiniAppIpcListener<JSONObject>() { // from class: X.0wix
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

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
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

    @Override // com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider
    public void onAdEvent(String str, String str2, long j, long j2, JSONObject jSONObject, String str3) {
        IAdEventDepend iAdEventDepend = (IAdEventDepend) BDASdkServiceManager.Companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            iAdEventDepend.onAdEvent(str, str2, j, j2, jSONObject, str3);
        }
    }
}
