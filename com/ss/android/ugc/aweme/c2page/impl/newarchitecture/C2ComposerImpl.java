package com.ss.android.ugc.aweme.c2page.impl.newarchitecture;

import X.C0ME3;
import X.C1B4T;
import X.C1B8J;
import X.C471240ITf;
import X.C552020Le9;
import X.InterfaceC1231300i2P;
import X.InterfaceC2203121B4h;
import X.InterfaceC2205021BBp;
import X.InterfaceC471250ITg;
import X.InterfaceC534800KrT;
import X.InterfaceC551120Lch;
import X.InterfaceC551800Ldn;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.api.C2NitaViewTag;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.C2MonitorAction;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.ObjectHelperImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS170S0101000_26;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes42.dex */
public final class C2ComposerImpl implements InterfaceC1231300i2P, DefaultLifecycleObserver, InterfaceC551800Ldn, InterfaceC471250ITg, ByteXGenericLifecycleObserver {
    public final /* synthetic */ ObjectHelperImpl a;
    public final /* synthetic */ C471240ITf b;
    public final C2Scene c;
    public final Function3<C2FeedArguments.Builder, C0ME3, InterfaceC2205021BBp, Unit> d;
    public final Fragment e;
    public final LifecycleRegistry f;
    public final Lazy g;
    public final Lazy h;
    public C2FeedArguments i;
    public final Lazy j;
    public final Lazy k;
    public final C552020Le9 l;

