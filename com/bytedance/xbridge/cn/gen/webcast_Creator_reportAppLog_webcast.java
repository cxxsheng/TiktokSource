package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class webcast_Creator_reportAppLog_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatelessMethodV2(new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0ZzA
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                return new C921760Zz9().invoke(jSONObject, callContext);
            }
        }, "reportAppLog", contextProviderFactory);
    }
}
