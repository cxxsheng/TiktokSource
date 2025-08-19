package com.bytedance.minigame.merge.appbase.module;

import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.miniprogram.fetcher.MiniprogramContextServiceFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.fetcher.MiniprogramApiHandlerFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class MiniProgramCpApiModule extends AppBaseCpApiModule {
    public final Lazy mApiHandlerFetcher$delegate;
    public final Lazy mContextServiceFetcher$delegate;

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
        MiniprogramContextServiceFetcher.preloadClass();
        MiniprogramApiHandlerFetcher.preloadClass();
    }

    private final MiniprogramApiHandlerFetcher getMApiHandlerFetcher() {
        return (MiniprogramApiHandlerFetcher) this.mApiHandlerFetcher$delegate.getValue();
    }

    private final MiniprogramContextServiceFetcher getMContextServiceFetcher() {
        return (MiniprogramContextServiceFetcher) this.mContextServiceFetcher$delegate.getValue();
    }

    public MiniProgramCpApiModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mContextServiceFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(283));
        this.mApiHandlerFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(282));
    }
}
