package com.minigame.merge.miniapp.business.cloudgame;

import X.C0JLD;
import X.C19865212hD;
import X.C489900J2z;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CloudMiniGameApiServiceImpl extends CloudMiniGameApiService {
    public static final C0JLD Companion = new Object() { // from class: X.0JLD
    };
    public final Map<String, String> a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudMiniGameApiServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 365));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService
    public void invokeApi(String apiName, String invokeId, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(invokeId, "invokeId");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(apiName, invokeId, null, params, false);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService
    public void invokeOnOffApi(String apiName, String invokeId, String callbackId) throws JSONException {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(invokeId, "invokeId");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        LIZ(apiName, invokeId, callbackId, null, true);
    }

    public final void LIZ(String str, String str2, String str3, JSONObject jSONObject, boolean z) throws JSONException {
        this.a.put(str2, str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("apiName", str);
        jSONObject2.put("paramsType", "object");
        jSONObject2.put("invokeId", str2);
        jSONObject2.put("instanceId", (Object) null);
        jSONObject2.put("callbackId", str3);
        jSONObject2.put("params", jSONObject);
        jSONObject2.put("isSync", z);
        ((JsRuntimeService) this.b.getValue()).sendMsgToJsCore("onCloudGameInvokeApi", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameApiService
    public void callbackResult(String apiName, String str, String str2, String invokeId, String resultType, JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObjectLIZJ;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(invokeId, "invokeId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        if (jSONArray != null) {
            jSONObjectLIZJ = C19865212hD.LJI(apiName, new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("callbackParams", jSONArray), TuplesKt.to("listenerId", str2))));
        } else if (jSONObject != null) {
            jSONObjectLIZJ = C19865212hD.LIZJ(apiName, invokeId, MapsKt__MapsKt.emptyMap());
            jSONObjectLIZJ.put("data", jSONObject);
        } else if (jSONObject2 != null) {
            jSONObjectLIZJ = C19865212hD.LIZJ(apiName, invokeId, MapsKt__MapsKt.emptyMap());
            jSONObjectLIZJ.put("code", jSONObject2.optInt("errNo"));
            jSONObjectLIZJ.put("failMsg", jSONObject2.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG));
            jSONObjectLIZJ.put("data", jSONObject2);
        } else if (TextUtils.equals("success", resultType)) {
            jSONObjectLIZJ = C19865212hD.LIZJ(apiName, invokeId, MapsKt__MapsKt.emptyMap());
        } else {
            jSONObjectLIZJ = C19865212hD.LIZJ(apiName, invokeId, MapsKt__MapsKt.emptyMap());
            jSONObjectLIZJ.put("code", 10401);
            jSONObjectLIZJ.put("failMsg", "callback failed.");
        }
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "callbackJson.toString()");
        iBatManMangerLIZ.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
