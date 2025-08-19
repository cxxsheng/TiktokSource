package com.bytedance.jedi.arch;

import X.C0R1K;
import X.C693630R2o;
import com.bytedance.jedi.arch.JediView;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public interface BaseJediView extends JediView {
    <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2);

    <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2);

    <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2);

    public static final class DefaultImpls {
        public static <VM1 extends JediViewModel<S1>, S1 extends State> S1 LIZIZ(BaseJediView baseJediView, VM1 viewModel1) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            baseJediView.withState(viewModel1, new ALambdaS900S0100000_16(objectRef, 30));
            T t2 = objectRef.element;
            Intrinsics.checkNotNull(t2);
            return (S1) t2;
        }

        public static <VM1 extends JediViewModel<S1>, S1 extends State, R> R LJIJ(BaseJediView baseJediView, VM1 viewModel1, Function1<? super S1, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withState(baseJediView, viewModel1, block);
        }

        public static <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R LJJ(BaseJediView baseJediView, Middleware<S1, PROP1> middleware1, Function1<? super PROP1, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withSubstate(baseJediView, middleware1, block);
        }

        public static <S extends State> Disposable LJIIIZ(BaseJediView baseJediView, JediViewModel<S> receiver, SubscriptionConfig<S> config, Function2<? super IdentitySubscriber, ? super S, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            return JediView.DefaultImpls.subscribe(baseJediView, receiver, config, subscriber);
        }

        public static <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R LJIIZILJ(BaseJediView baseJediView, VM1 viewModel1, VM2 viewModel2, Function2<? super S1, ? super S2, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withState(baseJediView, viewModel1, viewModel2, block);
        }

        public static <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R LJIL(BaseJediView baseJediView, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withSubstate(baseJediView, middleware1, middleware2, block);
        }

        public static <S extends State, A> void LIZJ(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function2<? super BaseJediView, ? super A, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            baseJediView.selectSubscribe(receiver, prop1, config, new ALambdaS953S0100000_16(subscriber, 3));
        }

        public static <S extends State, A> Disposable LJ(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function2<? super IdentitySubscriber, ? super A, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            return JediView.DefaultImpls.selectSubscribe(baseJediView, receiver, prop1, config, subscriber);
        }

        public static <S extends State, A> void LJIIJ(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends C693630R2o<? extends A>> prop1, SubscriptionConfig<Tuple1<C693630R2o<A>>> config, Function2<? super BaseJediView, ? super A, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            baseJediView.selectNonNullSubscribe(receiver, prop1, config, new ALambdaS953S0100000_16(subscriber, 4));
        }

        public static <S extends State, A> void LJIIL(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends C0R1K<? extends A>> prop1, SubscriptionConfig<Tuple1<C0R1K<A>>> config, Function2<? super BaseJediView, ? super A, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            baseJediView.selectNonNullSubscribe(receiver, prop1, config, new ALambdaS953S0100000_16(subscriber, 5));
        }

        public static <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R LJIILLIIL(BaseJediView baseJediView, VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, Function3<? super S1, ? super S2, ? super S3, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withState(baseJediView, viewModel1, viewModel2, viewModel3, block);
        }

        public static <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R LJIJJLI(BaseJediView baseJediView, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(middleware3, "middleware3");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withSubstate(baseJediView, middleware1, middleware2, middleware3, block);
        }

        public static <S extends State, A, B> Disposable LJFF(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, SubscriptionConfig<Tuple2<A, B>> config, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            return JediView.DefaultImpls.selectSubscribe(baseJediView, receiver, prop1, prop2, config, subscriber);
        }

        public static <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R LJIILL(BaseJediView baseJediView, VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
            Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withState(baseJediView, viewModel1, viewModel2, viewModel3, viewModel4, block);
        }

        public static <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R LJIJJ(BaseJediView baseJediView, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(middleware3, "middleware3");
            Intrinsics.checkNotNullParameter(middleware4, "middleware4");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withSubstate(baseJediView, middleware1, middleware2, middleware3, middleware4, block);
        }

        public static <S extends State, T> Disposable LIZ(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends Async<? extends T>> prop, SubscriptionConfig<Tuple1<Async<T>>> config, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop, "prop");
            Intrinsics.checkNotNullParameter(config, "config");
            return JediView.DefaultImpls.asyncSubscribe(baseJediView, receiver, prop, config, function2, function1, function22);
        }

        public static <S extends State, A, B, C> Disposable LJI(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, SubscriptionConfig<Tuple3<A, B, C>> config, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(prop3, "prop3");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            return JediView.DefaultImpls.selectSubscribe(baseJediView, receiver, prop1, prop2, prop3, config, subscriber);
        }

        public static <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R LJIILJJIL(BaseJediView baseJediView, VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, VM5 viewModel5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
            Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
            Intrinsics.checkNotNullParameter(viewModel5, "viewModel5");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withState(baseJediView, viewModel1, viewModel2, viewModel3, viewModel4, viewModel5, block);
        }

        public static <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R LJIJI(BaseJediView baseJediView, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(middleware3, "middleware3");
            Intrinsics.checkNotNullParameter(middleware4, "middleware4");
            Intrinsics.checkNotNullParameter(middleware5, "middleware5");
            Intrinsics.checkNotNullParameter(block, "block");
            return (R) JediView.DefaultImpls.withSubstate(baseJediView, middleware1, middleware2, middleware3, middleware4, middleware5, block);
        }

        public static <S extends State, A, B, C, D> Disposable LJII(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, SubscriptionConfig<Tuple4<A, B, C, D>> config, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(prop3, "prop3");
            Intrinsics.checkNotNullParameter(prop4, "prop4");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            return JediView.DefaultImpls.selectSubscribe(baseJediView, receiver, prop1, prop2, prop3, prop4, config, subscriber);
        }

        public static <S extends State, A, B, C, D, E> Disposable LJIIIIZZ(BaseJediView baseJediView, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, KProperty1<S, ? extends E> prop5, SubscriptionConfig<Tuple5<A, B, C, D, E>> config, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(prop3, "prop3");
            Intrinsics.checkNotNullParameter(prop4, "prop4");
            Intrinsics.checkNotNullParameter(prop5, "prop5");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            return JediView.DefaultImpls.selectSubscribe(baseJediView, receiver, prop1, prop2, prop3, prop4, prop5, config, subscriber);
        }
    }
}
