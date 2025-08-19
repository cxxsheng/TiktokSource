package com.bytedance.minigame.merge.app.miniapp.business;

import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.minigame.merge.appbase.context.service.apt.miniapp.fetcher.MiniappContextServiceFetcher;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.fetcher.MiniappApiHandlerFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class MiniAppModule extends AppBaseCpApiModule {
    public final Lazy mApiHandlerFetcher$delegate;
    public final Lazy mContextServiceFetcher$delegate;

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public void preloadClass() {
        MiniappContextServiceFetcher.preloadClass();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public IApiHandlerFetcher getApiHandlerFetcher() {
        return getMApiHandlerFetcher();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public AbsContextServiceFetcher getContextServiceFetcher() {
        return getMContextServiceFetcher();
    }

    private final MiniappApiHandlerFetcher getMApiHandlerFetcher() {
        return (MiniappApiHandlerFetcher) this.mApiHandlerFetcher$delegate.getValue();
    }

    private final MiniappContextServiceFetcher getMContextServiceFetcher() {
        return (MiniappContextServiceFetcher) this.mContextServiceFetcher$delegate.getValue();
    }

    public MiniAppModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mContextServiceFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(262));
        this.mApiHandlerFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(261));
    }
}
