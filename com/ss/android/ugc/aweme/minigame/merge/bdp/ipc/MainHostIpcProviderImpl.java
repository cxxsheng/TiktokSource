package com.ss.android.ugc.aweme.minigame.merge.bdp.ipc;

import X.C1809900x5d;
import android.app.Application;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.ILiveStreamEndListener;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameEProjectDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameRouterDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MainHostIpcProviderImpl implements MainHostIpcProvider {
    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void cancelCutsame() {
        IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.cancelCutSame();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void onCloseMicroApp() {
        if (MiniGameServiceProxy.inst().getMicroAppLifeCycleListener() != null) {
            MiniGameServiceProxy.inst().getMicroAppLifeCycleListener().closeMicroApp();
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void downloadPlugin(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
            baseLibDepend.downloadPlugin(hostApplication, pluginName);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void handleAppbrandDisablePage(String actionData) {
        Intrinsics.checkNotNullParameter(actionData, "actionData");
        IMiniGameRouterDepend routerDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            routerDepend.handleAppbrandDisablePage(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), actionData);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void liveMiniAppChooseDialog(Map<String, String> liveParams) {
        Intrinsics.checkNotNullParameter(liveParams, "liveParams");
        Map<String, String> liveRoomInfo = MiniGameService.inst().getBaseLibDepend().getLiveRoomInfo();
        if (liveRoomInfo != null) {
            String str = liveRoomInfo.get("room_id");
            String str2 = liveRoomInfo.get("anchor_id");
            String str3 = liveParams.get(Constants.APP_ID);
            HashMap map = new HashMap();
            String str4 = liveParams.get("eventName");
            if (Intrinsics.areEqual(str4, "onShow")) {
                map.put("_param_live_platform", "live");
                map.put("anchor_id", str2);
                map.put("room_id", str);
                map.put("mp_id", str3);
                MiniGameService.inst().getMonitorDepend().onEventV3("livesdk_share_mp_agreement_popup_show", map);
                return;
            }
            if (Intrinsics.areEqual(str4, "onConfirm")) {
                map.put("_param_live_platform", "live");
                map.put("anchor_id", str2);
                map.put("room_id", str);
                map.put("mp_id", str3);
                map.put("click_result", "confirm");
                MiniGameService.inst().getMonitorDepend().onEventV3("livesdk_share_mp_agreement_popup_click", map);
                return;
            }
            if (!Intrinsics.areEqual(str4, "onCancel")) {
                return;
            }
            map.put("_param_live_platform", "live");
            map.put("anchor_id", str2);
            map.put("room_id", str);
            map.put("mp_id", str3);
            map.put("click_result", "cancel");
            MiniGameService.inst().getMonitorDepend().onEventV3("livesdk_share_mp_agreement_popup_click", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void noticeVenusUpdateInfo(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    jSONObject.put("type", "venus_on_destroy");
                }
            } else {
                jSONObject.put("type", "venus_on_resume");
            }
        } else {
            jSONObject.put("type", "venus_on_create");
        }
        IMiniGameEProjectDepend eProjectDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getEProjectDepend();
        if (eProjectDepend != null) {
            eProjectDepend.noticeVenusUpdateInfo(i, jSONObject);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0vjA] */
    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void liveWindowAction(String action, @Callback final IpcBaseCallback<String> ipcCallback) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(ipcCallback, "ipcCallback");
        switch (action.hashCode()) {
            case -1541913311:
                if (action.equals("resume_live_stream")) {
                    MiniGameService.inst().getBaseLibDepend().resumeLiveStream();
                    ipcCallback.onResponse(100, null, "");
                    break;
                }
                break;
            case 23018858:
                if (action.equals("pause_live_stream")) {
                    MiniGameService.inst().getBaseLibDepend().pauseLiveStream();
                    ipcCallback.onResponse(100, null, "");
                    break;
                }
                break;
            case 782245952:
                if (action.equals("register_live_stream_end_listener")) {
                    C1809900x5d.LIZIZ = new ILiveStreamEndListener() { // from class: X.0vjA
                        @Override // com.ss.android.ugc.aweme.miniapp_api.listener.ILiveStreamEndListener
                        public final void onFinish() {
                            ipcCallback.onResponse(100, null, "");
                        }
                    };
                    MiniGameService.inst().getBaseLibDepend().registerLiveStreamEndListener(C1809900x5d.LIZIZ);
                    C1809900x5d.LIZ = true;
                    break;
                }
                break;
            case 1935018183:
                if (action.equals("unregister_live_stream_end_listener")) {
                    MiniGameService.inst().getBaseLibDepend().unregisterLiveStreamEndListener();
                    ipcCallback.onResponse(100, null, "");
                    C1809900x5d.LIZ = false;
                    break;
                }
                break;
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame.merge.bdp.ipc.MainHostIpcProvider
    public void onV1AdEvent(String category, String tag, String label, long j, long j2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        IMonitorDepend monitorDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getMonitorDepend();
        if (monitorDepend != null) {
            monitorDepend.mobClick(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication(), category, tag, label, j, j2, jSONObject);
        }
    }
}
