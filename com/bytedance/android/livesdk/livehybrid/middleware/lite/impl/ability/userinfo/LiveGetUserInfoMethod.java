package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.userinfo;

import X.C1498740ozl;
import X.C1500620p2n;
import X.C1514770pPc;
import X.C1GRH;
import X.C1GRI;
import X.C1GRJ;
import X.C1GRM;
import X.C1GRN;
import X.C1GRO;
import X.C508101rg;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveGetUserInfoMethod extends C1GRH {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(48));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C1GRJ params = (C1GRJ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1514770pPc.LIZ(bridgeContext, callback);
        C1498740ozl.LIZ(bridgeContext);
        JsonObject jsonObject = new JsonObject();
        Boolean throughAweme = params.getThroughAweme();
        if (throughAweme != null) {
            jsonObject.addProperty("through_aweme", Boolean.valueOf(throughAweme.booleanValue()));
        }
        Object value = this.d.getValue();
        LiveJsbAbilityContextXBridge3Impl context = C508101rg.LIZ(bridgeContext);
        ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(callback, (CompletionBlock<C1GRI>) 122);
        value.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C1GRO c1gro = C1500620p2n.LIZ.LIZIZ;
        C1GRN c1grn = new C1GRN();
        boolean zLIZJ = c1gro.LIZJ();
        c1grn.LIZJ(Boolean.valueOf(zLIZJ));
        if (zLIZJ) {
            C1GRM c1grm = new C1GRM();
            c1grm.LJIIJ(c1gro.LJFF());
            c1grm.LJIIJJI(c1gro.LJI());
            c1grm.LJIIIZ(c1gro.LJ());
            c1grm.LJI(c1gro.LIZ());
            c1grm.LJIIIIZZ(c1gro.LIZLLL());
            c1grm.LJII(c1gro.LIZIZ());
            c1grn.LIZLLL(c1grm);
        }
        aLambdaS935S0100000_51.invoke(c1grn);
    }
}
