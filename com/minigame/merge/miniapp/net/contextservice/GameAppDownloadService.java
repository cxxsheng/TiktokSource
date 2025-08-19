package com.minigame.merge.miniapp.net.contextservice;

import X.C476510Ife;
import X.C476520Iff;
import X.C490350J4s;
import X.C490380J4v;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameAppDownloadService extends ContextService<BdpAppContext> {
    public final C476510Ife a;
    public C490350J4s downloadUrlResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ife] */
    public GameAppDownloadService(final BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new C476520Iff() { // from class: X.0Ife
            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public final String getHostSessionParam() throws ReqParamError {
                String str = ((UserInfoManager) this.LIZIZ.getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
                if (str != null && str.length() > 0) {
                    return str;
                }
                throw new ReqParamError("host session is empty");
            }

            {
                super(this.LIZIZ);
            }
        };
    }

    public final void openDownloadAppPage(Function1<? super DataFetchResult<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        checkDownloadEnable(new ALambdaS484S0200000_11((Function1) callback, (Function1<? super DataFetchResult<String>, Unit>) this, (GameAppDownloadService) 13));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0J4t] */
    public final void checkDownloadEnable(final Function1<? super BaseOperateResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C476510Ife c476510Ife = this.a;
        final ?? r3 = new RequestCallback<C490380J4v>() { // from class: X.0J4t
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C490380J4v> result) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(result, "result");
                ErrorInfo errorInfo = result.errInfo;
                Integer num = errorInfo.netCode;
                if (num != null) {
                    callback.invoke(BaseOperateResult.Companion.createRequestFailError(Integer.valueOf(num.intValue()), "network error"));
                    return;
                }
                if (errorInfo.isServerErrCode) {
                    callback.invoke(BaseOperateResult.Companion.createPlatformServerError(Integer.valueOf(errorInfo.errCode), result.errInfo.serverMsg));
                    return;
                }
                C490380J4v c490380J4v = result.data;
                String strLIZJ = null;
                if (c490380J4v == null) {
                    callback.invoke(BaseOperateResult.Companion.createPlatformServerError(null, "server data is null"));
                    return;
                }
                this.downloadUrlResponse = new C490350J4s(c490380J4v.LIZ, c490380J4v.LIZJ, c490380J4v.LIZIZ, c490380J4v.LIZLLL);
                C490350J4s c490350J4s = this.downloadUrlResponse;
                if (c490350J4s != null) {
                    strLIZ = c490350J4s.LIZ();
                } else {
                    strLIZ = null;
                }
                if (TextUtils.isEmpty(strLIZ)) {
                    callback.invoke(BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_CUSTOM, "no game app package exist"));
                    return;
                }
                C490350J4s c490350J4s2 = this.downloadUrlResponse;
                if (c490350J4s2 != null) {
                    strLIZJ = c490350J4s2.LIZJ();
                }
                if (TextUtils.isEmpty(strLIZJ)) {
                    callback.invoke(BaseOperateResult.Companion.createSpecifyCommonError(ResultType.ERROR_CUSTOM, "no game app package exist"));
                } else {
                    callback.invoke(BaseOperateResult.Companion.createOK());
                }
            }
        };
        c476510Ife.getClass();
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("getAppDownloadUrl");
        c476510Ife.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Ifd
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C490380J4v> netResult;
                String gameHostUrl;
                HashMap map;
                try {
                    gameHostUrl = c476510Ife.getGameHostUrl("getAppDownloadUrl");
                    c476510Ife.stageStartUp(reqInfoCollect, gameHostUrl, "/mgplatform/api/downloader/url");
                    map = new HashMap();
                    map.put(Constants.APP_ID, c476510Ife.getAppIdParam());
                    map.put("aid", c476510Ife.getAidParam());
                    map.put("device_id", c476510Ife.getDeviceIdParam());
                    c476510Ife.getClass();
                } finally {
                    try {
                        c476510Ife.stageFinish(reqInfoCollect, netResult, "micro_game");
                        r3.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                if ("Android".length() == 0) {
                    throw new ReqParamError("device_platform is empty!");
                }
                map.put("device_platform", "Android");
                map.put("x-tma-host-sessionid", c476510Ife.getHostSessionParam());
                map.put("os", c476510Ife.getOSTypeParam());
                map.put(Constants.EXTRA_KEY_APP_VERSION, c476510Ife.getHostVersionCodeParam());
                map.put("version_name", c476510Ife.getHostVersionCodeParam());
                map.put("version_code", c476510Ife.getHostVersionCodeParam());
                Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path("/mgplatform/api/downloader/url");
                for (Map.Entry entry : map.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.addHeader("x-tma-host-sessionid", c476510Ife.getHostSessionParam());
                C476520Iff c476520Iff = c476510Ife;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                c476520Iff.getClass();
                c476510Ife.stageRequest(reqInfoCollect, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = c476510Ife.doRequest("getAppDownloadUrl", bdpRequest);
                c476510Ife.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                    int i = jSONObject.getInt("err_no");
                    if (i == 0) {
                        C490380J4v data = C490370J4u.LIZ(jSONObject);
                        C476520Iff c476520Iff2 = c476510Ife;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        c476520Iff2.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), c476510Ife.createErrorInfo(Integer.valueOf(i), jSONObject.optString("err_msg"), null, null));
                    }
                } else {
                    C476520Iff c476520Iff3 = c476510Ife;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c476520Iff3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                c476510Ife.stageFinish(reqInfoCollect, netResult, "micro_game");
                r3.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = c476510Ife.buildTask("getAppDownloadUrl");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(c476510Ife.LIZ);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
