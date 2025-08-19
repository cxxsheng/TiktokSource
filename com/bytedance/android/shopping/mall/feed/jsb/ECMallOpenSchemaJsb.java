package com.bytedance.android.shopping.mall.feed.jsb;

import X.C0N07;
import X.C584940Mq9;
import X.InterfaceC587630MuU;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallOpenSchemaJsb extends C0N07 {
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final List<InterfaceC587630MuU> j;
    public final String k;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallOpenSchemaJsb(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(251));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(418));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(249));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(250));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(247));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(248));
        this.j = new ArrayList();
        this.k = "ec.mallOpenSchema";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0308  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJI(X.C584940Mq9 r24, final java.util.Map<java.lang.String, ? extends java.lang.Object> r25, final java.lang.String r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.feed.jsb.ECMallOpenSchemaJsb.LJI(X.0Mq9, java.util.Map, java.lang.String):kotlin.Pair");
    }

    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        return LJI(mallJsbContext, params, "use_jsb");
    }
}
