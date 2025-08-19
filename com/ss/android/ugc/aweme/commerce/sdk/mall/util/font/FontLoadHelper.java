package com.ss.android.ugc.aweme.commerce.sdk.mall.util.font;

import X.InterfaceC1190830gz8;
import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes20.dex */
public final class FontLoadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(45));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(442));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(46));

    public static Typeface LIZ(int i, boolean z) {
        InterfaceC1190830gz8 interfaceC1190830gz8;
        Context context = (Context) LIZIZ.getValue();
        if (context == null || (interfaceC1190830gz8 = (InterfaceC1190830gz8) ((ConcurrentHashMap) LIZJ.getValue()).get("DouyinNumberABC")) == null) {
            return null;
        }
        return interfaceC1190830gz8.LIZ(i, context);
    }
}
