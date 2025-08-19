package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C2204161B8h;
import X.InterfaceC2204201B8l;
import X.InterfaceC534800KrT;
import X.InterfaceC551800Ldn;
import android.view.View;
import androidx.collection.RenamedArraySet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.ObjectHelperImpl;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public final class C2CardContext implements IDispatcher, InterfaceC551800Ldn, LifecycleOwner, ByteXGenericLifecycleObserver {
    public final /* synthetic */ ObjectHelperImpl a;
    public final C2Card b;
    public final C0ME3 c;
    public final C2204161B8h d;
    public final Lazy e;
    public Function0<Integer> f;
    public Function0<Integer> g;
    public Function0<Integer> h;
    public Function0<Long> i;
    public String j;
    public View k;
    public Aweme l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Float> f8796m;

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
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy(lifecycleOwner);
        }
    }

    public final int LIZ() {
        return this.g.invoke().intValue();
    }

    public final CardConfig LJ() {
        return this.c.getArguments().LIZIZ;
    }

    public final int LJI() {
        return this.h.invoke().intValue();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return (Lifecycle) this.e.getValue();
    }

    public final int LJFF() {
        Integer numInvoke = this.f.invoke();
        if (numInvoke != null) {
            return numInvoke.intValue();
        }
        return 0;
    }

    public final <PRESENTER extends AbstractC2204171B8i> PRESENTER LJIIIIZZ(KClass<PRESENTER> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (PRESENTER) this.b.LJJIJL(clazz);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy(LifecycleOwner lifecycleOwner) {
        ((Map) this.a.a.getValue()).clear();
        ((LifecycleRegistry) this.e.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.d.a.clear();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher
    public final <I extends InterfaceC534800KrT> void M70(I action, IDispatcher.EventType eventType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.d.M70(action, eventType);
    }

    public final <EVENT extends InterfaceC534800KrT> void LJIIIZ(KClass<? extends EVENT> clazz, final Function1<? super EVENT, Unit> consumer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C2204161B8h c2204161B8h = this.d;
        Object obj = new InterfaceC2204201B8l<EVENT>() { // from class: X.1B8j
            /* JADX WARN: Incorrect types in method signature: (TEVENT;)V */
            @Override // X.InterfaceC2204201B8l
            public void onEvent(InterfaceC534800KrT action) {
                Intrinsics.checkNotNullParameter(action, "action");
                consumer.invoke(action);
            }
        };
        c2204161B8h.getClass();
        RenamedArraySet renamedArraySet = c2204161B8h.a.get(clazz);
        if (renamedArraySet == null) {
            renamedArraySet = new RenamedArraySet(0);
            c2204161B8h.a.put(clazz, renamedArraySet);
        }
        renamedArraySet.add(obj);
    }

    public C2CardContext(C2Card card, C0ME3 pageContext) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.a = new ObjectHelperImpl();
        this.b = card;
        this.c = pageContext;
        this.d = new C2204161B8h();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 165));
        this.e = lazy;
        ((LifecycleRegistry) lazy.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.f = AFLambdaS323S0000000_25.get$arr$(168);
        this.g = AFLambdaS323S0000000_25.get$arr$(166);
        this.h = AFLambdaS323S0000000_25.get$arr$(167);
        this.i = AFLambdaS333S0000000_35.get$arr$(98);
        this.j = "unknown";
        this.f8796m = AFLambdaS317S0000000_19.get$arr$(392);
    }
}
