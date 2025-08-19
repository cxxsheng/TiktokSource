package com.bytedance.bdp.cpapi.impl.handler.net;

import X.AbstractC2228731C4u;
import X.C2228661C4n;
import X.C2228741C4v;
import X.RunnableC495040JMt;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateRequestTaskApiHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.ALambdaS119S1300000_47;
import kotlin.jvm.internal.ALambdaS194S1200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreateRequestTaskApiHandler extends AbstractC2228731C4u {
    public final String LIZIZ;
    public int LIZJ;

    public final boolean isInnerRequest() {
        if (!TextUtils.equals(getApiName(), "createInnerRequestTask") && !TextUtils.equals(getApiName(), "createInnerRequestTaskSync")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler, com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler
    public final ApiInvokeResult handleApiInvoke(final ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildNativeException;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        try {
            this.LIZJ = ((IdentifierService) this.LIZ.getService(IdentifierService.class)).getRequestIdentifyId();
            if (apiInvokeInfo.triggerAsyncApiHandle(getApiInfoEntity(), new Runnable() { // from class: X.1C4t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ApiCallbackData apiCallbackDataBuildNativeException2;
                    try {
                        apiCallbackDataBuildNativeException2 = this.a.handleApi(apiInvokeInfo);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.ne.CreateRequestTaskApiHandler$handleApiInvoke$apiCallbackData$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        BdpAppContext context = this.a.LIZ;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        BdpPoolUtils.postEventTask(new RunnableC495040JMt(context, th, apiInvokeInfo.getApiName()));
                        CreateRequestTaskApiHandler createRequestTaskApiHandler = this.a;
                        BdpLogger.logOrThrow(createRequestTaskApiHandler.LIZIZ, "handleApi exception api:", createRequestTaskApiHandler.getApiName(), th);
                        apiCallbackDataBuildNativeException2 = this.a.buildNativeException(th);
                    }
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNativeException2, "try {\n                  …le)\n                    }");
                    if (apiCallbackDataBuildNativeException2.isFail()) {
                        CreateRequestTaskApiHandler createRequestTaskApiHandler2 = this.a;
                        createRequestTaskApiHandler2.onRequestTaskStateFail(apiInvokeInfo, createRequestTaskApiHandler2.LIZJ, apiCallbackDataBuildNativeException2);
                    }
                }
            })) {
                C2228741C4v c2228741C4v = new C2228741C4v();
                c2228741C4v.LIZ.put("requestTaskId", Integer.valueOf(this.LIZJ));
                apiCallbackDataBuildNativeException = buildOkResult(c2228741C4v.LIZ);
            } else {
                apiCallbackDataBuildNativeException = buildInternalError("trigger async fail");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.im.ha.ne.cre54", "hapiinv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpAppContext context = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            BdpPoolUtils.postEventTask(new RunnableC495040JMt(context, th, apiInvokeInfo.getApiName()));
            BdpLogger.logOrThrow(this.LIZIZ, "handleApi exception api:", getApiName(), th);
            apiCallbackDataBuildNativeException = buildNativeException(th);
        }
        return new ApiInvokeResult(true, apiCallbackDataBuildNativeException);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateRequestTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CreateRequestTaskApiHandler";
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x02fd  */
    @Override // X.AbstractC2228731C4u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData LIZ(final X.C2228701C4r r24, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r25) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.cpapi.impl.handler.net.CreateRequestTaskApiHandler.LIZ(X.1C4r, com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData");
    }

    public final void LIZIZ(ApiInvokeInfo apiInvokeInfo, HttpRequestTask httpRequestTask, String str) {
        ((CpRequestService) this.LIZ.getService(CpRequestService.class)).asyncRequest(httpRequestTask).catchCancel(new ALambdaS119S1300000_47(apiInvokeInfo, str, this, httpRequestTask, 1)).map(new ALambdaS194S1200000_47(this, apiInvokeInfo, str, 2)).start();
    }

    public final void onRequestTaskStateFail(ApiInvokeInfo apiInvokeInfo, int i, ApiCallbackData apiCallbackData) {
        String str;
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        if (isInnerRequest()) {
            str = "onInnerRequestTaskStateChange";
        } else {
            str = "onRequestTaskStateChange";
        }
        C2228661C4n c2228661C4n = new C2228661C4n();
        c2228661C4n.LIZ.put("requestTaskId", Integer.valueOf(i));
        c2228661C4n.LIZ.put("state", "fail");
        c2228661C4n.LIZ.put("statusCode", Integer.valueOf(apiCallbackData.getCallbackDataJson().optInt("errNo")));
        c2228661C4n.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, apiCallbackData.getCallbackDataJson().optString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
        c2228661C4n.LIZ.put("errNo", Integer.valueOf(apiCallbackData.getCallbackDataJson().optInt("errNo")));
        c2228661C4n.LIZ.put("errorCode", Integer.valueOf(apiCallbackData.getCallbackDataJson().optInt("errorCode")));
        c2228661C4n.LIZ.put("errorType", apiCallbackData.getCallbackDataJson().optString("errorType"));
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, str, new BdpCpApiInvokeParam(c2228661C4n.LIZ)).build());
    }
}
