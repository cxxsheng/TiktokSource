package com.bytedance.bdp.app.miniapp.se.cpapi.handler.account;

import X.AbstractC478260IiT;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetIdentityInfoApiHandler extends AbstractC478260IiT {
    public final Lazy LIZIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Chain.Companion.create().join(new ALambdaS948S0100000_11(this, 138)).join(new ALambdaS948S0100000_11(this, 142)).join(new ALambdaS948S0100000_11(this, 144)).map(new ALambdaS948S0100000_11(this, 145)).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetIdentityInfoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 210));
    }
}
