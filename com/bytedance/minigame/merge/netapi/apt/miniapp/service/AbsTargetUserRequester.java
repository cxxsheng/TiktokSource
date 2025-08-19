package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsTargetUserRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public String getHostSessionParam() {
        String str = ((UserInfoManager) this.appContext.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsTargetUserRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final NetResult<JSONObject> requestTargetUser(Map<String, String> queries) throws ReqParamError {
        Intrinsics.checkNotNullParameter(queries, "queries");
        ReqInfoCollect reqInfoCollect = new ReqInfoCollect("CheckIfTargetUser");
        stageCreate(reqInfoCollect);
        String gameHostUrl = getGameHostUrl("CheckIfTargetUser");
        stageStartUp(reqInfoCollect, gameHostUrl, "/mgplatform/api/apps/data/check_if_target_user");
        Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/apps/data/check_if_target_user");
        for (Map.Entry<String, String> entry : queries.entrySet()) {
            if (TextUtils.isEmpty(entry.getValue())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append(" is empty");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(entry.getKey());
                sb2.append(" is empty!");
                return new NetResult<>(null, null, null, createNetErrorInfo(-1, strRelease, new ReqParamError(StringBuilderCache.release(sb2))));
            }
            builderPath.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        BdpRequest bdpRequest = new BdpRequest();
        bdpRequest.setUrl(builderPath.build().toString());
        bdpRequest.setMethod("GET");
        String hostSessionParam = getHostSessionParam();
        if (TextUtils.isEmpty(hostSessionParam)) {
            return new NetResult<>(null, null, null, createNetErrorInfo(-1, "session is empty", new ReqParamError("session is empty!")));
        }
        bdpRequest.addHeader("x-tma-host-sessionid", hostSessionParam);
        stageRequest(reqInfoCollect, queries, bdpRequest);
        BdpResponse bdpResponseDoRequest = doRequest("CheckIfTargetUser", bdpRequest);
        stageResponse(reqInfoCollect, bdpResponseDoRequest);
        if (bdpResponseDoRequest.isSuccessful()) {
            JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
            int iOptInt = jSONObject.optInt("err_code", 0);
            if (iOptInt == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                ErrorCode errorCode = DefLocalErrorCode.success;
                return new NetResult<>(jSONObjectOptJSONObject, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
            }
            return new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), createErrorInfo(Integer.valueOf(iOptInt), jSONObject.optString("message", "CheckIfTargetUser error unknown"), null, null));
        }
        int code = bdpResponseDoRequest.getCode();
        String message = bdpResponseDoRequest.getMessage();
        if (message == null) {
            message = "";
        }
        return new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
    }
}
