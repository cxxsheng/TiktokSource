package com.bytedance.jedi.arch;

import X.C0DWJ;
import X.C0DWK;
import X.C0DWL;
import Y.ACallableS215S0000000_7;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.internal.LifecycleAwareObserver;
import com.bytedance.jedi.arch.internal.RxStore;
import com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS18S0310000_7;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public abstract class JediViewModel<S extends State> extends ViewModel implements ViewModelInitializer<S> {
    public S initialState;
    public final Lazy storeOwner$delegate = LazyKt__LazyJVMKt.lazy(new Function0<C0DWJ<S>>(this) { // from class: com.bytedance.jedi.arch.JediViewModel$storeOwner$2
        public final /* synthetic */ JediViewModel<S> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return new C0DWJ(this.this$0.createStore());
        }
    });
    public final CompositeDisposable disposables = new CompositeDisposable();
    public final MiddlewareBindingFactory bindingFactory = new MiddlewareBindingFactory() { // from class: X.0D6N
        public boolean LIZ = true;

        @Override // com.bytedance.jedi.arch.MiddlewareBindingFactory
        public final <S extends State, VM extends JediViewModel<S>, T extends MiddlewareBinding<S, VM>> T create(Class<VM> clazz) throws IllegalAccessException, InstantiationException {
            T t2;
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            String strConcat = clazz.getName().concat("_MiddlewareBinding");
            try {
                if (this.LIZ) {
                    Map<String, Class<?>> map = C804202yL.LIZ;
                    Object obj = ((LinkedHashMap) map).get(strConcat);
                    if (((Class) obj) == null && map.containsKey(strConcat)) {
                        this.LIZ = false;
                        return null;
                    }
                    Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = (Class) obj;
                    if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strConcat);
                        map.put(strConcat, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    }
                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                    if ((objNewInstance instanceof MiddlewareBinding) && (t2 = (T) objNewInstance) != null) {
                        this.LIZ = false;
                        return t2;
                    }
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.jed.arc.MiddlewareBindingFactoryReflectImpl", "c", "java/lang/Exception", ProfileManager.VERSION);
                C804202yL.LIZ.put(strConcat, null);
                this.LIZ = false;
                return null;
            }
        }
    };

    public static /* synthetic */ void getState$annotations() {
    }

    public abstract S defaultState();

    public void onStart() {
    }

    public final MiddlewareBindingFactory getBindingFactory() {
        return this.bindingFactory;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.disposables.clear();
    }

    private final C0DWJ<S> getStoreOwner() {
        return (C0DWJ) this.storeOwner$delegate.getValue();
    }

    public final S getState() {
        return getStoreOwner().getState();
    }

    public final Observable<S> getStream$arch_release() {
        return getStoreOwner().LIZ();
    }

    public final C0DWK<S> createStore() {
        S s = this.initialState;
        if (s != null) {
            JediArchPlugins.INSTANCE.getClass();
            JediArchPlugins$storeFactoryInternal$1 jediArchPlugins$storeFactoryInternal$1 = JediArchPlugins.LIZ;
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.jedi.arch.JediViewModel<com.bytedance.jedi.arch.State>");
            RxStore<State> rxStoreInvoke = jediArchPlugins$storeFactoryInternal$1.invoke(this, s);
            Intrinsics.checkNotNull(rxStoreInvoke, "null cannot be cast to non-null type com.bytedance.jedi.arch.Store<S of com.bytedance.jedi.arch.JediViewModel>");
            return rxStoreInvoke;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot visit store before ViewModel(");
        sb.append(getClass());
        sb.append(") is initialized");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final <PROP, MW extends Middleware<S, PROP>> void bindMiddleware(MW middleware) {
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        middleware.prepare$arch_release(this.disposables, this);
    }

    public final Disposable disposeOnClear(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.disposables.add(disposable);
        return disposable;
    }

    public final void setState(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        setStateInternal$arch_release(reducer);
    }

    public final void setStateImmediate(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        setStateImmediateInternal$arch_release(reducer);
    }

    public final void setStateImmediateInternal$arch_release(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        getStoreOwner().LIZJ(reducer);
    }

    public final void setStateInternal$arch_release(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        getStoreOwner().LIZLLL(reducer);
    }

    public final void withState(Function1<? super S, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        withStateInternal$arch_release(block);
    }

    public final void withStateImmediate(Function1<? super S, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getState());
    }

    public final void withStateInternal$arch_release(Function1<? super S, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        getStoreOwner().LIZIZ(block);
    }

    @Override // com.bytedance.jedi.arch.ViewModelInitializer
    public final void initialize(Function1<? super S, ? extends S> argsAcceptor) {
        Intrinsics.checkNotNullParameter(argsAcceptor, "argsAcceptor");
        if (this.initialState == null) {
            this.initialState = argsAcceptor.invoke(defaultState());
            onStart();
        }
    }

    public static final Async execute$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Async) tmp0.invoke(obj);
    }

    public static final Async execute$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Async) tmp0.invoke(obj);
    }

    public static final void execute$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void lifecycleAwareSubscribe$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final Disposable subscribe(SubscriptionConfig<S> config, Function1<? super S, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJIILIIL(this, null, config, subscriber);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Disposable execute(Single<T> single, Function2<? super S, ? super Async<? extends T>, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        Observable<T> observable = single.toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable()");
        return execute(observable, AFLambdaS359S0000000_7.get$arr$(313), stateReducer);
    }

    public final Disposable execute(Completable completable, Function2<? super S, ? super Async<Unit>, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(completable, "<this>");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        Single<T> single = completable.toSingle(new ACallableS215S0000000_7(0));
        Intrinsics.checkNotNullExpressionValue(single, "toSingle { Unit }");
        return execute(single, stateReducer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Disposable execute(Observable<T> observable, Function2<? super S, ? super Async<? extends T>, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        return execute(observable, AFLambdaS359S0000000_7.get$arr$(314), stateReducer);
    }

    public final <A> Disposable selectSubscribe(KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function1<? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJIIIIZZ(this, null, prop1, config, subscriber);
    }

    public final <T, V> Disposable execute(Single<T> single, Function1<? super T, ? extends V> mapper, Function2<? super S, ? super Async<? extends V>, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        Observable<T> observable = single.toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable()");
        return execute(observable, mapper, stateReducer);
    }

    public final <T, V> Disposable execute(Observable<T> observable, Function1<? super T, ? extends V> mapper, Function2<? super S, ? super Async<? extends V>, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        JediArchPlugins.INSTANCE.getClass();
        setState(new ALambdaS891S0100000_7(stateReducer, 497));
        Disposable disposableSubscribe = observable.map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(mapper, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 498), 22)).onErrorReturn(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(315), 23)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS18S0310000_7(false, (boolean) null, (Thread) this, (Function2) stateReducer, 7), 102));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "protected fun <T, V> Obs…  .disposeOnClear()\n    }");
        disposeOnClear(disposableSubscribe);
        return disposableSubscribe;
    }

    public final <A, B> Disposable selectSubscribe(KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, SubscriptionConfig<Tuple2<A, B>> config, Function2<? super A, ? super B, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJIIIZ(this, null, prop1, prop2, config, subscriber);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Disposable subscribe$default(JediViewModel jediViewModel, SubscriptionConfig subscriptionConfig, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                subscriptionConfig = new SubscriptionConfig();
            }
            return jediViewModel.subscribe(subscriptionConfig, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribe");
    }

    public final <T> Disposable asyncSubscribe(KProperty1<S, ? extends Async<? extends T>> prop1, SubscriptionConfig<Tuple1<Async<T>>> config, Function1<? super Throwable, Unit> function1, Function0<Unit> function0, Function1<? super T, Unit> function12) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(this, "<this>");
        Observable<T> upstream = getStream$arch_release().map(new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(prop1, 503), 24)).distinctUntilChanged(config.getCompareByInternal$arch_release());
        if (config.getSkipInitialInternal$arch_release()) {
            upstream = upstream.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return lifecycleAwareSubscribe$arch_release(upstream, null, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), new ALambdaS230S0300000_7(function0, function1, function12, 45));
    }

    public final <A, B, C> Disposable selectSubscribe(KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, SubscriptionConfig<Tuple3<A, B, C>> config, Function3<? super A, ? super B, ? super C, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJIIJ(this, null, prop1, prop2, prop3, config, subscriber);
    }

    public final <T> Disposable lifecycleAwareSubscribe$arch_release(Observable<T> source, LifecycleOwner lifecycleOwner, boolean z, boolean z2, Scheduler scheduler, Function1<? super T, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (lifecycleOwner == null) {
            if (scheduler != null) {
                source = source.observeOn(scheduler);
            }
            Disposable disposableSubscribe = source.subscribe(new AConsumerS95S0100000_7((Function1) subscriber, 101));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "source\n                .…   .subscribe(subscriber)");
            disposeOnClear(disposableSubscribe);
            return disposableSubscribe;
        }
        if (scheduler != null) {
            source = source.observeOn(scheduler);
        }
        LifecycleAwareObserver lifecycleAwareObserver = new LifecycleAwareObserver(lifecycleOwner, !z, z2, subscriber);
        source.subscribeWith(lifecycleAwareObserver);
        LifecycleAwareObserver lifecycleAwareObserver2 = lifecycleAwareObserver;
        disposeOnClear(lifecycleAwareObserver2);
        return lifecycleAwareObserver2;
    }

    public final <A, B, C, D> Disposable selectSubscribe(KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, SubscriptionConfig<Tuple4<A, B, C, D>> config, Function4<? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJIIJJI(this, null, prop1, prop2, prop3, prop4, config, subscriber);
    }

    public static Disposable selectSubscribe$default(JediViewModel jediViewModel, KProperty1 kProperty1, SubscriptionConfig subscriptionConfig, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                subscriptionConfig = new SubscriptionConfig();
            }
            return jediViewModel.selectSubscribe(kProperty1, subscriptionConfig, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
    }

    public static Disposable selectSubscribe$default(JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, SubscriptionConfig subscriptionConfig, Function2 function2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                subscriptionConfig = new SubscriptionConfig();
            }
            return jediViewModel.selectSubscribe(kProperty1, kProperty12, subscriptionConfig, function2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
    }

    public final <A, B, C, D, E> Disposable selectSubscribe(KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, KProperty1<S, ? extends E> prop5, SubscriptionConfig<Tuple5<A, B, C, D, E>> config, Function5<? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJIIL(this, null, prop1, prop2, prop3, prop4, prop5, config, subscriber);
    }

    public static Disposable asyncSubscribe$default(JediViewModel jediViewModel, KProperty1 kProperty1, SubscriptionConfig subscriptionConfig, Function1 function1, Function0 function0, Function1 function12, int i, Object obj) {
        Function0 function02 = function0;
        Function1 function13 = function1;
        SubscriptionConfig subscriptionConfig2 = subscriptionConfig;
        if (obj == null) {
            if ((i & 2) != 0) {
                subscriptionConfig2 = new SubscriptionConfig();
            }
            Function1 function14 = null;
            if ((i & 4) != 0) {
                function13 = null;
            }
            if ((i & 8) != 0) {
                function02 = null;
            }
            if ((i & 16) == 0) {
                function14 = function12;
            }
            return jediViewModel.asyncSubscribe(kProperty1, subscriptionConfig2, function13, function02, function14);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asyncSubscribe");
    }

    public static Disposable selectSubscribe$default(JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, SubscriptionConfig subscriptionConfig, Function3 function3, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                subscriptionConfig = new SubscriptionConfig();
            }
            return jediViewModel.selectSubscribe(kProperty1, kProperty12, kProperty13, subscriptionConfig, function3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
    }

    public static Disposable lifecycleAwareSubscribe$arch_release$default(JediViewModel jediViewModel, Observable observable, LifecycleOwner lifecycleOwner, boolean z, boolean z2, Scheduler scheduler, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 16) != 0) {
                scheduler = C0DWL.LIZIZ;
            }
            return jediViewModel.lifecycleAwareSubscribe$arch_release(observable, lifecycleOwner, z, z2, scheduler, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lifecycleAwareSubscribe");
    }

    public static Disposable selectSubscribe$default(JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, SubscriptionConfig subscriptionConfig, Function4 function4, int i, Object obj) {
        if (obj == null) {
            if ((i & 16) != 0) {
                subscriptionConfig = new SubscriptionConfig();
            }
            return jediViewModel.selectSubscribe(kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function4);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
    }

    public static Disposable selectSubscribe$default(JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, KProperty1 kProperty15, SubscriptionConfig subscriptionConfig, Function5 function5, int i, Object obj) {
        if (obj == null) {
            if ((i & 32) != 0) {
                subscriptionConfig = new SubscriptionConfig();
            }
            return jediViewModel.selectSubscribe(kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function5);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
    }
}
