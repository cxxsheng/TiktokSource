package com.bytedance.minigame.merge.appbase.module;

import X.C0JHD;
import X.C2300161Etv;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class MiniGameBasicModule extends AppBaseCpApiModule {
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
        C0JHD.preloadClass();
        C2300161Etv.LIZ();
    }

    private final C2300161Etv getMApiHandlerFetcher() {
        return (C2300161Etv) this.mApiHandlerFetcher$delegate.getValue();
    }

    private final C0JHD getMContextServiceFetcher() {
        return (C0JHD) this.mContextServiceFetcher$delegate.getValue();
    }

    public MiniGameBasicModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.mContextServiceFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(281));
        this.mApiHandlerFetcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(280));
    }
}
