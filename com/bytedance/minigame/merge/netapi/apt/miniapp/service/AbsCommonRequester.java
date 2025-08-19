package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AbsCommonRequester extends AbsNetRequester {
    public final BdpAppContext appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCommonRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final <T> Chain<NetResult<T>> requestNetApi(final String apiName, final String path, final String method, final Map<String, String> headers, final Map<String, String> queries, final JSONObject bodies, final boolean z, final Function1<? super JSONObject, Integer> errCodeParser, final Function1<? super JSONObject, String> errMsgParser, final Function1<? super JSONObject, ? extends T> dataParser) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(bodies, "bodies");
        Intrinsics.checkNotNullParameter(errCodeParser, "errCodeParser");
        Intrinsics.checkNotNullParameter(errMsgParser, "errMsgParser");
        Intrinsics.checkNotNullParameter(dataParser, "dataParser");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect(apiName);
        stageCreate(reqInfoCollect);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        BdpTask.Builder builderBuildTask = buildTask(apiName);
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
            builderBuildTask.onIO();
        }
        builderBuildTask.lifecycleOnlyDestroy(this.appContext);
        chainCreate.runOnTask(builderBuildTask);
        return (Chain<NetResult<T>>) chainCreate.map(new Function2<Flow, Object, NetResult<T>>() { // from class: com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsCommonRequester.requestNetApi.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Flow flow, Object obj) {
                NetResult<?> netResult;
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                try {
                    String gameHostUrl = AbsCommonRequester.this.getGameHostUrl(apiName);
                    AbsCommonRequester.this.stageStartUp(reqInfoCollect, gameHostUrl, path);
                    Uri.Builder builderPath = Uri.parse(gameHostUrl).buildUpon().path(path);
                    for (Map.Entry<String, String> entry : queries.entrySet()) {
                        builderPath.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod(method);
                    bdpRequest.addHeader("Content-Type", "application/json");
                    Iterator<T> it = headers.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        bdpRequest.addHeader((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    bdpRequest.setData(AbsCommonRequester.this.postJsonToBytes(bodies, bdpRequest));
                    bdpRequest.setNeedAddCommonParam(z);
                    AbsCommonRequester.this.stageRequest(reqInfoCollect, queries, bdpRequest);
                    BdpResponse bdpResponseDoRequest = AbsCommonRequester.this.doRequest(apiName, bdpRequest);
                    AbsCommonRequester.this.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        int iIntValue = errCodeParser.invoke(jSONObject).intValue();
                        if (iIntValue == 0) {
                            T tInvoke = dataParser.invoke(jSONObject);
                            ErrorCode errorCode = DefLocalErrorCode.success;
                            netResult = new NetResult<>(tInvoke, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                        } else {
                            netResult = new NetResult<>(null, jSONObject, bdpResponseDoRequest.getHeaders(), AbsCommonRequester.this.createErrorInfo(Integer.valueOf(iIntValue), errMsgParser.invoke(jSONObject), null, null));
                        }
                    } else {
                        AbsCommonRequester absCommonRequester = AbsCommonRequester.this;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absCommonRequester.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                } finally {
                    try {
                        AbsCommonRequester.this.stageFinish(reqInfoCollect, netResult, "");
                        return netResult;
                    } catch (Throwable th) {
                    }
                }
                AbsCommonRequester.this.stageFinish(reqInfoCollect, netResult, "");
                return netResult;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Chain requestNetApi$default(AbsCommonRequester absCommonRequester, String str, String str2, String str3, Map map, Map map2, JSONObject jSONObject, boolean z, Function1 function1, Function1 function12, Function1 function13, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                map = MapsKt__MapsKt.emptyMap();
            }
            if ((i & 16) != 0) {
                map2 = MapsKt__MapsKt.emptyMap();
            }
            if ((i & 32) != 0) {
                jSONObject = new JSONObject();
            }
            if ((i & 64) != 0) {
                z = false;
            }
            return absCommonRequester.requestNetApi(str, str2, str3, map, map2, jSONObject, z, function1, function12, function13);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestNetApi");
    }
}
