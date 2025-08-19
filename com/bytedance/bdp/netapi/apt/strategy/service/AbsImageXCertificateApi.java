package com.bytedance.bdp.netapi.apt.strategy.service;

import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqInfoCollect;
import com.bytedance.bdp.appbase.netapi.base.RequestCallback;
import com.bytedance.bdp.netapi.apt.strategy.service.AbsImageXCertificateApi;
import com.bytedance.bdp.netapi.apt.strategy.service.ImageXCertificateApiModel;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AbsImageXCertificateApi extends AbsNetRequester {
    public final void requestImageXCertificateApi(final RequestCallback<ImageXCertificateApiModel> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("imageXCertificateApi");
        stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Ie2
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<ImageXCertificateApiModel> netResult;
                try {
                    this.a.stageStartUp(reqInfoCollect, "https://ma.zijieapi.com", "/microapp/security/get_upload_auth");
                    HashMap map = new HashMap();
                    Uri.Builder builderPath = Uri.parse("https://ma.zijieapi.com").buildUpon().path("/microapp/security/get_upload_auth");
                    for (Map.Entry entry : map.entrySet()) {
                        builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    BdpRequest bdpRequest = new BdpRequest();
                    bdpRequest.setUrl(builderPath.build().toString());
                    bdpRequest.setMethod("POST");
                    AbsImageXCertificateApi absImageXCertificateApi = this.a;
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    absImageXCertificateApi.getClass();
                    this.a.stageRequest(reqInfoCollect, map, bdpRequest);
                    BdpResponse bdpResponseDoRequest = this.a.doRequest("imageXCertificateApi", bdpRequest);
                    this.a.stageResponse(reqInfoCollect, bdpResponseDoRequest);
                    if (bdpResponseDoRequest.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponseDoRequest.getStringBody());
                        ImageXCertificateApiModel data = C475080IdL.LIZ(jSONObject);
                        AbsImageXCertificateApi absImageXCertificateApi2 = this.a;
                        Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                        Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                        absImageXCertificateApi2.getClass();
                        Intrinsics.checkNotNullParameter(data, "data");
                        ErrorCode errorCode = DefLocalErrorCode.success;
                        netResult = new NetResult<>(data, jSONObject, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                    } else {
                        AbsImageXCertificateApi absImageXCertificateApi3 = this.a;
                        int code = bdpResponseDoRequest.getCode();
                        String message = bdpResponseDoRequest.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), absImageXCertificateApi3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                    }
                } finally {
                    try {
                        this.a.stageFinish(reqInfoCollect, netResult, "");
                        callback.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                this.a.stageFinish(reqInfoCollect, netResult, "");
                callback.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = buildTask("imageXCertificateApi");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }
}
