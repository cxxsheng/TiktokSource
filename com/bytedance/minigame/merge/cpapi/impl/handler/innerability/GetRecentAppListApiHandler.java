package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.history.BdpGetAppHistoryCallback;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRecentAppListApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.entity.AppLaunchInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class GetRecentAppListApiHandler extends AbsGetRecentAppListApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        ((BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class)).getRecentAppList(getContext(), new BdpGetAppHistoryCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetRecentAppListApiHandler.1
            @Override // com.bytedance.minigame.merge.appbase.history.BdpGetAppHistoryCallback
            public void result(List<AppLaunchInfo> list, boolean z) throws JSONException {
                GetRecentAppListApiHandler.this.dealDataList(list);
            }
        });
    }

    public void dealDataList(List<AppLaunchInfo> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (AppLaunchInfo appLaunchInfo : list) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(Constants.APP_ID, appLaunchInfo.appId);
                        jSONObject2.put("icon", appLaunchInfo.icon);
                        jSONObject2.put("min_jssdk", appLaunchInfo.minJssdk);
                        jSONObject2.put("name", appLaunchInfo.appName);
                        jSONObject2.put("orientation", appLaunchInfo.orientation);
                        jSONObject2.put("schema", appLaunchInfo.schema);
                        jSONObject2.put("state", appLaunchInfo.state);
                        jSONObject2.put("summary", appLaunchInfo.summary);
                        jSONObject2.put("ttid", appLaunchInfo.ttid);
                        jSONObject2.put("type", appLaunchInfo.type);
                        jSONArray.put(jSONObject2);
                    }
                    jSONObject.put("apps", jSONArray);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.inn3.get119", "deadli", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e(getApiName(), e);
                callbackNativeException(e);
                return;
            }
        }
        AbsGetRecentAppListApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetRecentAppListApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.data(jSONObject);
        callbackOk(callbackParamBuilderCreate.build());
    }

    public GetRecentAppListApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }
}
