package com.bytedance.jedi.arch;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.internal.SubscriptioinExtensionsKt;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS629S0200000_7;
import kotlin.jvm.internal.ALambdaS87S0400000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public interface ISubscriber<RECEIVER extends IReceiver> {
    <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super RECEIVER, ? super Throwable, Unit> function2, Function1<? super RECEIVER, Unit> function1, Function2<? super RECEIVER, ? super T, Unit> function22);

    LifecycleOwnerHolder getLifecycleOwnerHolder();

    ReceiverHolder<RECEIVER> getReceiverHolder();

    boolean getUniqueOnlyGlobal();

    <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super RECEIVER, ? super A, Unit> function2);

    <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super RECEIVER, ? super A, ? super B, Unit> function3);

    <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super RECEIVER, ? super A, ? super B, ? super C, Unit> function4);

    <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super RECEIVER, ? super A, ? super B, ? super C, ? super D, Unit> function5);

    <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super RECEIVER, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6);

    <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super RECEIVER, ? super S, Unit> function2);

    <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5);

    <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4);

    <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3);

    <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2);

    <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1);

    <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5);

    <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4);

    <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3);

    <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2);

    <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1);

    public static final class DefaultImpls {
        public static <RECEIVER extends IReceiver> boolean getUniqueOnlyGlobal(ISubscriber<? extends RECEIVER> iSubscriber) {
            return true;
        }

        public static <RECEIVER extends IReceiver, VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(ISubscriber<? extends RECEIVER> iSubscriber, VM1 viewModel1, Function1<? super S1, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke(viewModel1.getState());
        }

        public static <RECEIVER extends IReceiver, M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(ISubscriber<? extends RECEIVER> iSubscriber, Middleware<S1, PROP1> middleware1, Function1<? super PROP1, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke((Object) middleware1.getSubstate$arch_release().invoke(middleware1.getViewModel$arch_release().getState()));
        }

        public static <RECEIVER extends IReceiver, S extends State> Disposable subscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, SubscriptionConfig<S> config, Function2<? super RECEIVER, ? super S, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIILIIL(receiver, lifecycleOwner, config, new ALambdaS480S0200000_7(receiverHolder, subscriber, 173));
        }

        public static <RECEIVER extends IReceiver, M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(ISubscriber<? extends RECEIVER> iSubscriber, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke((Object) middleware1.getSubstate$arch_release().invoke(middleware1.getViewModel$arch_release().getState()), (Object) middleware2.getSubstate$arch_release().invoke(middleware2.getViewModel$arch_release().getState()));
        }

        public static <RECEIVER extends IReceiver, VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(ISubscriber<? extends RECEIVER> iSubscriber, VM1 viewModel1, VM2 viewModel2, Function2<? super S1, ? super S2, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke(viewModel1.getState(), viewModel2.getState());
        }

        public static <RECEIVER extends IReceiver, S extends State, A> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function2<? super RECEIVER, ? super A, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIIIIZZ(receiver, lifecycleOwner, prop1, config, new ALambdaS480S0200000_7(receiverHolder, subscriber, 172));
        }

        public static <RECEIVER extends IReceiver, VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(ISubscriber<? extends RECEIVER> iSubscriber, VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, Function3<? super S1, ? super S2, ? super S3, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke(viewModel1.getState(), viewModel2.getState(), viewModel3.getState());
        }

        public static <RECEIVER extends IReceiver, M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(ISubscriber<? extends RECEIVER> iSubscriber, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(middleware3, "middleware3");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke((Object) middleware1.getSubstate$arch_release().invoke(middleware1.getViewModel$arch_release().getState()), (Object) middleware2.getSubstate$arch_release().invoke(middleware2.getViewModel$arch_release().getState()), (Object) middleware3.getSubstate$arch_release().invoke(middleware3.getViewModel$arch_release().getState()));
        }

        public static Disposable subscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, SubscriptionConfig subscriptionConfig, Function2 function2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    subscriptionConfig = new SubscriptionConfig();
                }
                return iSubscriber.subscribe(jediViewModel, subscriptionConfig, function2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribe");
        }

        public static <RECEIVER extends IReceiver, VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(ISubscriber<? extends RECEIVER> iSubscriber, VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
            Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke(viewModel1.getState(), viewModel2.getState(), viewModel3.getState(), viewModel4.getState());
        }

        public static <RECEIVER extends IReceiver, M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(ISubscriber<? extends RECEIVER> iSubscriber, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(middleware3, "middleware3");
            Intrinsics.checkNotNullParameter(middleware4, "middleware4");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke((Object) middleware1.getSubstate$arch_release().invoke(middleware1.getViewModel$arch_release().getState()), (Object) middleware2.getSubstate$arch_release().invoke(middleware2.getViewModel$arch_release().getState()), (Object) middleware3.getSubstate$arch_release().invoke(middleware3.getViewModel$arch_release().getState()), (Object) middleware4.getSubstate$arch_release().invoke(middleware4.getViewModel$arch_release().getState()));
        }

        public static <RECEIVER extends IReceiver, S extends State, A, B> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, SubscriptionConfig<Tuple2<A, B>> config, Function3<? super RECEIVER, ? super A, ? super B, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIIIZ(receiver, lifecycleOwner, prop1, prop2, config, new ALambdaS583S0200000_7(receiverHolder, subscriber, 18));
        }

        public static Disposable selectSubscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, KProperty1 kProperty1, SubscriptionConfig subscriptionConfig, Function2 function2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    subscriptionConfig = new SubscriptionConfig();
                }
                return iSubscriber.selectSubscribe(jediViewModel, kProperty1, subscriptionConfig, function2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
        }

        public static <RECEIVER extends IReceiver, S extends State, T> Disposable asyncSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, KProperty1<S, ? extends Async<? extends T>> prop, SubscriptionConfig<Tuple1<Async<T>>> config, Function2<? super RECEIVER, ? super Throwable, Unit> function2, Function1<? super RECEIVER, Unit> function1, Function2<? super RECEIVER, ? super T, Unit> function22) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop, "prop");
            Intrinsics.checkNotNullParameter(config, "config");
            ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIIIIZZ(receiver, lifecycleOwner, prop, config, new ALambdaS87S0400000_7(function1, function2, function22, receiverHolder, 9));
        }

        public static <RECEIVER extends IReceiver, VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(ISubscriber<? extends RECEIVER> iSubscriber, VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, VM5 viewModel5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> block) {
            Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
            Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
            Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
            Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
            Intrinsics.checkNotNullParameter(viewModel5, "viewModel5");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke(viewModel1.getState(), viewModel2.getState(), viewModel3.getState(), viewModel4.getState(), viewModel5.getState());
        }

        public static <RECEIVER extends IReceiver, M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(ISubscriber<? extends RECEIVER> iSubscriber, Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> block) {
            Intrinsics.checkNotNullParameter(middleware1, "middleware1");
            Intrinsics.checkNotNullParameter(middleware2, "middleware2");
            Intrinsics.checkNotNullParameter(middleware3, "middleware3");
            Intrinsics.checkNotNullParameter(middleware4, "middleware4");
            Intrinsics.checkNotNullParameter(middleware5, "middleware5");
            Intrinsics.checkNotNullParameter(block, "block");
            return block.invoke((Object) middleware1.getSubstate$arch_release().invoke(middleware1.getViewModel$arch_release().getState()), (Object) middleware2.getSubstate$arch_release().invoke(middleware2.getViewModel$arch_release().getState()), (Object) middleware3.getSubstate$arch_release().invoke(middleware3.getViewModel$arch_release().getState()), (Object) middleware4.getSubstate$arch_release().invoke(middleware4.getViewModel$arch_release().getState()), (Object) middleware5.getSubstate$arch_release().invoke(middleware5.getViewModel$arch_release().getState()));
        }

        public static <RECEIVER extends IReceiver, S extends State, A, B, C> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, SubscriptionConfig<Tuple3<A, B, C>> config, Function4<? super RECEIVER, ? super A, ? super B, ? super C, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(prop3, "prop3");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIIJ(receiver, lifecycleOwner, prop1, prop2, prop3, config, new ALambdaS629S0200000_7(receiverHolder, subscriber, 1));
        }

        public static <RECEIVER extends IReceiver, S extends State, A, B, C, D> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, SubscriptionConfig<Tuple4<A, B, C, D>> config, final Function5<? super RECEIVER, ? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(prop3, "prop3");
            Intrinsics.checkNotNullParameter(prop4, "prop4");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            final ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIIJJI(receiver, lifecycleOwner, prop1, prop2, prop3, prop4, config, new Function4<A, B, C, D, Unit>() { // from class: com.bytedance.jedi.arch.ISubscriber$selectSubscribe$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    IReceiver receiver2 = receiverHolder.getReceiver();
                    if (receiver2 != null) {
                        subscriber.invoke(receiver2, obj, obj2, obj3, obj4);
                    }
                    return Unit.INSTANCE;
                }
            });
        }

        public static Disposable selectSubscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, SubscriptionConfig subscriptionConfig, Function3 function3, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    subscriptionConfig = new SubscriptionConfig();
                }
                return iSubscriber.selectSubscribe(jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
        }

        public static Disposable asyncSubscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, KProperty1 kProperty1, SubscriptionConfig subscriptionConfig, Function2 function2, Function1 function1, Function2 function22, int i, Object obj) {
            Function1 function12 = function1;
            Function2 function23 = function2;
            SubscriptionConfig subscriptionConfig2 = subscriptionConfig;
            if (obj == null) {
                if ((i & 2) != 0) {
                    subscriptionConfig2 = new SubscriptionConfig();
                }
                Function2 function24 = null;
                if ((i & 4) != 0) {
                    function23 = null;
                }
                if ((i & 8) != 0) {
                    function12 = null;
                }
                if ((i & 16) == 0) {
                    function24 = function22;
                }
                return iSubscriber.asyncSubscribe(jediViewModel, kProperty1, subscriptionConfig2, function23, function12, function24);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asyncSubscribe");
        }

        public static <RECEIVER extends IReceiver, S extends State, A, B, C, D, E> Disposable selectSubscribe(ISubscriber<? extends RECEIVER> iSubscriber, JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, KProperty1<S, ? extends E> prop5, SubscriptionConfig<Tuple5<A, B, C, D, E>> config, final Function6<? super RECEIVER, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(prop1, "prop1");
            Intrinsics.checkNotNullParameter(prop2, "prop2");
            Intrinsics.checkNotNullParameter(prop3, "prop3");
            Intrinsics.checkNotNullParameter(prop4, "prop4");
            Intrinsics.checkNotNullParameter(prop5, "prop5");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            final ReceiverHolder<RECEIVER> receiverHolder = iSubscriber.getReceiverHolder();
            LifecycleOwner lifecycleOwner = iSubscriber.getLifecycleOwnerHolder().getLifecycleOwner();
            SubscriptioinExtensionsKt.LIZ(iSubscriber, config);
            return SubscriptioinExtensionsKt.LJIIL(receiver, lifecycleOwner, prop1, prop2, prop3, prop4, prop5, config, new Function5<A, B, C, D, E, Unit>() { // from class: com.bytedance.jedi.arch.ISubscriber$selectSubscribe$5$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    IReceiver receiver2 = receiverHolder.getReceiver();
                    if (receiver2 != null) {
                        subscriber.invoke(receiver2, obj, obj2, obj3, obj4, obj5);
                    }
                    return Unit.INSTANCE;
                }
            });
        }

        public static Disposable selectSubscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, SubscriptionConfig subscriptionConfig, Function4 function4, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    subscriptionConfig = new SubscriptionConfig();
                }
                return iSubscriber.selectSubscribe(jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
        }

        public static Disposable selectSubscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, SubscriptionConfig subscriptionConfig, Function5 function5, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    subscriptionConfig = new SubscriptionConfig();
                }
                return iSubscriber.selectSubscribe(jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
        }

        public static Disposable selectSubscribe$default(ISubscriber iSubscriber, JediViewModel jediViewModel, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, KProperty1 kProperty14, KProperty1 kProperty15, SubscriptionConfig subscriptionConfig, Function6 function6, int i, Object obj) {
            if (obj == null) {
                if ((i & 32) != 0) {
                    subscriptionConfig = new SubscriptionConfig();
                }
                return iSubscriber.selectSubscribe(jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: selectSubscribe");
        }
    }
}
