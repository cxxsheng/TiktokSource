package com.bytedance.jedi.arch.internal;

import X.C0DWN;
import X.C0DWO;
import X.C0DWP;
import Y.AFunctionS441S0100000_7;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.ALambdaS23S0500000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public final class SubscriptioinExtensionsKt {
    public static final void LIZ(ISubscriber iSubscriber, SubscriptionConfig target) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!target.getUniqueOnlyAssigned$arch_release()) {
            target.setUniqueOnlyInternal$arch_release(iSubscriber.getUniqueOnlyGlobal());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <S extends State> Disposable LJIILIIL(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, SubscriptionConfig<S> config, Function1<? super S, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable<S> it = jediViewModel.getStream$arch_release().distinctUntilChanged(config.getCompareByInternal$arch_release());
        if (config.getSkipInitialInternal$arch_release()) {
            it = it.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(it, "it");
        return jediViewModel.lifecycleAwareSubscribe$arch_release(it, lifecycleOwner, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), subscriber);
    }

    public static final <A, S extends State> Disposable LJIIIIZZ(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, final KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, final Function1<? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7((Function1) new Function1<S, Tuple1<A>>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$selectSubscribeInternal$$inlined$selectSubscribeMapped$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Tuple1(prop1.get(it));
            }
        }, 24)).distinctUntilChanged(config.getCompareByInternal$arch_release());
        Observable upstream = observableDistinctUntilChanged;
        if (config.getSkipInitialInternal$arch_release()) {
            upstream = observableDistinctUntilChanged.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return jediViewModel.lifecycleAwareSubscribe$arch_release(upstream, lifecycleOwner, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), new Function1<Tuple1<A>, Unit>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$selectSubscribeInternal$$inlined$selectSubscribeMapped$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                subscriber.invoke(((Tuple1) obj).LIZ);
                return Unit.INSTANCE;
            }
        });
    }

    public static final <PROP extends State, S extends State> Disposable LJII(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, Function1<? super PROP, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, observableDistinctUntilChanged, lifecycleOwner, z, z2, null, subscriber, 16, null);
    }

    public static final <A, B, S extends State> Disposable LJIIIZ(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, final KProperty1<S, ? extends A> prop1, final KProperty1<S, ? extends B> prop2, SubscriptionConfig<Tuple2<A, B>> config, final Function2<? super A, ? super B, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7((Function1) new Function1<S, Tuple2<A, B>>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$selectSubscribeInternal$$inlined$selectSubscribeMapped$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Tuple2(prop1.get(it), prop2.get(it));
            }
        }, 24)).distinctUntilChanged(config.getCompareByInternal$arch_release());
        Observable upstream = observableDistinctUntilChanged;
        if (config.getSkipInitialInternal$arch_release()) {
            upstream = observableDistinctUntilChanged.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return jediViewModel.lifecycleAwareSubscribe$arch_release(upstream, lifecycleOwner, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), new Function1<Tuple2<A, B>, Unit>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$selectSubscribeInternal$$inlined$selectSubscribeMapped$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                Tuple2 tuple2 = (Tuple2) obj;
                subscriber.invoke(tuple2.LIZ, tuple2.LIZIZ);
                return Unit.INSTANCE;
            }
        });
    }

    public static final <A, PROP extends State, S extends State> Disposable LJI(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, final KProperty1<PROP, ? extends A> prop1, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, final Function1<? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        Observable upstream = observableDistinctUntilChanged.map(new AFunctionS441S0100000_7((Function1) new Function1<PROP, Tuple1<A>>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$middlewareSelectSubscribeInternal$$inlined$middlewareSelectSubscribeMapped$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Tuple1(prop1.invoke(it));
            }
        }, 24)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, upstream, lifecycleOwner, z, z2, null, new Function1<Tuple1<A>, Unit>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$middlewareSelectSubscribeInternal$$inlined$middlewareSelectSubscribeMapped$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                subscriber.invoke(((Tuple1) obj).LIZ);
                return Unit.INSTANCE;
            }
        }, 16, null);
    }

    public static final <A, B, C, S extends State> Disposable LJIIJ(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, SubscriptionConfig<Tuple3<A, B, C>> config, Function3<? super A, ? super B, ? super C, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7((Function1) new ALambdaS230S0300000_7(prop1, prop2, prop3, 47), 24)).distinctUntilChanged(config.getCompareByInternal$arch_release());
        Observable upstream = observableDistinctUntilChanged;
        if (config.getSkipInitialInternal$arch_release()) {
            upstream = observableDistinctUntilChanged.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return jediViewModel.lifecycleAwareSubscribe$arch_release(upstream, lifecycleOwner, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), new ALambdaS913S0100000_29((Function3) subscriber, 57));
    }

    public static final <A, B, PROP extends State, S extends State> Disposable LJFF(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, Function2<? super A, ? super B, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        Observable upstream = observableDistinctUntilChanged.map(new AFunctionS441S0100000_7((Function1) new ALambdaS480S0200000_7(prop1, prop2, 186), 24)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, upstream, lifecycleOwner, z, z2, null, new ALambdaS891S0100000_7(subscriber, BuildConfig.VERSION_CODE), 16, null);
    }

    public static final <A, B, C, D, S extends State> Disposable LJIIJJI(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, SubscriptionConfig<Tuple4<A, B, C, D>> config, Function4<? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7((Function1) new ALambdaS87S0400000_7(prop1, prop2, prop3, prop4, 11), 24)).distinctUntilChanged(config.getCompareByInternal$arch_release());
        Observable upstream = observableDistinctUntilChanged;
        if (config.getSkipInitialInternal$arch_release()) {
            upstream = observableDistinctUntilChanged.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return jediViewModel.lifecycleAwareSubscribe$arch_release(upstream, lifecycleOwner, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), new ALambdaS892S0100000_8((Function4) subscriber, 100));
    }

    public static final <T, PROP extends State, S extends State> Disposable LIZIZ(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, final KProperty1<PROP, ? extends Async<? extends T>> prop1, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, final Function1<? super Throwable, Unit> function1, final Function0<Unit> function0, final Function1<? super T, Unit> function12) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        Observable<T> upstream = observableDistinctUntilChanged.map(new AFunctionS441S0100000_7((Function1) new Function1<PROP, Tuple1<Async<? extends T>>>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$middlewareAsyncSubscribeInternal$$inlined$middlewareSelectSubscribeMapped$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Tuple1(prop1.invoke(it));
            }
        }, 24)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, upstream, lifecycleOwner, z, z2, null, new Function1<Tuple1<Async<? extends T>>, Unit>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$middlewareAsyncSubscribeInternal$$inlined$middlewareSelectSubscribeMapped$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                Function0 function02;
                Async async = (Async) ((Tuple1) obj).LIZ;
                if (async instanceof C0DWP) {
                    Function1 function13 = function12;
                    if (function13 != null) {
                        function13.invoke(((C0DWP) async).LIZ);
                    }
                } else if (async instanceof C0DWN) {
                    Function1 function14 = function1;
                    if (function14 != null) {
                        function14.invoke(((C0DWN) async).LIZ);
                    }
                } else if ((async instanceof C0DWO) && (function02 = function0) != null) {
                    function02.invoke();
                }
                return Unit.INSTANCE;
            }
        }, 16, null);
    }

    public static final <A, B, C, PROP extends State, S extends State> Disposable LJ(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, Function3<? super A, ? super B, ? super C, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        Observable upstream = observableDistinctUntilChanged.map(new AFunctionS441S0100000_7((Function1) new ALambdaS230S0300000_7(prop1, prop2, prop3, 46), 24)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, upstream, lifecycleOwner, z, z2, null, new ALambdaS913S0100000_29((Function3) subscriber, 56), 16, null);
    }

    public static final <A, B, C, D, E, S extends State> Disposable LJIIL(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, final KProperty1<S, ? extends A> prop1, final KProperty1<S, ? extends B> prop2, final KProperty1<S, ? extends C> prop3, final KProperty1<S, ? extends D> prop4, final KProperty1<S, ? extends E> prop5, SubscriptionConfig<Tuple5<A, B, C, D, E>> config, final Function5<? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7((Function1) new Function1<S, Tuple5<A, B, C, D, E>>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$selectSubscribeInternal$$inlined$selectSubscribeMapped$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return new Tuple5(prop1.get(it), prop2.get(it), prop3.get(it), prop4.get(it), prop5.get(it));
            }
        }, 24)).distinctUntilChanged(config.getCompareByInternal$arch_release());
        Observable upstream = observableDistinctUntilChanged;
        if (config.getSkipInitialInternal$arch_release()) {
            upstream = observableDistinctUntilChanged.skip(1L);
        }
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return jediViewModel.lifecycleAwareSubscribe$arch_release(upstream, lifecycleOwner, config.getUniqueOnlyInternal$arch_release(), config.getForceInternal$arch_release(), config.getObserveOnInternal$arch_release(), new Function1<Tuple5<A, B, C, D, E>, Unit>() { // from class: com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt$selectSubscribeInternal$$inlined$selectSubscribeMapped$10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                Tuple5 tuple5 = (Tuple5) obj;
                subscriber.invoke(tuple5.LIZ, tuple5.LIZIZ, tuple5.LIZJ, tuple5.LIZLLL, tuple5.LJ);
                return Unit.INSTANCE;
            }
        });
    }

    public static final <A, B, C, D, PROP extends State, S extends State> Disposable LIZLLL(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<PROP, ? extends D> prop4, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, Function4<? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        Observable upstream = observableDistinctUntilChanged.map(new AFunctionS441S0100000_7((Function1) new ALambdaS87S0400000_7(prop1, prop2, prop3, prop4, 10), 24)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, upstream, lifecycleOwner, z, z2, null, new ALambdaS892S0100000_8((Function4) subscriber, 99), 16, null);
    }

    public static final <A, B, C, D, E, PROP extends State, S extends State> Disposable LIZJ(JediViewModel<S> jediViewModel, LifecycleOwner lifecycleOwner, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<PROP, ? extends D> prop4, KProperty1<PROP, ? extends E> prop5, KProperty1<S, ? extends PROP> subprop, boolean z, boolean z2, Function5<? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(subprop, "subprop");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Observable observableDistinctUntilChanged = jediViewModel.getStream$arch_release().map(new AFunctionS441S0100000_7(new SubscriptioinExtensionsKt$middlewareComposer$1(subprop), 25)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "subprop: KProperty1<S, P… }.distinctUntilChanged()");
        Observable upstream = observableDistinctUntilChanged.map(new AFunctionS441S0100000_7((Function1) new ALambdaS23S0500000_7(prop1, prop2, prop3, prop4, prop5, 2), 24)).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(upstream, "upstream");
        return JediViewModel.lifecycleAwareSubscribe$arch_release$default(jediViewModel, upstream, lifecycleOwner, z, z2, null, new ALambdaS892S0100000_8((Function5) subscriber, 98), 16, null);
    }
}
