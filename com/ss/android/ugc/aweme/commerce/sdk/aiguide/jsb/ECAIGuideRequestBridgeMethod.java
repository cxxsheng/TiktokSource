package com.ss.android.ugc.aweme.commerce.sdk.aiguide.jsb;

import X.C19853712fM;
import X.C1FS1;
import X.C967880bBX;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.RequestContext;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.api.IAIGuideAPI;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.util.GsonUtil;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class ECAIGuideRequestBridgeMethod extends ECBaseBridgeMethod {
    public final String a = "ec.ai.guide.request";
    public final Map<String, Call<TypedInput>> b = new LinkedHashMap();

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Lazy lazy = GsonUtil.LIZ;
            C967880bBX c967880bBX = (C967880bBX) ((Gson) GsonUtil.LIZ.getValue()).fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C967880bBX.class);
            if (c967880bBX != null) {
                String strLIZIZ = c967880bBX.LIZIZ();
                if (strLIZIZ != null) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    lowerCase = strLIZIZ.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.areEqual(lowerCase, "post")) {
                    if (c967880bBX.LIZJ() == 1 && StringExtKt.isNotNullOrEmpty(c967880bBX.LIZLLL())) {
                        LIZ(c967880bBX, iReturn);
                        return;
                    } else {
                        iReturn.onFailed(101, "params error, streamLoadType or streamSessionId is null");
                        return;
                    }
                }
                iReturn.onFailed(101, "params error, not support get method");
                return;
            }
            iReturn.onFailed(101, "params error");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aiguide.js.ECAIGuideRequestBridgeMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(101, e.getMessage());
        }
    }

    public final void LIZ(C967880bBX c967880bBX, ECBaseBridgeMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject;
        IAIGuideAPI iAIGuideAPI;
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        String strLIZLLL = c967880bBX.LIZLLL();
        if (strLIZLLL == null) {
            return;
        }
        String strLJ = c967880bBX.LJ();
        if (strLJ == null) {
            iReturn.onFailed(101, "params error, url is null");
            return;
        }
        Object objLIZ = c967880bBX.LIZ();
        Call<TypedInput> callPostStreamBody = null;
        if (objLIZ != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ);
        } else {
            jSONObject = null;
        }
        RequestContext requestContext = new RequestContext();
        Object obj = 15000L;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_llm_shopping_ai_request_timeout_duration", Long.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aiguide.js.ECAIGuideRequestBridgeMethod$Companion", "get28llsho15aireq1tim14dur", "java/lang/Exception", ProfileManager.VERSION);
        }
        requestContext.timeout_read = ((Number) obj).longValue();
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json"), String.valueOf(jSONObject));
        Map<String, Call<TypedInput>> map = this.b;
        IAIGuideAPI.LIZ.getClass();
        if (C19853712fM.LIZIZ == null) {
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin != null && (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://ecom.snssdk.com")) != null && (iRetrofitBuild = iBuilderCreateBuilder.build()) != null) {
                iAIGuideAPI = (IAIGuideAPI) iRetrofitBuild.create(IAIGuideAPI.class);
            } else {
                iAIGuideAPI = null;
            }
            C19853712fM.LIZIZ = iAIGuideAPI;
        }
        IAIGuideAPI iAIGuideAPI2 = C19853712fM.LIZIZ;
        if (iAIGuideAPI2 != null) {
            callPostStreamBody = iAIGuideAPI2.postStreamBody(strLJ, requestBodyCreate, requestContext);
        }
        map.put(strLIZLLL, callPostStreamBody);
        C1FS1.LIZ(new ALambdaS564S0200000_39(this, c967880bBX, 85));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 0);
        jSONObject2.put("msg", "success");
        iReturn.onSuccess(jSONObject2);
    }
}
