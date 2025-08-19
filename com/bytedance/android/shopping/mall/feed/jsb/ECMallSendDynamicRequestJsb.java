package com.bytedance.android.shopping.mall.feed.jsb;

import X.C0N0A;
import X.C584940Mq9;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.ISendDynamicRequestAbility;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallSendDynamicRequestJsb extends C0N0A {
    public final String d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallSendDynamicRequestJsb(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = "ec.sendDynamicRequest";
    }

    @Override // X.C0N0A
    public final void LJ(IBDXBridgeContext bridgeContext, C584940Mq9 mallJsbContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        ISendDynamicRequestAbility iSendDynamicRequestAbility;
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ECHybridListEngine eCHybridListEngine = mallJsbContext.LIZIZ.LJJIL;
        if (eCHybridListEngine != null && (iSendDynamicRequestAbility = (ISendDynamicRequestAbility) eCHybridListEngine.getAbility(ISendDynamicRequestAbility.class)) != null) {
            String strValueOf = String.valueOf(params.get("apiKey"));
            Object obj = params.get("params");
            Map<String, String> map2 = null;
            if (obj != null && (obj instanceof Map)) {
                map = (Map) obj;
            } else {
                map = null;
            }
            Object obj2 = params.get("headers");
            if (obj2 != null && (obj2 instanceof Map)) {
                map2 = (Map) obj2;
            }
            iSendDynamicRequestAbility.sendDynamicRequest(strValueOf, map, map2, new ALambdaS885S0100000_1(callback, 24));
        }
    }
}
