package com.ss.android.ugc.aweme.miniapp.bdp.ipc;

import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveAnchorShareService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.live.LiveUtil;
import com.ss.android.ugc.aweme.miniapp.utils.GsonUtil;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppPlatformService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppPlatformServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.tt.miniapp.MiniAppNew;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS128S1000000_35;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MainHostIpcProviderImpl implements MainHostIpcProvider {
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void cancelCutsame() {
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.cancelCutSame();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void closeFloatWindow() {
        BdpPool.runOnMain(AFLambdaS339S0000000_41.get$arr$(476));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public String getShareToken() {
        return MiniAppManager.inst().getToken();
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void pauseFeedPlayer() {
        BdpPool.runOnMain(AFLambdaS325S0000000_27.get$arr$(1297));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void pauseFeedPlayerAndCancelPlayTiming() {
        BdpPool.runOnMain(AFLambdaS325S0000000_27.get$arr$(1298));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void resumeFeedPlayer() {
        BdpPool.runOnMain(AFLambdaS325S0000000_27.get$arr$(1299));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void onCloseMicroApp() {
        if (MiniAppServiceProxy.inst().getMicroAppLifeCycleListener() != null) {
            MiniAppServiceProxy.inst().getMicroAppLifeCycleListener().closeMicroApp();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void changeRelateState(boolean z) {
        HotSpotFeedService.LIZ().changeRelateStateByHotSpotHelper(z);
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void handleAppbrandDisablePage(String actionData) {
        Intrinsics.checkNotNullParameter(actionData, "actionData");
        BdpPool.runOnMain(new ALambdaS128S1000000_35(actionData, 0));
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void onMiniAppResume(String str) {
        ILiveAnchorShareService anchorShareService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (anchorShareService = liveService.getAnchorShareService()) != null) {
            anchorShareService.onMiniAppResume(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void onMiniAppStop(String str) {
        ILiveAnchorShareService anchorShareService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (anchorShareService = liveService.getAnchorShareService()) != null) {
            anchorShareService.onMiniAppStop(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public Bundle onLiveAnchorShareMiniApp(Bundle bundle) {
        ILiveAnchorShareService anchorShareService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (anchorShareService = liveService.getAnchorShareService()) != null) {
            return anchorShareService.onShareMiniApp(bundle);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void downloadPlugin(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
            baseLibDepend.downloadPlugin(hostApplication, pluginName);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void liveMiniAppChooseDialog(Map<String, String> liveParams) {
        Intrinsics.checkNotNullParameter(liveParams, "liveParams");
        LiveUtil.LIZ.getClass();
        Map<String, String> liveRoomInfo = MiniAppService.inst().getBaseLibDepend().getLiveRoomInfo();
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
                MiniAppService.inst().getMonitorDepend().onEventV3("livesdk_share_mp_agreement_popup_show", map);
                return;
            }
            if (Intrinsics.areEqual(str4, "onConfirm")) {
                map.put("_param_live_platform", "live");
                map.put("anchor_id", str2);
                map.put("room_id", str);
                map.put("mp_id", str3);
                map.put("click_result", "confirm");
                MiniAppService.inst().getMonitorDepend().onEventV3("livesdk_share_mp_agreement_popup_click", map);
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
            MiniAppService.inst().getMonitorDepend().onEventV3("livesdk_share_mp_agreement_popup_click", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void addMicroAppAnchorV2(String params, final IpcBaseCallback<Boolean> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMiniAppPlatformService iMiniAppPlatformServiceLIZ = MiniAppPlatformServiceImpl.LIZ();
        Object objFromJson = GsonUtil.fromJson(params, MicroAppModel.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        iMiniAppPlatformServiceLIZ.addMicroAppAnchorDirectly((MicroAppModel) objFromJson, new AddMicroAppAnchorCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProviderImpl.addMicroAppAnchorV2.1
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
            public final void onSuccess() {
                IpcBaseCallback<Boolean> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
            public final void onFail(AddMicroAppAnchorCallback.ErrorNo errNo, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(errNo, "errNo");
                IpcBaseCallback<Boolean> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    ipcBaseCallback2.onResponse(100, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Boolean.FALSE);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void joinGroup(JSONObject params, IpcBaseCallback<JSONObject> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("open_id");
        String strOptString2 = params.optString("client_key");
        String strOptString3 = params.optString("group_id");
        boolean zOptBoolean = params.optBoolean("isHalfPage", false);
        IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
        if (iMDepend != null) {
            Intrinsics.checkNotNull(strOptString2);
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString3);
            iMDepend.joinGroup(true, strOptString2, strOptString, strOptString3, zOptBoolean, new ALambdaS998S0100000_11(ipcBaseCallback, (IpcBaseCallback<JSONObject>) 48));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void addMicroAppAnchor(JSONObject params, final IpcBaseCallback<Integer> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMiniAppPlatformService iMiniAppPlatformServiceLIZ = MiniAppPlatformServiceImpl.LIZ();
        MicroAppModel microAppModel = new MicroAppModel();
        microAppModel.setAppId(params.optString("appId"));
        microAppModel.setAppUrl(params.optString("appUrl"));
        microAppModel.setAppTitle(params.optString("appTitle"));
        microAppModel.setDescription(params.optString("desc"));
        microAppModel.setSchema(params.optString("schema"));
        microAppModel.setExtra(params.optString(MiPushMessage.KEY_EXTRA));
        iMiniAppPlatformServiceLIZ.addMicroAppAnchor(microAppModel, new AddMicroAppAnchorCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProviderImpl.addMicroAppAnchor.2
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
            public final void onSuccess() {
                IpcBaseCallback<Integer> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, 0);
                }
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
            public final void onFail(AddMicroAppAnchorCallback.ErrorNo errNo, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(errNo, "errNo");
                IpcBaseCallback<Integer> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    ipcBaseCallback2.onResponse(100, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Integer.valueOf(errNo.getValue()));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void addMicroAppMissionAnchor(JSONObject params, final IpcBaseCallback<Integer> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        IMiniAppPlatformService iMiniAppPlatformServiceLIZ = MiniAppPlatformServiceImpl.LIZ();
        MicroAppModel microAppModel = new MicroAppModel();
        microAppModel.setAppId(params.optString("appId"));
        microAppModel.setAppUrl(params.optString("queryString"));
        microAppModel.setAppTitle(params.optString(MiPushMessage.KEY_TITLE));
        microAppModel.setDescription(params.optString("desc"));
        microAppModel.setSchema(params.optString("schema"));
        microAppModel.setExtra(params.optString(MiPushMessage.KEY_EXTRA));
        iMiniAppPlatformServiceLIZ.addMicroAppAnchorDirectly(microAppModel, new AddMicroAppAnchorCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProviderImpl.addMicroAppMissionAnchor.2
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
            public final void onSuccess() {
                IpcBaseCallback<Integer> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, 0);
                }
                MiniAppNew.Companion.finishAll();
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.AddMicroAppAnchorCallback
            public final void onFail(AddMicroAppAnchorCallback.ErrorNo errNo, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(errNo, "errNo");
                IpcBaseCallback<Integer> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    ipcBaseCallback2.onResponse(100, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Integer.valueOf(errNo.getValue()));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void reportLiveAnchorShareEvent(String eventName, String str, Map<String, String> map) {
        ILiveAnchorShareService anchorShareService;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (anchorShareService = liveService.getAnchorShareService()) != null) {
            anchorShareService.reportEvent(eventName, str, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void sendImGameInvite(JSONObject params, String str, final IpcBaseCallback<Boolean> ipcBaseCallback) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("targetOpenId");
        String strOptString2 = params.optString("clientKey");
        String strOptString3 = params.optString("conversation_id");
        if (strOptString3 == null || strOptString3.length() == 0) {
            Intrinsics.checkNotNull(strOptString);
            Intrinsics.checkNotNull(strOptString2);
            Application application = BdpBaseApp.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json;charset=UTF-8");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("client_key", strOptString2);
            jSONObject.put(Constants.APP_ID, 0);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(strOptString);
            jSONObject.put("open_ids", jSONArray);
            try {
                JSONObject jSONObject2 = new JSONObject(BdpNetworkManager.Companion.with(application).postJson((BdpAppContext) null, "https://aweme.snssdk.com/aweme/v1/open/mlbb_sup/mget_sec_uid", BdpFromSource.empty, jSONObject, map).stringBody());
                if (jSONObject2.optInt("err_no", -1) == 0 && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strOptString)) != null) {
                    int iOptInt = jSONObjectOptJSONObject2.optInt("status_code", -1);
                    String strOptString4 = jSONObjectOptJSONObject2.optString("sec_uid");
                    if (iOptInt == 0 && strOptString4 != null) {
                        if (strOptString4.length() != 0 && strOptString4.length() != 0) {
                            params.put("secUid", strOptString4);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.ip.MainHostIpcProviderImpl", "getSecUid", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (ipcBaseCallback != null) {
                ipcBaseCallback.onResponse(100, null, Boolean.FALSE);
                return;
            }
            return;
        }
        IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
        if (iMDepend != null) {
            iMDepend.sendImGameInvite(params, new IIMDepend.ImSendMessageCallBack() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProviderImpl.sendImGameInvite.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend.ImSendMessageCallBack
                public final void onSendMessage(IIMDepend.IMResponse response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.getCode() == 0) {
                        IpcBaseCallback<Boolean> ipcBaseCallback2 = ipcBaseCallback;
                        if (ipcBaseCallback2 != null) {
                            ipcBaseCallback2.onResponse(100, null, Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    IpcBaseCallback<Boolean> ipcBaseCallback3 = ipcBaseCallback;
                    if (ipcBaseCallback3 == null) {
                        return;
                    }
                    ipcBaseCallback3.onResponse(100, null, Boolean.FALSE);
                }
            }, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void gameVideoHandle(String type, String microAppId, String hashTagName, int i, final IpcBaseCallback<String> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(microAppId, "microAppId");
        Intrinsics.checkNotNullParameter(hashTagName, "hashTagName");
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.gameVideoHandle(type, microAppId, hashTagName, i, new MpResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProviderImpl.gameVideoHandle.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback
                public final void onCallBack(MpCommonEvent mpCommonEvent) {
                    IpcBaseCallback<String> ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        ipcBaseCallback2.onResponse(100, null, mpCommonEvent.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void onV1AdEvent(String category, String tag, String label, long j, long j2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        IMonitorDepend monitorDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend();
        if (monitorDepend != null) {
            monitorDepend.mobClick(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), category, tag, label, j, j2, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider
    public void sendImMessage(int i, String str, String str2, int i2, String str3, Map<String, String> map, final IpcBaseCallback<String> ipcBaseCallback) {
        IIMDepend iMDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getIMDepend();
        if (iMDepend != null) {
            iMDepend.sendImMessage(i, str, str2, i2, str3, (Map<String, String>) null, new IIMDepend.ImSendMessageCallBack() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProviderImpl.sendImMessage.1
                @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend.ImSendMessageCallBack
                public final void onSendMessage(IIMDepend.IMResponse response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.getCode() == 0) {
                        IpcBaseCallback<String> ipcBaseCallback2 = ipcBaseCallback;
                        if (ipcBaseCallback2 != null) {
                            ipcBaseCallback2.onResponse(100, null, "");
                            return;
                        }
                        return;
                    }
                    IpcBaseCallback<String> ipcBaseCallback3 = ipcBaseCallback;
                    if (ipcBaseCallback3 == null) {
                        return;
                    }
                    if (GsonUtil.LIZ == null) {
                        GsonUtil.LIZ = new Gson();
                    }
                    ipcBaseCallback3.onResponse(100, null, GsonProtectorUtils.toJson(GsonUtil.LIZ, response));
                }
            });
        }
    }
}
