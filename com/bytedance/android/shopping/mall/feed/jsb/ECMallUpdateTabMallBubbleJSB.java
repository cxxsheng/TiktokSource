package com.bytedance.android.shopping.mall.feed.jsb;

import X.C0N0A;
import X.C584940Mq9;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallUpdateTabMallBubbleJSB extends C0N0A {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return "ec.mallUpdateTabMallBubble";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallUpdateTabMallBubbleJSB(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
    }

    @Override // X.C0N0A
    public final void LJ(IBDXBridgeContext bridgeContext, C584940Mq9 mallJsbContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        Boolean bool;
        boolean zBooleanValue;
        String str;
        String str2;
        int iIntValue;
        int iIntValue2;
        Integer num;
        Integer num2;
        Integer num3;
        String str3;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("needShow");
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        int iIntValue3 = 0;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj2 = params.get("bubbleComponentID");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        String str4 = "";
        if (str == null) {
            str = "";
        }
        Object obj3 = params.get("bubbleIcon");
        if (!(obj3 instanceof String) || (str2 = (String) obj3) == null) {
            str2 = "";
        }
        Object obj4 = params.get("bubbleText");
        if ((obj4 instanceof String) && (str3 = (String) obj4) != null) {
            str4 = str3;
        }
        Object obj5 = params.get("bubbleDuration");
        if ((obj5 instanceof Integer) && (num3 = (Integer) obj5) != null) {
            iIntValue = num3.intValue();
        } else {
            iIntValue = 0;
        }
        Object obj6 = params.get("bubbleType");
        if ((obj6 instanceof Integer) && (num2 = (Integer) obj6) != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Object obj7 = params.get("bubbleSubType");
        if ((obj7 instanceof Integer) && (num = (Integer) obj7) != null) {
            iIntValue3 = num.intValue();
        }
        mallJsbContext.LIZIZ.LIZIZ.f2(zBooleanValue, str, str2, str4, iIntValue, iIntValue2, iIntValue3, new ALambdaS832S0100000_1(callback, 30), new ALambdaS898S0100000_14(callback, 239));
    }
}
