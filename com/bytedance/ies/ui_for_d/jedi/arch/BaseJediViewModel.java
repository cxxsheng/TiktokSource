package com.bytedance.ies.ui_for_d.jedi.arch;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes42.dex */
public abstract class BaseJediViewModel<S extends State> extends JediViewModel<S> {
    public final S Yk1(final LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return (S) new JediView() { // from class: X.0DWH
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return lifecycleOwner.getLifecycle();
            }

            @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
            public final LifecycleOwner getLifecycleOwner() {
                JediView.DefaultImpls.getLifecycleOwner(this);
                return this;
            }

            @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
            public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
                JediView.DefaultImpls.getLifecycleOwnerHolder(this);
                return this;
            }

            @Override // com.bytedance.jedi.arch.ReceiverHolder
            public final IReceiver getReceiver() {
                JediView.DefaultImpls.getReceiver(this);
                return this;
            }

            @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
            public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
                JediView.DefaultImpls.getReceiverHolder(this);
                return this;
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final boolean getUniqueOnlyGlobal() {
                return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
            }

            @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
            public final IdentitySubscriber getReceiver() {
                JediView.DefaultImpls.getReceiver(this);
                return this;
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 viewModel1, Function1<? super S1, ? extends R> block) {
                Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withState(this, viewModel1, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Function1<? super PROP1, ? extends R> block) {
                Intrinsics.checkNotNullParameter(middleware1, "middleware1");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withSubstate(this, middleware1, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State> Disposable subscribe(JediViewModel<S> receiver, SubscriptionConfig<S> config, Function2<? super IdentitySubscriber, ? super S, Unit> subscriber) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return JediView.DefaultImpls.subscribe(this, receiver, config, subscriber);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> block) {
                Intrinsics.checkNotNullParameter(middleware1, "middleware1");
                Intrinsics.checkNotNullParameter(middleware2, "middleware2");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withSubstate(this, middleware1, middleware2, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, Function2<? super S1, ? super S2, ? extends R> block) {
                Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
                Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withState(this, viewModel1, viewModel2, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function2<? super IdentitySubscriber, ? super A, Unit> subscriber) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(prop1, "prop1");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return JediView.DefaultImpls.selectSubscribe(this, receiver, prop1, config, subscriber);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, Function3<? super S1, ? super S2, ? super S3, ? extends R> block) {
                Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
                Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
                Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withState(this, viewModel1, viewModel2, viewModel3, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> block) {
                Intrinsics.checkNotNullParameter(middleware1, "middleware1");
                Intrinsics.checkNotNullParameter(middleware2, "middleware2");
                Intrinsics.checkNotNullParameter(middleware3, "middleware3");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withSubstate(this, middleware1, middleware2, middleware3, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, SubscriptionConfig<Tuple2<A, B>> config, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> subscriber) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(prop1, "prop1");
                Intrinsics.checkNotNullParameter(prop2, "prop2");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return JediView.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, config, subscriber);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> block) {
                Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
                Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
                Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
                Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withState(this, viewModel1, viewModel2, viewModel3, viewModel4, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> block) {
                Intrinsics.checkNotNullParameter(middleware1, "middleware1");
                Intrinsics.checkNotNullParameter(middleware2, "middleware2");
                Intrinsics.checkNotNullParameter(middleware3, "middleware3");
                Intrinsics.checkNotNullParameter(middleware4, "middleware4");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withSubstate(this, middleware1, middleware2, middleware3, middleware4, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends Async<? extends T>> prop, SubscriptionConfig<Tuple1<Async<T>>> config, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(prop, "prop");
                Intrinsics.checkNotNullParameter(config, "config");
                return JediView.DefaultImpls.asyncSubscribe(this, receiver, prop, config, function2, function1, function22);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, SubscriptionConfig<Tuple3<A, B, C>> config, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> subscriber) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(prop1, "prop1");
                Intrinsics.checkNotNullParameter(prop2, "prop2");
                Intrinsics.checkNotNullParameter(prop3, "prop3");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return JediView.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, prop3, config, subscriber);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, VM5 viewModel5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> block) {
                Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
                Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
                Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
                Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
                Intrinsics.checkNotNullParameter(viewModel5, "viewModel5");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withState(this, viewModel1, viewModel2, viewModel3, viewModel4, viewModel5, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> block) {
                Intrinsics.checkNotNullParameter(middleware1, "middleware1");
                Intrinsics.checkNotNullParameter(middleware2, "middleware2");
                Intrinsics.checkNotNullParameter(middleware3, "middleware3");
                Intrinsics.checkNotNullParameter(middleware4, "middleware4");
                Intrinsics.checkNotNullParameter(middleware5, "middleware5");
                Intrinsics.checkNotNullParameter(block, "block");
                return (R) JediView.DefaultImpls.withSubstate(this, middleware1, middleware2, middleware3, middleware4, middleware5, block);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, SubscriptionConfig<Tuple4<A, B, C, D>> config, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(prop1, "prop1");
                Intrinsics.checkNotNullParameter(prop2, "prop2");
                Intrinsics.checkNotNullParameter(prop3, "prop3");
                Intrinsics.checkNotNullParameter(prop4, "prop4");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return JediView.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, prop3, prop4, config, subscriber);
            }

            @Override // com.bytedance.jedi.arch.ISubscriber
            public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, KProperty1<S, ? extends E> prop5, SubscriptionConfig<Tuple5<A, B, C, D, E>> config, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                Intrinsics.checkNotNullParameter(prop1, "prop1");
                Intrinsics.checkNotNullParameter(prop2, "prop2");
                Intrinsics.checkNotNullParameter(prop3, "prop3");
                Intrinsics.checkNotNullParameter(prop4, "prop4");
                Intrinsics.checkNotNullParameter(prop5, "prop5");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(subscriber, "subscriber");
                return JediView.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, prop3, prop4, prop5, config, subscriber);
            }
        }.withState(this, AFLambdaS405S0000000_46.get$arr$(60));
    }

    public static Disposable bl1(ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel, LifecycleOwner lifecycleOwner, KProperty1 prop1, Function1 subscriber) {
        SubscriptionConfig subscriptionConfig = new SubscriptionConfig();
        profileNaviMultipleRolesViewModel.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return profileNaviMultipleRolesViewModel.Zk1(lifecycleOwner, prop1, subscriptionConfig, new ALambdaS903S0100000_19(new ALambdaS923S0100000_39(subscriber, (Function1<? super String, Unit>) 439), (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 59));
    }

    public final <A> Disposable Zk1(LifecycleOwner lifecycleOwner, KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function1<? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            Disposable disposableSubscribe = Observable.empty().subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            return disposableSubscribe;
        }
        final Disposable disposableSelectSubscribe = selectSubscribe(prop1, config, subscriber);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03V1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                if (!disposableSelectSubscribe.isDisposed()) {
                    disposableSelectSubscribe.dispose();
                }
            }
        });
        return disposableSelectSubscribe;
    }
}
