package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCallHostMethodApiHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CallHostMethodApiHandler extends AbsCallHostMethodApiHandler {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger NEXT_ID = new AtomicInteger(1);

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallHostMethodApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCallHostMethodApiHandler
    public void handleApi(final AbsCallHostMethodApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final int andIncrement = NEXT_ID.getAndIncrement();
        String str = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.method");
        JSONObject jSONObject = paramParser.extra;
        final String str2 = "";
        if (jSONObject != null && (strOptString = jSONObject.optString("eventName", "")) != null) {
            str2 = strOptString;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        sb.append(andIncrement);
        sb.append(", method: ");
        sb.append(str);
        sb.append(", params: ");
        Object obj = paramParser.extra;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("CallHostMethodApiHandler", objArr);
        HostMethodCtxService hostMethodCtxService = (HostMethodCtxService) getContext().getService(HostMethodCtxService.class);
        if (!hostMethodCtxService.canInvokeHostMethod(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id: ");
            sb2.append(andIncrement);
            sb2.append(", platform auth deny");
            BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb2));
            callbackPlatformAuthDeny();
            String str3 = paramParser.method;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.method");
            reportLiveOpenApiInvoke(str3, str2, 10101, "platform auth deny");
            return;
        }
        Activity currentActivity = hostMethodCtxService.getCurrentActivity();
        if (currentActivity == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("id: ");
            sb3.append(andIncrement);
            sb3.append(", activity is null");
            BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb3));
            callbackInternalError("activity is null");
            String str4 = paramParser.method;
            Intrinsics.checkNotNullExpressionValue(str4, "paramParser.method");
            reportLiveOpenApiInvoke(str4, str2, 10401, "activity is null");
            return;
        }
        JSONObject jSONObject2 = paramParser.extra;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("__event_id", andIncrement);
        String str5 = paramParser.method;
        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.method");
        hostMethodCtxService.callHostMethodAsync(currentActivity, str5, jSONObject2, new HostMethodResponseListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.host.CallHostMethodApiHandler.handleApi.1
            @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener
            public void onResponse(BdpHostMethodResult bdpHostMethodResult) {
                Pair pair;
                if (bdpHostMethodResult == null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("id: ");
                    sb4.append(andIncrement);
                    sb4.append(", no data");
                    BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb4));
                    CallHostMethodApiHandler callHostMethodApiHandler = this;
                    String str6 = paramParser.method;
                    Intrinsics.checkNotNullExpressionValue(str6, "paramParser.method");
                    callHostMethodApiHandler.reportLiveOpenApiInvoke(str6, str2, 10401, "no data");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("execute duration: ");
                    sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb5));
                    return;
                }
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(bdpHostMethodResult.responseData);
                if (bdpHostMethodResult.status == 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("id: ");
                    sb6.append(andIncrement);
                    sb6.append(", execute success, response: ");
                    sb6.append(sandboxJsonObject);
                    BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb6));
                    this.callbackOk(sandboxJsonObject);
                    CallHostMethodApiHandler callHostMethodApiHandler2 = this;
                    String str7 = paramParser.method;
                    Intrinsics.checkNotNullExpressionValue(str7, "paramParser.method");
                    callHostMethodApiHandler2.reportLiveOpenApiInvoke(str7, str2, 0, null);
                } else {
                    this.callbackMethodError(bdpHostMethodResult.extraInfo, sandboxJsonObject);
                    Object obj2 = sandboxJsonObject.get("data");
                    if (obj2 instanceof JSONObject) {
                        JSONObject jSONObject3 = (JSONObject) obj2;
                        Integer numValueOf = Integer.valueOf(jSONObject3.optInt("errCode", 21100));
                        String strOptString2 = jSONObject3.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG, "unknown error");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "data.optString(\"errMsg\", \"unknown error\")");
                        pair = new Pair(numValueOf, strOptString2);
                    } else {
                        pair = new Pair(21100, "unknown error");
                    }
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    String str8 = (String) pair.getSecond();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("id: ");
                    sb7.append(andIncrement);
                    sb7.append(", execute fail, errorCode: ");
                    sb7.append(iIntValue);
                    sb7.append(", msg: ");
                    sb7.append(str8);
                    BdpLogger.i("CallHostMethodApiHandler", StringBuilderCache.release(sb7));
                    CallHostMethodApiHandler callHostMethodApiHandler3 = this;
                    String str9 = paramParser.method;
                    Intrinsics.checkNotNullExpressionValue(str9, "paramParser.method");
                    callHostMethodApiHandler3.reportLiveOpenApiInvoke(str9, str2, iIntValue, str8);
                }
                BdpLogger.i("CallHostMethodApiHandler", "id: " + andIncrement + ", execute duration: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public final void reportLiveOpenApiInvoke(String str, String str2, int i, String str3) {
        if (Intrinsics.areEqual(str, "live_open_api")) {
            BdpAppContext context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            reportApiInvoke(context, str2, i, str3);
        }
    }

    private final void reportApiInvoke(BdpAppContext bdpAppContext, String str, int i, String str2) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_game_api_invoke", bdpAppContext.getAppInfo());
        builder.kv("method", str);
        builder.kv("error_code", Integer.valueOf(i));
        builder.kv("error_msg", str2);
        builder.build().flush();
    }
}
