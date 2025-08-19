package com.bytedance.jedi.ext.adapter;

import X.C0DWB;
import X.C0DWC;
import X.C0DWG;
import X.C0DWI;
import X.C318450CTo;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxy;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyProvider;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes53.dex */
public abstract class JediViewHolder extends MultiTypeViewHolder implements LifecycleOwner, ViewHolderSubscriber, ByteXGenericLifecycleObserver {
    public JediViewHolderProxy currentProxy;
    public boolean isResumed;
    public final Lazy lifecycleRegistry$delegate;
    public LifecycleOwner parent;
    public JediViewHolderProxyProvider provider;

    @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void bind(Object obj, int i) {
    }

    public boolean fixLifecycleDispatch() {
        return false;
    }

    @Override // com.bytedance.jedi.ext.adapter.ViewHolderSubscriber, com.bytedance.jedi.arch.ISubscriber
    public boolean getUniqueOnlyGlobal() {
        return false;
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public void onItemUpdated$ext_adapter_release(List<Object> list) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            create$ext_adapter_release();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            start$ext_adapter_release();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            resume$ext_adapter_release();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            pause$ext_adapter_release();
        } else if (event == Lifecycle.Event.ON_STOP) {
            stop$ext_adapter_release();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            destroy$ext_adapter_release();
        }
    }

    public void onStop() {
    }

    public void onViewHolderPrepared() {
    }

    public final JediViewHolderProxy getCurrentProxy$ext_adapter_release() {
        return this.currentProxy;
    }

    @Override // com.bytedance.jedi.ext.adapter.ViewHolderSubscriber
    public C0DWI getProxy() {
        return this.currentProxy;
    }

    public final void prepare$ext_adapter_release() {
        onViewHolderPrepared();
    }

    private final C0DWC getManager() {
        return getProvider$ext_adapter_release().LIZJ;
    }

    public final LifecycleOwner getHost() {
        return getParent$ext_adapter_release();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    private final LifecycleRegistry getLifecycleRegistry() {
        return (LifecycleRegistry) this.lifecycleRegistry$delegate.getValue();
    }

    private final void moveToResumed() {
        this.isResumed = true;
        getParent$ext_adapter_release().getLifecycle().addObserver(this);
    }

    private final void moveToStop() {
        getParent$ext_adapter_release().getLifecycle().removeObserver(this);
        moveToStopManually();
    }

    @Override // com.bytedance.jedi.ext.adapter.ViewHolderSubscriber, com.bytedance.jedi.arch.ISubscriber
    public LifecycleOwnerHolder getLifecycleOwnerHolder() {
        C0DWI proxy = getProxy();
        Intrinsics.checkNotNull(proxy, "null cannot be cast to non-null type com.bytedance.jedi.arch.LifecycleOwnerHolder");
        return proxy;
    }

    public final LifecycleOwner getParent$ext_adapter_release() {
        LifecycleOwner lifecycleOwner = this.parent;
        if (lifecycleOwner != null) {
            return lifecycleOwner;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parent");
        return null;
    }

    public final JediViewHolderProxyProvider getProvider$ext_adapter_release() {
        JediViewHolderProxyProvider jediViewHolderProxyProvider = this.provider;
        if (jediViewHolderProxyProvider != null) {
            return jediViewHolderProxyProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("provider");
        return null;
    }

    @Override // com.bytedance.jedi.ext.adapter.ViewHolderSubscriber, com.bytedance.jedi.arch.ISubscriber
    public ReceiverHolder<IReceiver> getReceiverHolder() {
        C0DWI proxy = getProxy();
        Intrinsics.checkNotNull(proxy, "null cannot be cast to non-null type com.bytedance.jedi.arch.ReceiverHolder<VH of com.bytedance.jedi.ext.adapter.ViewHolderSubscriber>");
        return proxy;
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public void attachToWindow() {
        super.attachToWindow();
        JediViewHolderProxy jediViewHolderProxy = this.currentProxy;
        if (jediViewHolderProxy != null && this == jediViewHolderProxy.b) {
            jediViewHolderProxy.c = false;
        }
        moveToResumedManually();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void create$ext_adapter_release() {
        if (!isItemOnCreateCalled()) {
            onCreate();
            getManager().LIZ(getLatestItemPositionInternal$ext_adapter_release(), true);
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public void detachFromWindow() {
        super.detachFromWindow();
        JediViewHolderProxy jediViewHolderProxy = this.currentProxy;
        if (jediViewHolderProxy != null && this == jediViewHolderProxy.b) {
            jediViewHolderProxy.c = true;
        }
        moveToStopManually();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pause$ext_adapter_release() {
        if (this.isResumed) {
            onPause();
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resume$ext_adapter_release() {
        if (this.isResumed) {
            onResume();
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
    }

    private final boolean isItemOnCreateCalled() {
        C0DWC manager = getManager();
        int latestItemPositionInternal$ext_adapter_release = getLatestItemPositionInternal$ext_adapter_release();
        if (latestItemPositionInternal$ext_adapter_release >= 0) {
            if (latestItemPositionInternal$ext_adapter_release < ((ArrayList) manager.LIZ).size()) {
                return ((Boolean) ((ArrayList) manager.LIZ).get(latestItemPositionInternal$ext_adapter_release)).booleanValue();
            }
            return false;
        }
        manager.getClass();
        return false;
    }

    private final void moveToResumedManually() {
        this.isResumed = true;
        int i = C0DWG.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 2) {
            if (i != 3) {
                return;
            }
            resume$ext_adapter_release();
        } else {
            start$ext_adapter_release();
            resume$ext_adapter_release();
        }
    }

    private final void moveToStopManually() {
        int i = C0DWG.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                stop$ext_adapter_release();
            }
        } else {
            pause$ext_adapter_release();
            stop$ext_adapter_release();
        }
        this.isResumed = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy$ext_adapter_release() {
        onDestroy();
        moveToStop();
        if (!fixLifecycleDispatch() || getLifecycleRegistry().getCurrentState() != Lifecycle.State.INITIALIZED) {
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void start$ext_adapter_release() {
        if (this.isResumed) {
            onStart();
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
            JediViewHolderProxy jediViewHolderProxy = this.currentProxy;
            if (jediViewHolderProxy != null && this == jediViewHolderProxy.b) {
                jediViewHolderProxy.a = false;
                jediViewHolderProxy.f = true;
                jediViewHolderProxy.getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void stop$ext_adapter_release() {
        if (this.isResumed) {
            onStop();
            getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            JediViewHolderProxy jediViewHolderProxy = this.currentProxy;
            if (jediViewHolderProxy != null && this == jediViewHolderProxy.b) {
                jediViewHolderProxy.a = false;
                jediViewHolderProxy.getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            }
        }
    }

    public final void setCurrentProxy$ext_adapter_release(JediViewHolderProxy jediViewHolderProxy) {
        this.currentProxy = jediViewHolderProxy;
    }

    private final void runResumed(Function0<Unit> function0) {
        if (this.isResumed) {
            function0.invoke();
        }
    }

    public final void setParent$ext_adapter_release(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<set-?>");
        this.parent = lifecycleOwner;
    }

    public final void setProvider$ext_adapter_release(JediViewHolderProxyProvider jediViewHolderProxyProvider) {
        Intrinsics.checkNotNullParameter(jediViewHolderProxyProvider, "<set-?>");
        this.provider = jediViewHolderProxyProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JediViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.lifecycleRegistry$delegate = LazyKt__LazyJVMKt.lazy(new Function0<LifecycleRegistry>() { // from class: com.bytedance.jedi.ext.adapter.JediViewHolder$lifecycleRegistry$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LifecycleRegistry invoke() {
                return new LifecycleRegistry(this.this$0);
            }
        });
    }

    private final void bindProxy(int i) {
        JediViewHolderProxy jediViewHolderProxy;
        JediViewHolderProxy jediViewHolderProxy2;
        JediViewHolderProxyProvider provider$ext_adapter_release = getProvider$ext_adapter_release();
        C0DWB c0dwb = provider$ext_adapter_release.LIZLLL;
        if (i >= 0) {
            if (i >= ((ArrayList) c0dwb.LIZIZ).size() || (jediViewHolderProxy = (JediViewHolderProxy) ((ArrayList) c0dwb.LIZIZ).get(i)) == null) {
            }
            jediViewHolderProxy2 = this.currentProxy;
            if (jediViewHolderProxy != jediViewHolderProxy2 && jediViewHolderProxy2 != null && this == jediViewHolderProxy2.b) {
                jediViewHolderProxy2.LIZ(getProvider$ext_adapter_release().LIZ, null);
            }
            jediViewHolderProxy.LIZ(getProvider$ext_adapter_release().LIZ, this);
        }
        c0dwb.getClass();
        jediViewHolderProxy = (JediViewHolderProxy) provider$ext_adapter_release.LIZIZ.invoke();
        provider$ext_adapter_release.LIZLLL.LIZIZ(i, jediViewHolderProxy);
        jediViewHolderProxy2 = this.currentProxy;
        if (jediViewHolderProxy != jediViewHolderProxy2) {
            jediViewHolderProxy2.LIZ(getProvider$ext_adapter_release().LIZ, null);
        }
        jediViewHolderProxy.LIZ(getProvider$ext_adapter_release().LIZ, this);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 viewModel1, Function1<? super S1, ? extends R> block) {
        Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withState(this, viewModel1, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Function1<? super PROP1, ? extends R> block) {
        Intrinsics.checkNotNullParameter(middleware1, "middleware1");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withSubstate(this, middleware1, block);
    }

    public final <VM extends JediViewModel<S>, S extends State> ReadOnlyProperty<Object, VM> provideViewModelDelegate(final KClass<VM> viewModelClass, final Function0<String> keyFactory, final Function1<? super S, ? extends S> argumentsAcceptor) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(keyFactory, "keyFactory");
        Intrinsics.checkNotNullParameter(argumentsAcceptor, "argumentsAcceptor");
        return (ReadOnlyProperty<Object, VM>) new ReadOnlyProperty<Object, JediViewModel<Object>>() { // from class: X.0DWQ
            @Override // kotlin.properties.ReadOnlyProperty
            public final JediViewModel<Object> getValue(Object obj, KProperty property) {
                Intrinsics.checkNotNullParameter(property, "property");
                C0DWI proxy = this.a.getProxy();
                if (proxy != null) {
                    LifecycleOwner lifecycleOwner = this.a;
                    if (lifecycleOwner instanceof ViewModelFactoryOwner) {
                        ViewModel viewModelLIZ = C0DWR.LIZ(((ViewModelFactoryOwner) lifecycleOwner).getViewModelFactory(), proxy.getStore()).LIZ(keyFactory.invoke(), JvmClassMappingKt.getJavaClass((KClass) viewModelClass));
                        KClass<JediViewModel<Object>> kClass = viewModelClass;
                        Function1<State, State> function1 = argumentsAcceptor;
                        JediViewModel<Object> jediViewModel = (JediViewModel) viewModelLIZ;
                        MiddlewareBinding middlewareBindingCreate = jediViewModel.getBindingFactory().create(JvmClassMappingKt.getJavaClass((KClass) kClass));
                        if (middlewareBindingCreate != null) {
                            middlewareBindingCreate.binding(jediViewModel);
                        }
                        jediViewModel.initialize(function1);
                        return jediViewModel;
                    }
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
                throw new IllegalStateException("proxy not bound to viewHolder yet");
            }
        };
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State> Disposable subscribe(JediViewModel<S> receiver, SubscriptionConfig<S> config, Function2<IReceiver, ? super S, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return ISubscriber.DefaultImpls.subscribe(this, receiver, config, subscriber);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> block) {
        Intrinsics.checkNotNullParameter(middleware1, "middleware1");
        Intrinsics.checkNotNullParameter(middleware2, "middleware2");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withSubstate(this, middleware1, middleware2, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, Function2<? super S1, ? super S2, ? extends R> block) {
        Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withState(this, viewModel1, viewModel2, block);
    }

    @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void bind(Object obj, int i, List<Object> list) {
        Pair pair;
        super.bind(obj, i, list);
        if (list == null || ((list instanceof Collection) && list.isEmpty())) {
            this.isResumed = true;
            moveToStop();
            bindProxy(i);
            moveToResumed();
        } else {
            for (Object obj2 : list) {
                Object second = null;
                if ((obj2 instanceof Pair) && (pair = (Pair) obj2) != null) {
                    second = pair.getSecond();
                }
                if (second == C318450CTo.LIZ) {
                    break;
                }
            }
            this.isResumed = true;
            moveToStop();
            bindProxy(i);
            moveToResumed();
        }
        onItemUpdated$ext_adapter_release(list);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, SubscriptionConfig<Tuple1<A>> config, Function2<IReceiver, ? super A, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return ISubscriber.DefaultImpls.selectSubscribe(this, receiver, prop1, config, subscriber);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, Function3<? super S1, ? super S2, ? super S3, ? extends R> block) {
        Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
        Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withState(this, viewModel1, viewModel2, viewModel3, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> block) {
        Intrinsics.checkNotNullParameter(middleware1, "middleware1");
        Intrinsics.checkNotNullParameter(middleware2, "middleware2");
        Intrinsics.checkNotNullParameter(middleware3, "middleware3");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withSubstate(this, middleware1, middleware2, middleware3, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, SubscriptionConfig<Tuple2<A, B>> config, Function3<IReceiver, ? super A, ? super B, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return ISubscriber.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, config, subscriber);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> block) {
        Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
        Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
        Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withState(this, viewModel1, viewModel2, viewModel3, viewModel4, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> block) {
        Intrinsics.checkNotNullParameter(middleware1, "middleware1");
        Intrinsics.checkNotNullParameter(middleware2, "middleware2");
        Intrinsics.checkNotNullParameter(middleware3, "middleware3");
        Intrinsics.checkNotNullParameter(middleware4, "middleware4");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withSubstate(this, middleware1, middleware2, middleware3, middleware4, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends Async<? extends T>> prop, SubscriptionConfig<Tuple1<Async<T>>> config, Function2<IReceiver, ? super Throwable, Unit> function2, Function1<IReceiver, Unit> function1, Function2<IReceiver, ? super T, Unit> function22) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(prop, "prop");
        Intrinsics.checkNotNullParameter(config, "config");
        return ISubscriber.DefaultImpls.asyncSubscribe(this, receiver, prop, config, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, SubscriptionConfig<Tuple3<A, B, C>> config, Function4<IReceiver, ? super A, ? super B, ? super C, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return ISubscriber.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, prop3, config, subscriber);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 viewModel1, VM2 viewModel2, VM3 viewModel3, VM4 viewModel4, VM5 viewModel5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> block) {
        Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel2");
        Intrinsics.checkNotNullParameter(viewModel3, "viewModel3");
        Intrinsics.checkNotNullParameter(viewModel4, "viewModel4");
        Intrinsics.checkNotNullParameter(viewModel5, "viewModel5");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withState(this, viewModel1, viewModel2, viewModel3, viewModel4, viewModel5, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware1, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> block) {
        Intrinsics.checkNotNullParameter(middleware1, "middleware1");
        Intrinsics.checkNotNullParameter(middleware2, "middleware2");
        Intrinsics.checkNotNullParameter(middleware3, "middleware3");
        Intrinsics.checkNotNullParameter(middleware4, "middleware4");
        Intrinsics.checkNotNullParameter(middleware5, "middleware5");
        Intrinsics.checkNotNullParameter(block, "block");
        return (R) ISubscriber.DefaultImpls.withSubstate(this, middleware1, middleware2, middleware3, middleware4, middleware5, block);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, SubscriptionConfig<Tuple4<A, B, C, D>> config, Function5<IReceiver, ? super A, ? super B, ? super C, ? super D, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return ISubscriber.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, prop3, prop4, config, subscriber);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> receiver, KProperty1<S, ? extends A> prop1, KProperty1<S, ? extends B> prop2, KProperty1<S, ? extends C> prop3, KProperty1<S, ? extends D> prop4, KProperty1<S, ? extends E> prop5, SubscriptionConfig<Tuple5<A, B, C, D, E>> config, Function6<IReceiver, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(prop3, "prop3");
        Intrinsics.checkNotNullParameter(prop4, "prop4");
        Intrinsics.checkNotNullParameter(prop5, "prop5");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        return ISubscriber.DefaultImpls.selectSubscribe(this, receiver, prop1, prop2, prop3, prop4, prop5, config, subscriber);
    }
}
