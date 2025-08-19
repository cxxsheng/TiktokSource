package com.ss.android.ugc.aweme.search.dynamic.core;

import X.C893390YuU;
import X.C893570Yum;
import X.C893660Yuv;
import X.InterfaceC890160YpH;
import X.InterfaceC892650YtI;
import X.InterfaceC893320YuN;
import X.InterfaceC893430YuY;
import X.InterfaceC893460Yub;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DynamicDocument extends DynamicContext implements ComponentCallbacks, InterfaceC893460Yub, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int n = 0;
    public final C893390YuU c;
    public final InterfaceC892650YtI d;
    public final C893570Yum e;
    public final Lazy f;
    public InterfaceC893320YuN g;
    public DocumentStatusManager h;
    public final InterfaceC890160YpH i;
    public boolean j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12105m;

    static {
        new C893660Yuv();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final CopyOnWriteArrayList<Object> LIZJ() {
        return (CopyOnWriteArrayList) this.f.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        InterfaceC893430YuY interfaceC893430YuYLJFF;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.l) {
            context.registerComponentCallbacks(this);
            this.l = true;
        }
        InterfaceC892650YtI interfaceC892650YtI = this.d;
        if (interfaceC892650YtI != null && (interfaceC893430YuYLJFF = interfaceC892650YtI.LJFF()) != null) {
            interfaceC893430YuYLJFF.LJIIJJI(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        InterfaceC893430YuY interfaceC893430YuYLJFF;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.l) {
            context.unregisterComponentCallbacks(this);
            ((List) this.k.getValue()).clear();
            this.l = false;
        }
        InterfaceC892650YtI interfaceC892650YtI = this.d;
        if (interfaceC892650YtI != null && (interfaceC893430YuYLJFF = interfaceC892650YtI.LJFF()) != null) {
            interfaceC893430YuYLJFF.LJIJI(this);
        }
        ((List) this.f12105m.getValue()).clear();
    }

    public final void LIZLLL(Object obj) {
        if (obj != null && !LIZJ().contains(obj)) {
            LIZJ().add(obj);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator it = ((List) this.k.getValue()).iterator();
        while (it.hasNext()) {
            ComponentCallbacks componentCallbacks = (ComponentCallbacks) ((Reference) it.next()).get();
            if (componentCallbacks != null) {
                componentCallbacks.onConfigurationChanged(newConfig);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicDocument(Context context, C893390YuU config) {
        Lifecycle lifecycle;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.c = config;
        LifecycleOwner lifecycleOwner = config.LJIIIZ;
        if ((lifecycleOwner != null || (lifecycleOwner = config.LJIIJ) != null) && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        if (config.LJIIIIZZ) {
            AnnieX.INSTANCE.ensureLynxInitialized(context);
        }
        this.d = config.LJIIJJI;
        C893570Yum c893570Yum = config.LJII;
        this.e = c893570Yum == null ? C893660Yuv.LIZ(config.LIZIZ, ThreadStrategyForRendering.PART_ON_LAYOUT) : c893570Yum;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(460));
        this.g = config.LJIJ.invoke(this);
        this.h = config.LJIIL.invoke(this);
        this.i = config.LIZLLL.invoke(this);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(880));
        this.f12105m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(518));
    }

    @Override // X.InterfaceC893460Yub
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Iterator it = ((List) this.f12105m.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC893460Yub) it.next()).onSizeChanged(i, i2, i3, i4);
        }
    }
}
