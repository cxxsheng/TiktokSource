package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.mime.StringRequestBody;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSentryReportApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SentryReportApiHandler extends AbsSentryReportApiHandler {
    public final String OPEN_ID_REPORT_KEY;
    public final String TAG;

    private final JSONObject addExtraParamsForSentryReport(JSONObject jSONObject) throws JSONException {
        String openId = ((SandboxAppService) getContext().getService(SandboxAppService.class)).getOpenId();
        if (!TextUtils.isEmpty(openId)) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(this.OPEN_ID_REPORT_KEY, openId);
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SentryReportApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "SentryReportApiHandler";
        this.OPEN_ID_REPORT_KEY = "bdp_openId";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSentryReportApiHandler
    public void handleApi(AbsSentryReportApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpNetHeaders.Builder builder = new BdpNetHeaders.Builder();
        builder.setHeaders(JsonUtils.Companion.safeToJsonObj(paramParser.header));
        BdpNetHeaders bdpNetHeadersBuild = builder.build();
        JSONObject jSONObjectAddExtraParamsForSentryReport = addExtraParamsForSentryReport(paramParser.data);
        if (jSONObjectAddExtraParamsForSentryReport == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAddExtraParamsForSentryReport)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        StringRequestBody stringRequestBody = new StringRequestBody(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        BdpAppContext context = getContext();
        String str = paramParser.url;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
        BdpNetRequest.Builder builder2 = new BdpNetRequest.Builder(context, str, BdpFromSource.sentry);
        builder2.requestLibType(BdpRequestType.HOST);
        builder2.setHeaders(bdpNetHeadersBuild);
        String str2 = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.method");
        builder2.method(str2, stringRequestBody);
        BdpNetRequest bdpNetRequestBuild = builder2.build();
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sentry report url: ");
        sb.append(paramParser.url);
        sb.append(" data: ");
        sb.append(paramParser.data);
        BdpLogger.i(str3, StringBuilderCache.release(sb));
        BdpNetworkManager.Companion.with(getContext().getApplicationContext()).queueRequest(bdpNetRequestBuild, new BdpRequestCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.SentryReportApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onCancel(int i, BdpNetRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onStart(int i) {
            }

            @Override // com.bytedance.bdp.appbase.network.request.BdpRequestCallback
            public void onFinish(int i, BdpNetRequest request, BdpNetResponse response) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                if (DebugUtil.DEBUG) {
                    BdpLogger.d(SentryReportApiHandler.this.TAG, request, response);
                }
                SentryReportApiHandler.this.callbackOk();
            }
        });
    }
}
