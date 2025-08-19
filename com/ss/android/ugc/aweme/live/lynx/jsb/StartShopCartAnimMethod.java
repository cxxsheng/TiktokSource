package com.ss.android.ugc.aweme.live.lynx.jsb;

import X.AbstractC1510540pIn;
import X.C1FZO;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class StartShopCartAnimMethod extends AbstractC1510540pIn {
    @Override // X.AbstractC1510540pIn
    public final String LIZ() {
        return "showShoppingCartAddAnimation";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartShopCartAnimMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510540pIn
    public final void LIZLLL(HashMap<String, Object> data, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1FZO.LJII(new ALambdaS556S0200000_31(this, (StartShopCartAnimMethod) data, (HashMap<String, Object>) 75));
    }
}
