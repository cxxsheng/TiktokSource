package com.bytedance.jedi.arch;

import X.C0DWN;
import X.C0DWO;
import X.C0DWP;
import Y.ACallableS215S0000000_7;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS629S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

@Deprecated(message = "middleware no longer recommended for expansion, use NestedState instead")
/* loaded from: classes53.dex */
public class Middleware<S extends State, PROP extends State> {
    public CompositeDisposable disposables;
    public Function2<? super S, ? super PROP, ? extends S> mainStateReducer;
    public KProperty1<S, ? extends PROP> substate;
    public JediViewModel<S> viewModel;

    public final <A, B, C> Disposable selectSubscribe(KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, Function3<? super A, ? super B, ? super C, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJ(getViewModel$arch_release(), null, prop1, prop2, prop3, getSubstate$arch_release(), true, false, subscriber);
    }

    public final <A, B, C, D> Disposable selectSubscribe(KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<PROP, ? extends D> prop4, Function4<? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LIZLLL(getViewModel$arch_release(), null, prop1, prop2, prop3, prop4, getSubstate$arch_release(), true, false, subscriber);
    }

    public final <RECEIVER extends IReceiver, A> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, KProperty1<PROP, ? extends A> prop1, boolean z, boolean z2, Function2<? super RECEIVER, ? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJI(getViewModel$arch_release(), iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner(), prop1, getSubstate$arch_release(), z, z2, new ALambdaS480S0200000_7(iSubscriber.getReceiverHolder(), subscriber, 177));
    }

    public final KProperty1<S, PROP> getSubstate$arch_release() {
        KProperty1<S, ? extends PROP> kProperty1 = this.substate;
        if (kProperty1 != null) {
            return kProperty1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("substate");
        return null;
    }

    public final JediViewModel<S> getViewModel$arch_release() {
        JediViewModel<S> jediViewModel = this.viewModel;
        if (jediViewModel != null) {
            return jediViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setSubstate$arch_release(KProperty1<S, ? extends PROP> kProperty1) {
        Intrinsics.checkNotNullParameter(kProperty1, "<set-?>");
        this.substate = kProperty1;
    }

    public final void setViewModel$arch_release(JediViewModel<S> jediViewModel) {
        Intrinsics.checkNotNullParameter(jediViewModel, "<set-?>");
        this.viewModel = jediViewModel;
    }

    public final void setState(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        getViewModel$arch_release().setStateInternal$arch_release(reducer);
    }

    public final Disposable disposeOnClear(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        CompositeDisposable compositeDisposable = this.disposables;
        if (compositeDisposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposables");
            compositeDisposable = null;
        }
        compositeDisposable.add(disposable);
        return disposable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSubstate(final Function1<? super PROP, ? extends PROP> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        getViewModel$arch_release().setStateInternal$arch_release(new Function1<S, S>(this) { // from class: com.bytedance.jedi.arch.Middleware.setSubstate.1
            public final /* synthetic */ Middleware<S, PROP> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State setStateInternal = (State) obj;
                Intrinsics.checkNotNullParameter(setStateInternal, "$this$setStateInternal");
                Function2<? super S, ? super PROP, ? extends S> function2 = this.this$0.mainStateReducer;
                if (function2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainStateReducer");
                    function2 = null;
                }
                return function2.invoke(setStateInternal, (Object) reducer.invoke(this.this$0.getSubstate$arch_release().invoke(setStateInternal)));
            }
        });
    }

    public final Disposable subscribe(Function1<? super PROP, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJII(getViewModel$arch_release(), null, getSubstate$arch_release(), true, false, subscriber);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void withState(final Function2<? super S, ? super PROP, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        getViewModel$arch_release().withStateInternal$arch_release(new Function1<S, Unit>() { // from class: com.bytedance.jedi.arch.Middleware.withState.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                block.invoke(it, this.getSubstate$arch_release().invoke(it));
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void withSubstate(final Function1<? super PROP, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        getViewModel$arch_release().withStateInternal$arch_release(new Function1<S, Unit>() { // from class: com.bytedance.jedi.arch.Middleware.withSubstate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                State it = (State) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                block.invoke(this.getSubstate$arch_release().invoke(it));
                return Unit.INSTANCE;
            }
        });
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

    public final void inject(KProperty1<S, ? extends PROP> subState, Function2<? super S, ? super PROP, ? extends S> mainStateReducer) {
        Intrinsics.checkNotNullParameter(subState, "subState");
        Intrinsics.checkNotNullParameter(mainStateReducer, "mainStateReducer");
        setSubstate$arch_release(subState);
        this.mainStateReducer = mainStateReducer;
    }

    public final void prepare$arch_release(CompositeDisposable disposables, JediViewModel<S> viewModel) {
        Intrinsics.checkNotNullParameter(disposables, "disposables");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.disposables = disposables;
        setViewModel$arch_release(viewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Disposable execute(Observable<T> observable, Function2<? super PROP, ? super Async<? extends T>, ? extends PROP> stateReducer) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        return execute(observable, (AnonymousClass3) new Function1<T, T>() { // from class: com.bytedance.jedi.arch.Middleware.execute.3
            @Override // kotlin.jvm.functions.Function1
            public final T invoke(T t2) {
                return t2;
            }
        }, stateReducer);
    }

    public final <A> Disposable selectSubscribe(KProperty1<PROP, ? extends A> prop1, Function1<? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJI(getViewModel$arch_release(), null, prop1, getSubstate$arch_release(), true, false, subscriber);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Disposable execute(Single<T> single, Function2<? super PROP, ? super Async<? extends T>, ? extends PROP> stateReducer) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        Observable<T> observable = single.toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable()");
        return execute(observable, AFLambdaS359S0000000_7.get$arr$(316), stateReducer);
    }

    public final Disposable execute(Completable completable, Function2<? super PROP, ? super Async<Unit>, ? extends PROP> stateReducer) {
        Intrinsics.checkNotNullParameter(completable, "<this>");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        Single<T> single = completable.toSingle(new ACallableS215S0000000_7(1));
        Intrinsics.checkNotNullExpressionValue(single, "toSingle { Unit }");
        return execute(single, stateReducer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T, V> Disposable execute(Observable<T> observable, final Function1<? super T, ? extends V> mapper, final Function2<? super PROP, ? super Async<? extends V>, ? extends PROP> stateReducer) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        JediArchPlugins.INSTANCE.getClass();
        setSubstate(new Function1<PROP, PROP>() { // from class: com.bytedance.jedi.arch.Middleware.execute.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unknown type variable: V in type: kotlin.jvm.functions.Function2<? super PROP extends com.bytedance.jedi.arch.State, ? super com.bytedance.jedi.arch.Async<? extends V>, ? extends PROP extends com.bytedance.jedi.arch.State> */
            /* JADX WARN: Unknown type variable: V in type: kotlin.jvm.functions.Function2<? super PROP extends com.bytedance.jedi.arch.State, ? super com.bytedance.jedi.arch.Async<? extends V>, ? extends PROP> */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                State setSubstate = (State) obj;
                Intrinsics.checkNotNullParameter(setSubstate, "$this$setSubstate");
                return (State) stateReducer.invoke(setSubstate, new C0DWO());
            }
        });
        final boolean z = false;
        final Thread thread = null;
        Disposable disposableSubscribe = observable.map(new AFunctionS441S0100000_7((Object) new Function1<T, Async<? extends V>>() { // from class: com.bytedance.jedi.arch.Middleware.execute.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return new C0DWP(mapper.invoke(obj));
            }
        }, 26)).onErrorReturn(new AFunctionS441S0100000_7(new Function1<Throwable, Async<? extends V>>() { // from class: com.bytedance.jedi.arch.Middleware.execute.6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                return new C0DWN(it);
            }
        }, 27)).subscribe(new AConsumerS95S0100000_7((Object) new Function1<Async<? extends V>, Unit>() { // from class: com.bytedance.jedi.arch.Middleware.execute.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                final Async async = (Async) obj;
                if (z && thread == ThreadMethodProxy.currentThread()) {
                    "you need schedule upstream to another thread, you can call subscribeOn(IO)".toString();
                    throw new IllegalStateException("you need schedule upstream to another thread, you can call subscribeOn(IO)");
                }
                Middleware<S, PROP> middleware = this;
                final Function2<PROP, Async<? extends V>, PROP> function2 = stateReducer;
                middleware.setSubstate(new Function1<PROP, PROP>() { // from class: com.bytedance.jedi.arch.Middleware.execute.7.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        State setSubstate = (State) obj2;
                        Intrinsics.checkNotNullParameter(setSubstate, "$this$setSubstate");
                        Function2<PROP, Async<? extends V>, PROP> function22 = function2;
                        Async<V> asyncData = async;
                        Intrinsics.checkNotNullExpressionValue(asyncData, "asyncData");
                        return (State) function22.invoke(setSubstate, asyncData);
                    }
                });
                return Unit.INSTANCE;
            }
        }, 103));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "protected fun <T, V> Obs…  .disposeOnClear()\n    }");
        disposeOnClear(disposableSubscribe);
        return disposableSubscribe;
    }

    public final <T, V> Disposable execute(Single<T> single, Function1<? super T, ? extends V> mapper, Function2<? super PROP, ? super Async<? extends V>, ? extends PROP> stateReducer) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        Observable<T> observable = single.toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable()");
        return execute(observable, mapper, stateReducer);
    }

    public final <A, B> Disposable selectSubscribe(KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, Function2<? super A, ? super B, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJFF(getViewModel$arch_release(), null, prop1, prop2, getSubstate$arch_release(), true, false, subscriber);
    }

    public final <T> Disposable asyncSubscribe(KProperty1<PROP, ? extends Async<? extends T>> prop, Function1<? super Throwable, Unit> function1, Function0<Unit> function0, Function1<? super T, Unit> function12) {
        Intrinsics.checkNotNullParameter(prop, "prop");
        return SubscriptioinExtensionsKt.LIZIZ(getViewModel$arch_release(), null, prop, getSubstate$arch_release(), true, false, function1, function0, function12);
    }

    public final <RECEIVER extends IReceiver> Disposable subscribe(ISubscriber<? extends RECEIVER> iSubscriber, boolean z, boolean z2, Function2<? super RECEIVER, ? super PROP, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJII(getViewModel$arch_release(), iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner(), getSubstate$arch_release(), z, z2, new ALambdaS480S0200000_7(iSubscriber.getReceiverHolder(), subscriber, 178));
    }

    public final <RECEIVER extends IReceiver, A, B> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, boolean z, boolean z2, Function3<? super RECEIVER, ? super A, ? super B, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJFF(getViewModel$arch_release(), iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner(), prop1, prop2, getSubstate$arch_release(), z, z2, new ALambdaS583S0200000_7(iSubscriber.getReceiverHolder(), subscriber, 19));
    }

    public final <A, B, C, D, E> Disposable selectSubscribe(KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<PROP, ? extends D> prop4, KProperty1<PROP, ? extends E> prop5, Function5<? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LIZJ(getViewModel$arch_release(), null, prop1, prop2, prop3, prop4, prop5, getSubstate$arch_release(), true, false, subscriber);
    }

    public final <RECEIVER extends IReceiver, T> Disposable asyncSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, KProperty1<PROP, ? extends Async<? extends T>> prop, boolean z, boolean z2, Function2<? super RECEIVER, ? super Throwable, Unit> function2, Function1<? super RECEIVER, Unit> function1, Function2<? super RECEIVER, ? super T, Unit> function22) {
        ALambdaS480S0200000_7 aLambdaS480S0200000_7;
        ALambdaS532S0200000_7 aLambdaS532S0200000_7;
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(prop, "prop");
        ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
        JediViewModel<S> viewModel$arch_release = getViewModel$arch_release();
        LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
        KProperty1<S, PROP> substate$arch_release = getSubstate$arch_release();
        ALambdaS480S0200000_7 aLambdaS480S0200000_72 = null;
        if (function2 != null) {
            aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(receiverHolder, function2, 175);
        } else {
            aLambdaS480S0200000_7 = null;
        }
        if (function1 != null) {
            aLambdaS532S0200000_7 = new ALambdaS532S0200000_7(receiverHolder, function1, 206);
        } else {
            aLambdaS532S0200000_7 = null;
        }
        if (function22 != null) {
            aLambdaS480S0200000_72 = new ALambdaS480S0200000_7(receiverHolder, function22, 176);
        }
        return SubscriptioinExtensionsKt.LIZIZ(viewModel$arch_release, lifecycleOwner, prop, substate$arch_release, z, z2, aLambdaS480S0200000_7, aLambdaS532S0200000_7, aLambdaS480S0200000_72);
    }

    public final <RECEIVER extends IReceiver, A, B, C> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, boolean z, boolean z2, Function4<? super RECEIVER, ? super A, ? super B, ? super C, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return SubscriptioinExtensionsKt.LJ(getViewModel$arch_release(), iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner(), prop1, prop2, prop3, getSubstate$arch_release(), z, z2, new ALambdaS629S0200000_7(iSubscriber.getReceiverHolder(), subscriber, 2));
    }

    public final <RECEIVER extends IReceiver, A, B, C, D> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<PROP, ? extends D> prop4, boolean z, boolean z2, final Function5<? super RECEIVER, ? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
        return SubscriptioinExtensionsKt.LIZLLL(getViewModel$arch_release(), iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner(), prop1, prop2, prop3, prop4, getSubstate$arch_release(), z, z2, new Function4<A, B, C, D, Unit>() { // from class: com.bytedance.jedi.arch.Middleware$selectSubscribe$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                IReceiver receiver = receiverHolder.getReceiver();
                if (receiver != null) {
                    subscriber.invoke(receiver, obj, obj2, obj3, obj4);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final <RECEIVER extends IReceiver, A, B, C, D, E> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, KProperty1<PROP, ? extends A> prop1, KProperty1<PROP, ? extends B> prop2, KProperty1<PROP, ? extends C> prop3, KProperty1<PROP, ? extends D> prop4, KProperty1<PROP, ? extends E> prop5, boolean z, boolean z2, final Function6<? super RECEIVER, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(iSubscriber, "<this>");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        final ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
        return SubscriptioinExtensionsKt.LIZJ(getViewModel$arch_release(), iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner(), prop1, prop2, prop3, prop4, prop5, getSubstate$arch_release(), z, z2, new Function5<A, B, C, D, E, Unit>() { // from class: com.bytedance.jedi.arch.Middleware$selectSubscribe$5$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                IReceiver receiver = receiverHolder.getReceiver();
                if (receiver != null) {
                    subscriber.invoke(receiver, obj, obj2, obj3, obj4, obj5);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
