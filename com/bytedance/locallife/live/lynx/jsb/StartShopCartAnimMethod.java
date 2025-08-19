package com.bytedance.locallife.live.lynx.jsb;

import X.AbstractC1511050pJc;
import X.C2321321Fmx;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class StartShopCartAnimMethod extends AbstractC1511050pJc {
    @Override // X.AbstractC1511050pJc
    public final String LIZ() {
        return "showShoppingCartAddAnimation";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartShopCartAnimMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511050pJc
    public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2321321Fmx.LJII(new ALambdaS556S0200000_31(this, (StartShopCartAnimMethod) data, (HashMap<String, Object>) 50));
    }
}
