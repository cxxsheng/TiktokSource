package com.bytedance.minigame.merge.appbase.module;

import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.interactgame.fetcher.InteractGameContextServiceFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.fetcher.InteractGameApiHandlerFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class InteractGameCpApiModule extends AppBaseCpApiModule {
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
        InteractGameContextServiceFetcher.preloadClass();
        InteractGameApiHandlerFetcher.preloadClass();
    }

    private final InteractGameApiHandlerFetcher getMApiHandlerFetcher() {
        return (InteractGameApiHandlerFetcher) this.mApiHandlerFetcher$delegate.getValue();
    }

    private final InteractGameContextServiceFetcher getMContextServiceFetcher() {
        return (InteractGameContextServiceFetcher) this.mContextServiceFetcher$delegate.getValue();
    }

    public InteractGameCpApiModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mContextServiceFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(278));
        this.mApiHandlerFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(277));
    }
}
