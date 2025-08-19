package com.tt.miniapp.lineup;

import X.C476580Ifl;
import X.C476590Ifm;
import X.C476600Ifn;
import android.net.Uri;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LineUpRepository {
    public static final LineUpRepository INSTANCE = new LineUpRepository();

    @JvmStatic
    public static final JSONObject fetch(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        JSONObject mpConfig = MiniAppCloudSync.getMpConfig(appId);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(appId);
            sb.append(" queue config: ");
            sb.append(mpConfig);
            BdpLogger.d("LineUpRepository", StringBuilderCache.release(sb));
        }
        return mpConfig;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.tt.miniapp.lineup.LineUpRepository$report$1$1] */
    @JvmStatic
    public static final void report(BdpAppContext appContext, final String roomId, final String state) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(state, "state");
        final String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        final C476590Ifm c476590Ifm = new C476590Ifm(appId, state);
        if (roomId.length() > 0) {
            c476590Ifm.LIZJ = roomId;
        }
        BdpLogger.d("LineUpRepository", "startReportRequest");
        final C476580Ifl c476580Ifl = new C476580Ifl(appContext);
        final ?? r3 = new RequestCallback<C476600Ifn>() { // from class: com.tt.miniapp.lineup.LineUpRepository$report$1$1
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public void onResult(NetResult<C476600Ifn> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Report(");
                sb.append(appId);
                sb.append(", ");
                sb.append(roomId);
                sb.append(", ");
                sb.append(state);
                sb.append(") -> (");
                sb.append(result.errInfo.errCode);
                sb.append(", ");
                sb.append(result.errInfo.msg);
                sb.append(')');
                BdpLogger.d("LineUpRepository", StringBuilderCache.release(sb));
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("report");
        c476580Ifl.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Ifk
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C476600Ifn> netResult;
                String newHostUrl;
                C476590Ifm c476590Ifm2;
                String str;
                try {
                    newHostUrl = c476580Ifl.getNewHostUrl("report");
                    c476580Ifl.stageStartUp(reqInfoCollect, newHostUrl, "/api/apps/limiter/effect");
                    c476590Ifm2 = c476590Ifm;
                } finally {
                    try {
                        c476580Ifl.stageFinish(reqInfoCollect, netResult, "");
                        r3.onResult(netResult);
                        return;
                    } catch (Throwable th) {
                    }
                }
                if (c476590Ifm2.LIZ.length() == 0) {
                    str = "queryAppid is empty!";
                } else if (c476590Ifm2.LIZIZ.length() == 0) {
                    str = "queryState is empty!";
                } else {
                    HashMap map = new HashMap();
                    map.put(Constants.APP_ID, c476590Ifm.LIZ);
                    String str2 = c476590Ifm.LIZJ;
                    if (str2 != null) {
                        map.put("room_id", str2);
                    }
                    map.put("state", c476590Ifm.LIZIZ);
                    Uri.Builder builderPath = Uri.parse(newHostUrl).buildUpon().path("/api/apps/limiter/effect");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("GET");
                    bdpRequest.setNeedAddCommonParam(true);
                    C476580Ifl c476580Ifl2 = c476580Ifl;
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    c476580Ifl2.getClass();
                    c476580Ifl.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = c476580Ifl.doRequest("report", bdpRequest);
                    c476580Ifl.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        final JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        int i = jSONObject.getInt("code");
                        if (i == 0) {
                            Object obj = new Object(jSONObject) { // from class: X.0Ifn
                                public static final /* synthetic */ int LIZ = 0;

                                {
                                    Intrinsics.checkNotNullParameter(jSONObject, "_rawJson_");
                                }
                            };
                            jSONObject.optString("data", null);
                            C476580Ifl c476580Ifl3 = c476580Ifl;
                            Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                            Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                            c476580Ifl3.getClass();
                            ErrorCode errorCode = DefLocalErrorCode.success;
                            netResult = new NetResult<>(obj, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                        } else {
                            netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), c476580Ifl.createErrorInfo(Integer.valueOf(i), jSONObject.optString("message"), null, null));
                        }
                    } else {
                        C476580Ifl c476580Ifl4 = c476580Ifl;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), c476580Ifl4.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                    c476580Ifl.stageFinish(reqInfoCollect, netResult, "");
                    r3.onResult(netResult);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("API : report request param ");
                sb.append(str);
                throw new ReqParamError(StringBuilderCache.release(sb));
            }
        };
        BdpTask.Builder builderBuildTask = c476580Ifl.buildTask("report");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.lifecycleOnlyDestroy(c476580Ifl.LIZ);
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
