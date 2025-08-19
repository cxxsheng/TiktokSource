package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsLiveRoomInfoRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    public abstract <T> T parseData(JSONObject jSONObject);

    public enum ApiMethod {
        GET_ROOM_INFO("get_room_info");

        public final String apiName;

        public final String getApiName() {
            return this.apiName;
        }

        ApiMethod(String str) {
            this.apiName = str;
        }
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() {
        String str = ((UserInfoManager) this.appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsLiveRoomInfoRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final <T> Chain<NetResult<T>> fetchRoomInfo(String roomId) throws ReqParamError {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap map = new HashMap();
        String appId = this.appContext.getAppInfo().getAppId();
        if (appId != null) {
            map.put("mp_id", appId);
            String appId2 = HostAppInfoUtil.getInstance().getAppId();
            if (appId2 != null) {
                map.put("aid", appId2);
                map.put("room_id", roomId);
                return requestRoomInfoApi(map, ApiMethod.GET_ROOM_INFO);
            }
            throw new ReqParamError("aid is empty!");
        }
        throw new ReqParamError("aid is empty!");
    }

    private final <T> Chain<NetResult<T>> requestRoomInfoApi(Map<String, String> map, ApiMethod apiMethod) {
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect(apiMethod.getApiName());
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.onLifecycle(this.appContext);
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask(apiMethod.getApiName());
        if (builderBuildTask != null) {
            chainCreate.runOnTask(builderBuildTask);
        }
        return (Chain<NetResult<T>>) chainCreate.map(new ALambdaS172S0400000_11(this, (AbsLiveRoomInfoRequester) apiMethod, (ApiMethod) reqInfoCollect, (ReqInfoCollect) map, (Map<String, String>) 22));
    }
}
