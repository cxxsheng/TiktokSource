package com.bytedance.salamander.bridge.common;

import X.C03DO;
import Y.ARunnableS340S0100000_1;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IdlCallbackKt$createCallback$1 implements IDLXBridgeMethod.Callback {
    public final /* synthetic */ Function1<Map<String, ? extends Object>, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public IdlCallbackKt$createCallback$1(Function1<? super Map<String, ? extends Object>, Unit> function1) {
        this.LIZ = function1;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback
    public final void invoke(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : data.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TransmitHandler transmitHandler = C03DO.LIZ;
        ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(this.LIZ, (Function1<? super Map<String, ? extends Object>, Unit>) linkedHashMap, (Map<String, ? extends Object>) 15);
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            aLambdaS526S0200000_1.invoke();
        } else {
            C03DO.LIZ.post(new ARunnableS340S0100000_1(aLambdaS526S0200000_1, 0));
        }
    }
}