    /* renamed from: m, reason: collision with root package name */
    public final C2StateContextImpl f8802m;
    public final List<C1B8J> n;
    public C2FeedMonitor o;
    public boolean p;

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> MODEL LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (MODEL) this.a.LIZIZ(key);
    }

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> void LIZLLL(MODEL value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.LIZLLL(value);
    }

    @Override // X.InterfaceC471250ITg
    public final void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.b.LJ(runnable);
    }

    @Override // X.InterfaceC551800Ldn
    public final <MODEL> MODEL LJII(Class<MODEL> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (MODEL) this.a.LJII(clazz);
    }

    @Override // X.InterfaceC551800Ldn
    public final void LJIIJ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.LJIIJ(value, key);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0ME3
    public final C2FeedArguments getArguments() {
        return this.i;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f;
    }

    @Override // X.C0ME3
    public final C2Scene getScene() {
        return this.c;
    }

    @Override // X.C0ME3
    public final C552020Le9 getViewContext() {
        return this.l;
    }

    @Override // X.C0ME3
    public final C2StateContextImpl y31() {
        return this.f8802m;
    }

    @Override // X.C0ME3
    public final Fragment getFragment() {
        return LJIIIZ();
    }

    public final C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> LJI() {
        return (C2FeedAbsFlow) this.k.getValue();
    }

    public final Fragment LJIIIZ() {
        return (Fragment) this.g.getValue();
    }

    @Override // X.C0ME3
    public final LifecycleCoroutineScope LLJIJIL() {
        return LifecycleOwnerKt.getLifecycleScope(LJIIIZ());
    }

    @Override // X.C0ME3
    public final Context getContext() {
        return LJIIIZ().getContext();
    }

    @Override // X.C0ME3
    public final InterfaceC2203121B4h getDataContext() {
        return (InterfaceC2203121B4h) this.j.getValue();
    }

    @Override // X.C0ME3
    public final C1B4T vl0() {
        Object objLJI = LJI();
        Intrinsics.checkNotNull(objLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.IC2RepositoryContext");
        return (C1B4T) objLJI;
    }

    @Override // X.InterfaceC1231280i2N
    public final void onDestroyView() {
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_DESTROY_VIEW, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJIL();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_DESTROY_VIEW, null);
        }
    }

    @Override // X.C0ME3
    public final <Component extends C1B8J> Component N20(KClass<Component> clazz) {
        C1B8J next;
        Component component;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<C1B8J> it = this.n.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!clazz.isInstance(next));
        if ((next instanceof C1B8J) && (component = (Component) next) != null) {
            return component;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.C0ME3
    public final <Component extends C1B8J> Component aU0(KClass<Component> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.n).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (clazz.isInstance(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1B8J)) {
            return null;
        }
        return (Component) next;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_CREATE, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJIJ();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_CREATE, null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_PAUSE, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJJ();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_PAUSE, null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_RESUME, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).onResume();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_RESUME, null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_START, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJJIFFI();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_START, null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_STOP, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJJII();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_STOP, null);
        }
    }

    @Override // X.InterfaceC1231280i2N
    public final void setUserVisibleHint(boolean z) {
        if (LJIIIZ().isAdded()) {
            Iterator<C1B8J> it = this.n.iterator();
            while (it.hasNext()) {
                it.next().setUserVisibleHint(z);
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_DESTROY, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).onDestroy();
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = null;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_DESTROY, null);
        }
        C471240ITf c471240ITf = this.b;
        if (!c471240ITf.c) {
            c471240ITf.c = true;
            if (c471240ITf.a != null) {
                TransmitHandler transmitHandler = c471240ITf.b;
                if (transmitHandler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("asyncHandler");
                    transmitHandler = null;
                }
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                PthreadHandlerThreadV2 pthreadHandlerThreadV22 = c471240ITf.a;
                if (pthreadHandlerThreadV22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("asyncThread");
                } else {
                    pthreadHandlerThreadV2 = pthreadHandlerThreadV22;
                }
                pthreadHandlerThreadV2.quitSafely();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x054a  */
    @Override // X.InterfaceC1231280i2N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r44) {
        /*
            Method dump skipped, instructions count: 1718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl.LIZ(android.content.Context):void");
    }

    public final void LJFF(FragmentManager fragmentManager, int i) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.replace(i, LJIIIZ());
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher
    public final <I extends InterfaceC534800KrT> void M70(I action, IDispatcher.EventType eventType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ALambdaS287S0300000_13 aLambdaS287S0300000_13 = new ALambdaS287S0300000_13(this, (C2ComposerImpl) action, eventType, (IDispatcher.EventType) 2);
        if (LJIIIZ().isAdded()) {
            aLambdaS287S0300000_13.invoke();
        }
    }

    @Override // X.InterfaceC1231280i2N
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2FeedMonitor c2FeedMonitor = this.o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.LIZIZ(C2MonitorAction.ON_VIEW_CREATED, System.currentTimeMillis());
        }
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJJIII(view, bundle);
        }
        C2FeedMonitor c2FeedMonitor2 = this.o;
        if (c2FeedMonitor2 != null) {
            c2FeedMonitor2.LIZLLL(C2MonitorAction.ON_VIEW_CREATED, null);
        }
    }

    public final View LJIIIIZZ(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        FragmentActivity activity = LJIIIZ().getActivity();
        Pair pair = new Pair(Integer.valueOf(R.layout.__res_0x7f0d10f3), C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag());
        if (this.i.LIZ.LIZIZ.LIZIZ.LIZJ && activity != null) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView((String) pair.getSecond())) {
                return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) nita.getNitaView((String) pair.getSecond()), ((Number) pair.getFirst()).intValue(), activity, false, 4, null);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, ((Number) pair.getFirst()).intValue(), viewGroup, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2ComposerImpl(Fragment customFragment, C2Scene scene, Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit> pageArgumentsBuilder) {
        this(3, scene, pageArgumentsBuilder);
        Intrinsics.checkNotNullParameter(customFragment, "customFragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pageArgumentsBuilder, "pageArgumentsBuilder");
        this.e = customFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2ComposerImpl(int i, C2Scene scene, Function3<? super C2FeedArguments.Builder, ? super C0ME3, ? super InterfaceC2205021BBp, Unit> pageArgumentsBuilder) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pageArgumentsBuilder, "pageArgumentsBuilder");
        this.a = new ObjectHelperImpl();
        this.b = new C471240ITf();
        this.c = scene;
        this.d = pageArgumentsBuilder;
        this.f = new LifecycleRegistry(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS170S0101000_26(i, this, 0));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 177));
        this.i = new C2FeedArguments();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 178));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 77));
        this.l = new C552020Le9();
        this.f8802m = new C2StateContextImpl(this);
        this.n = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.view.View] */
    @Override // X.InterfaceC1231280i2N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r14, android.view.ViewGroup r15, android.os.Bundle r16) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlinx.coroutines.CompletableJob] */
    @Override // X.C0ME3
    public final <I extends InterfaceC534800KrT> Job WE0(final KClass<I> eventKClass, final LifecycleOwner lifecycleOwner, final CoroutineDispatcher dispatcher, final Function1<? super I, Unit> block) {
        Intrinsics.checkNotNullParameter(eventKClass, "eventKClass");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(block, "block");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl$observeEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlinx.coroutines.Job] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String qualifiedName = eventKClass.getQualifiedName();
                objectRef.element = ((C2FeedArchViewModel) this.h.getValue()).Yk1(eventKClass, LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), dispatcher, block);
                C2FeedMonitor c2FeedMonitor = this.o;
                if (c2FeedMonitor != null) {
                    CoroutineDispatcher dispatcher2 = dispatcher;
                    String qualifiedName2 = Reflection.getOrCreateKotlinClass(block.getClass()).getQualifiedName();
                    Intrinsics.checkNotNullParameter(dispatcher2, "dispatcher");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observe_event, event: ");
                    sb.append(qualifiedName);
                    sb.append(",observer: ");
                    sb.append(qualifiedName2);
                    sb.append(", dispatcher: ");
                    sb.append(dispatcher2);
                    c2FeedMonitor.LJI(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        };
        if (LJIIIZ().isAdded()) {
            function0.invoke();
        }
        return (Job) objectRef.element;
    }
}
