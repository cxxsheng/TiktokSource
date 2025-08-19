package com.bytedance.minigame.merge.appbase.module;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.cpapi.fetcher.CpapiContextServiceFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.cpapi.fetcher.CpapiApiHandlerFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CommonCpApiModule extends AppBaseCpApiModule {
    public final Lazy mApiHandlerFetcher$delegate;
    public final Lazy mContextServiceFetcher$delegate;

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public void onAttachedToContext(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public IApiHandlerFetcher getApiHandlerFetcher() {
        return getMApiHandlerFetcher();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public AbsContextServiceFetcher getContextServiceFetcher() {
        return getMContextServiceFetcher();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public void preloadClass() {
        CpapiContextServiceFetcher.preloadClass();
        CpapiApiHandlerFetcher.preloadClass();
    }

    private final CpapiApiHandlerFetcher getMApiHandlerFetcher() {
        return (CpapiApiHandlerFetcher) this.mApiHandlerFetcher$delegate.getValue();
    }

    private final CpapiContextServiceFetcher getMContextServiceFetcher() {
        return (CpapiContextServiceFetcher) this.mContextServiceFetcher$delegate.getValue();
    }

    public CommonCpApiModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mContextServiceFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(275));
        this.mApiHandlerFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(274));
    }
}
