package com.bytedance.xbridge.cn.gen;

import X.C18FU;
import Y.AConsumerS131S0100000_44;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.commercialize.search.util.Api;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS120S0400000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_ad_requestRewardCoupon {
    public static IDLXBridgeMethod create() {
        return new C18FU() { // from class: X.18FN
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C18FQ params = (C18FQ) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C18FP reqParams = params.getReqParams();
                Api api = C18FO.LIZ;
                C18FO.LIZ(reqParams.getToken(), reqParams.getReqid(), reqParams.getCid(), String.valueOf(reqParams.getAdId()), String.valueOf(reqParams.getProductId()), reqParams.getBizTag(), String.valueOf(reqParams.getRoomId())).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS120S0400000_44(this, (C18FN) params, (C18FQ) reqParams, (C18FP) callback, (CompletionBlock<C18FR>) 1), 25), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(callback, (CompletionBlock<C18FR>) 71), 25));
            }
        };
    }
}
