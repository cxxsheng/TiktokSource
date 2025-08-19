package com.bytedance.bdp.app.interactgame.biz.pay;

import X.C471910IVu;
import X.C487950Iy6;
import X.C487970Iy8;
import X.C487980Iy9;
import X.C488020IyD;
import X.InterfaceC487990IyA;
import android.net.Uri;
import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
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
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PayDiamondsServiceImpl extends PayDiamondsService {
    public static final C488020IyD Companion = new Object() { // from class: X.0IyD
    };
    public volatile String a;
    public InterfaceC487990IyA callback;
    public volatile boolean paymentInProgress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayDiamondsServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = "";
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsService
    public void onPayResult(int i, int i2) {
        int i3 = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on pay result, pay code=");
        sb.append(i);
        sb.append(", errorCode=");
        sb.append(i2);
        BdpLogger.i("PayGameDiamonds-Service", StringBuilderCache.release(sb));
        this.paymentInProgress = false;
        if (i2 == 0) {
            if (i == 2) {
                InterfaceC487990IyA interfaceC487990IyA = this.callback;
                if (interfaceC487990IyA == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callback");
                    interfaceC487990IyA = null;
                }
                interfaceC487990IyA.onSuccess(i, this.a);
            } else {
                InterfaceC487990IyA interfaceC487990IyA2 = this.callback;
                if (interfaceC487990IyA2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callback");
                    interfaceC487990IyA2 = null;
                }
                interfaceC487990IyA2.onFail(4);
            }
        } else {
            InterfaceC487990IyA interfaceC487990IyA3 = this.callback;
            if (interfaceC487990IyA3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                interfaceC487990IyA3 = null;
            }
            interfaceC487990IyA3.onFail(i2);
        }
        BdpAppContext appContext = getAppContext();
        if (i2 == 0) {
            i3 = 0;
        } else {
            i = -1;
        }
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_interact_pay_result", appContext, null, null);
        builder.kv("errorCode", Integer.valueOf(i3));
        builder.kv("payCode", Integer.valueOf(i));
        builder.flush();
    }

    public final void openCashier(String str, String str2) {
        if (str.length() == 0) {
            BdpLogger.i("PayGameDiamonds-Service", "schema is empty");
            C471910IVu.LIZ(getAppContext(), 2);
            this.paymentInProgress = false;
            InterfaceC487990IyA interfaceC487990IyA = this.callback;
            if (interfaceC487990IyA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                interfaceC487990IyA = null;
            }
            interfaceC487990IyA.onFail(3);
            return;
        }
        this.a = str2;
        C471910IVu.LIZ(getAppContext(), 0);
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        chainCreate.map(new ALambdaS230S1100000_11(this, str, 0)).start();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Iy5] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0IyG] */
    public final void requestPayCheck(String str, String str2, final String str3, String str4, String str5) {
        final C487970Iy8 c487970Iy8 = new C487970Iy8(new C487950Iy6(str, str2, str3, str4, str5));
        final ?? r4 = new Object() { // from class: X.0IyG
        };
        final ?? r3 = new RequestCallback<C487980Iy9>() { // from class: X.0Iy5
            @Override // com.bytedance.bdp.appbase.netapi.base.RequestCallback
            public final void onResult(NetResult<C487980Iy9> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C487980Iy9 c487980Iy9 = result.data;
                InterfaceC487990IyA interfaceC487990IyA = null;
                if (c487980Iy9 != null) {
                    Intrinsics.checkNotNull(c487980Iy9);
                    JSONObject jSONObject = c487980Iy9.LIZ;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    C487960Iy7 c487960Iy7 = new C487960Iy7(jSONObject);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request pay check success, info=");
                    sb.append(c487960Iy7);
                    BdpLogger.i("PayGameDiamonds-Service", StringBuilderCache.release(sb));
                    if (c487960Iy7.LIZIZ == 1) {
                        BdpLogger.i("PayGameDiamonds-Service", "pay check passed");
                        PayDiamondsServiceImpl payDiamondsServiceImpl = this.LIZ;
                        String str6 = c487960Iy7.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(str6, "info.schema");
                        payDiamondsServiceImpl.openCashier(str6, str3);
                        return;
                    }
                    C471910IVu.LIZ(this.LIZ.getAppContext(), 1);
                    BdpLogger.i("PayGameDiamonds-Service", "pay check failed");
                    this.LIZ.paymentInProgress = false;
                    InterfaceC487990IyA interfaceC487990IyA2 = this.LIZ.callback;
                    if (interfaceC487990IyA2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("callback");
                    } else {
                        interfaceC487990IyA = interfaceC487990IyA2;
                    }
                    interfaceC487990IyA.onFail(2);
                    return;
                }
                ErrorInfo errorInfo = result.errInfo;
                BdpLogger.i("PayGameDiamonds-Service", "request pay check fail", ", errCode=", Integer.valueOf(result.errInfo.errCode), ", msg=", errorInfo.msg, ", tr=", errorInfo.tr);
                C471910IVu.LIZ(this.LIZ.getAppContext(), 5);
                this.LIZ.paymentInProgress = false;
                InterfaceC487990IyA interfaceC487990IyA3 = this.LIZ.callback;
                if (interfaceC487990IyA3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callback");
                } else {
                    interfaceC487990IyA = interfaceC487990IyA3;
                }
                interfaceC487990IyA.onFail(2);
            }
        };
        final ReqInfoCollect reqInfoCollect = new ReqInfoCollect("payCheck");
        c487970Iy8.stageCreate(reqInfoCollect);
        Runnable runnable = new Runnable() { // from class: X.0Iy4
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                NetResult<C487980Iy9> netResult;
                HashMap map;
                String str6;
                JSONObject jSONObject;
                try {
                    getClass();
                    getHostUrl("payCheck");
                    getClass();
                    stageStartUp(reqInfoCollect, "https://webcast-open.amemv.com", "/webcast/openapi/business/order/pay_check/");
                    getClass();
                    map = new HashMap();
                    str6 = ((C487970Iy8) c487970Iy8).LIZ.LIZ;
                } finally {
                    try {
                        stageFinish(reqInfoCollect, netResult, "");
                        r3.onResult(netResult);
                    } catch (Throwable th) {
                    }
                }
                if (str6.length() == 0) {
                    throw new ReqParamError("app_id is empty!");
                }
                map.put(Constants.APP_ID, str6);
                String str7 = ((C487970Iy8) c487970Iy8).LIZ.LIZIZ;
                if (str7.length() == 0) {
                    throw new ReqParamError("room_id is empty!");
                }
                map.put("room_id", str7);
                String str8 = ((C487970Iy8) c487970Iy8).LIZ.LIZJ;
                if (str8.length() == 0) {
                    throw new ReqParamError("order_id is empty!");
                }
                map.put("order_id", str8);
                String str9 = ((C487970Iy8) c487970Iy8).LIZ.LIZLLL;
                if (str9.length() == 0) {
                    throw new ReqParamError("diamonds is empty!");
                }
                map.put("diamonds", str9);
                String str10 = ((C487970Iy8) c487970Iy8).LIZ.LJ;
                if (str10 != null) {
                    map.put("tags_extra", str10);
                }
                Uri.Builder builderPath = Uri.parse("https://webcast-open.amemv.com").buildUpon().path("/webcast/openapi/business/order/pay_check/");
                for (Map.Entry entry : map.entrySet()) {
                    builderPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                BdpRequest bdpRequest = new BdpRequest();
                bdpRequest.setUrl(builderPath.build().toString());
                bdpRequest.setMethod("GET");
                bdpRequest.setNeedAddCommonParam(true);
                getClass();
                bdpRequest.setConnectTimeOut(6000L);
                bdpRequest.setWriteTimeOut(6000L);
                bdpRequest.setReadTimeOut(6000L);
                AbstractC488000IyB abstractC488000IyB = c487970Iy8;
                Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                abstractC488000IyB.getClass();
                stageRequest(reqInfoCollect, map, bdpRequest);
                BdpResponse bdpResponseDoRequest = doRequest("payCheck", bdpRequest);
                stageResponse(reqInfoCollect, bdpResponseDoRequest);
                if (bdpResponseDoRequest.isSuccessful()) {
                    JSONObject jSONObject2 = new JSONObject(bdpResponseDoRequest.getStringBody());
                    C487980Iy9 c487980Iy9 = new C487980Iy9(jSONObject2);
                    if (jSONObject2.has("data")) {
                        jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
                    } else {
                        jSONObject = null;
                    }
                    c487980Iy9.LIZ = jSONObject;
                    AbstractC488000IyB abstractC488000IyB2 = c487970Iy8;
                    Intrinsics.checkNotNullExpressionValue(bdpResponseDoRequest.getHeaders(), "response.headers");
                    Intrinsics.checkNotNullExpressionValue(bdpRequest.getHeaders(), "request.headers");
                    abstractC488000IyB2.getClass();
                    ErrorCode errorCode = DefLocalErrorCode.success;
                    netResult = new NetResult<>(c487980Iy9, jSONObject2, bdpResponseDoRequest.getHeaders(), new ErrorInfo(errorCode.code, errorCode.msg));
                } else {
                    AbstractC488000IyB abstractC488000IyB3 = c487970Iy8;
                    int code = bdpResponseDoRequest.getCode();
                    String message = bdpResponseDoRequest.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    netResult = new NetResult<>(null, null, bdpResponseDoRequest.getHeaders(), abstractC488000IyB3.createNetErrorInfo(code, message, bdpResponseDoRequest.getThrowable()));
                }
                stageFinish(reqInfoCollect, netResult, "");
                r3.onResult(netResult);
            }
        };
        BdpTask.Builder builderBuildTask = c487970Iy8.buildTask("payCheck");
        if (builderBuildTask == null) {
            builderBuildTask = new BdpTask.Builder();
        }
        builderBuildTask.onIO();
        builderBuildTask.runnable(runnable);
        builderBuildTask.start();
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsService
    public void startPay(final String roomId, final String orderId, final String diamonds, final String tags, InterfaceC487990IyA cb) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(diamonds, "diamonds");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (this.paymentInProgress && SettingsDAO.getInt(getAppContext().getApplicationContext(), 0, Settings.BDP_CHECK_PAY_IN_PROGRESS, Settings.BdpCheckPayInProgress.ENABLED) == 1) {
            BdpLogger.i("PayGameDiamonds-Service", "payment in progress");
            cb.onFail(1);
            return;
        }
        this.callback = cb;
        this.paymentInProgress = true;
        final String appId = getAppContext().getAppInfo().getAppId();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        chainCreate.map(new Function2<Flow, Object, Unit>() { // from class: com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsServiceImpl.startPay.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                BdpLogger.i("PayGameDiamonds-Service", "request pay check");
                PayDiamondsServiceImpl payDiamondsServiceImpl = PayDiamondsServiceImpl.this;
                String str = appId;
                if (str == null) {
                    str = "";
                }
                payDiamondsServiceImpl.requestPayCheck(str, roomId, orderId, diamonds, tags);
                return Unit.INSTANCE;
            }
        }).start();
    }
}
