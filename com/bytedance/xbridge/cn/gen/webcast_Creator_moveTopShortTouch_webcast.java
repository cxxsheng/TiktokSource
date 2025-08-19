package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class webcast_Creator_moveTopShortTouch_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatelessMethodV2(new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0mwv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JSONObject jSONObject, CallContext callContext) {
                JSONObject jsonObject = jSONObject;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(callContext, "callContext");
                RxBus.LIZJ().LIZ(new C1420170mx2(2, jsonObject.optInt("type"), null));
                return null;
            }
        }, "moveTopShortTouch", contextProviderFactory);
    }
}
