package com.bytedance.minigame.merge.cpapi.impl.handler.pay;

import X.C0IZ9;
import X.C473260IaP;
import X.C482310Ip0;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestLynxPaymentApiHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RequestLynxPaymentApiHandler extends AbsRequestLynxPaymentApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestLynxPaymentApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRequestLynxPaymentApiHandler
    public void handleApi(AbsRequestLynxPaymentApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (getContext().getCurrentActivity() == null) {
            callbackData(buildInternalError("unable to get current activity"));
        }
        BdpAwemeService bdpAwemeService = (BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class);
        Activity currentActivity = getContext().getCurrentActivity();
        JSONObject jSONObject = paramParser.sdk_info;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        Integer num = paramParser.service;
        Intrinsics.checkNotNullExpressionValue(num, "paramParser.service");
        bdpAwemeService.requestLynxPayment(currentActivity, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, num.intValue(), paramParser.subway, paramParser.ext, paramParser.referer, new RequestLynxPaymentCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.pay.RequestLynxPaymentApiHandler.handleApi.1
            @Override // com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback
            public JSONObject getMiniGameEventCommonParams() {
                return BdpAppEventHelper.getCommonParamsJSON(RequestLynxPaymentApiHandler.this.getContext().getAppInfo());
            }

            @Override // com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback
            public void payWidthType(String str) {
                BdpAppContext context = RequestLynxPaymentApiHandler.this.getContext();
                int i = C482310Ip0.LIZIZ;
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_request_wallet_cashier", context, null, null);
                c473260IaPLIZ.LIZ.kv("type", str);
                c473260IaPLIZ.LIZ();
            }

            @Override // com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback
            public void onFailed(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C482310Ip0.LJJJJZI(i, msg, RequestLynxPaymentApiHandler.this.getContext());
                RequestLynxPaymentApiHandler requestLynxPaymentApiHandler = RequestLynxPaymentApiHandler.this;
                requestLynxPaymentApiHandler.callbackData(requestLynxPaymentApiHandler.buildFeatureNotSupport());
                BdpLogger.e(RequestLynxPaymentApiHandler.this.getApiName(), "feature is not supported in app");
            }

            @Override // com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback
            public void onSuccess(int i, String str) {
                String str2;
                BdpAppContext context = RequestLynxPaymentApiHandler.this.getContext();
                if (str == null) {
                    str2 = "unknown";
                } else {
                    str2 = str;
                }
                C482310Ip0.LJJJJZI(i, str2, context);
                RequestLynxPaymentApiHandler requestLynxPaymentApiHandler = RequestLynxPaymentApiHandler.this;
                AbsRequestLynxPaymentApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsRequestLynxPaymentApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.code(Integer.valueOf(i));
                callbackParamBuilderCreate.msg(str);
                requestLynxPaymentApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }
}
