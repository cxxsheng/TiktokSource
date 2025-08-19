package com.bytedance.locallife.pdp.container.view;

import X.C16UI;
import X.C16UJ;
import X.C16UM;
import X.InterfaceC20823316Ts;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.container.view.DefaultViewVisibilityDirector;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS2S0011000_25;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DefaultViewVisibilityDirector implements InterfaceC20823316Ts, Handler.Callback {
    public int b;
    public boolean e;
    public View h;
    public int j;
    public final C16UJ a = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16UJ
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                this.a.LJII();
                return;
            }
            Handler handlerLJI = this.a.LJI();
            final DefaultViewVisibilityDirector defaultViewVisibilityDirector = this.a;
            handlerLJI.post(new Runnable() { // from class: X.16UL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    defaultViewVisibilityDirector.LJII();
                }
            });
        }
    };
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 75));
    public final int c = 3;
    public final int f = 7;
    public final long d = 300;
    public final List<C16UI> i = new ArrayList();
    public final Map<C16UM, Integer> k = new LinkedHashMap();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LJFF(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final Handler LJI() {
        return (Handler) this.g.getValue();
    }

    public final void LJ() {
        ViewTreeObserver viewTreeObserver;
        AFLambdaS340S0000000_42.get$arr$(51);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
        QmiHandler.removeCallbacksAndMessages2(LJI(), null);
        View view = this.h;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.a);
        }
        this.h = null;
        this.b = 0;
        ((LinkedHashMap) this.k).clear();
        ((ArrayList) this.i).clear();
    }

    public final void LJII() {
        if (((ArrayList) this.i).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            C16UM c16um = ((C16UI) it.next()).LIZ;
            int indexInBody = c16um.getIndexInBody();
            if (c16um.LJIIL()) {
                int i = this.b;
                int i2 = 1;
                if (indexInBody != 0) {
                    i2 = 1 << indexInBody;
                }
                this.b = i | i2;
            }
        }
        Iterator it2 = ((ArrayList) this.i).iterator();
        while (it2.hasNext()) {
            C16UI c16ui = (C16UI) it2.next();
            C16UM c16um2 = c16ui.LIZ;
            if (LIZLLL(c16um2, null)) {
                c16um2.LJIIIIZZ();
                new ALambdaS567S0200000_42(c16um2, c16ui, 11);
                HostServiceUtilsKt.LJIIZILJ().LIZLLL();
                Integer num = (Integer) ((LinkedHashMap) this.k).get(c16um2);
                if (num != null) {
                    QmiHandler.removeMessages2(LJI(), num.intValue());
                }
                it2.remove();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16UJ] */
    public DefaultViewVisibilityDirector(int i) {
    }

    @Override // X.InterfaceC20823316Ts
    public final void LIZ(final C16UM targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(targetView);
        } else {
            LJI().post(new Runnable() { // from class: X.16UK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(targetView);
                }
            });
        }
    }

    public final void LIZJ(RecyclerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = view;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.a);
        }
        AFLambdaS340S0000000_42.get$arr$(50);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    public final boolean LJFF(Message msg) {
        C16UI c16ui;
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if ((obj instanceof C16UI) && (c16ui = (C16UI) obj) != null) {
            C16UM c16um = c16ui.LIZ;
            new ALambdaS873S0100000_42(c16ui, 105);
            HostServiceUtilsKt.LJIIZILJ().LIZLLL();
            this.k.remove(c16um);
            int indexInBody = c16um.getIndexInBody();
            int i2 = this.b;
            if (indexInBody == 0) {
                i = 1;
            } else {
                i = 1 << indexInBody;
            }
            this.b = i | i2;
            c16um.LJIIIIZZ();
            ((ArrayList) this.i).remove(c16ui);
            LJII();
            return true;
        }
        return false;
    }

    public final void LIZIZ(C16UM c16um) {
        boolean z;
        int i;
        if (this.e) {
            c16um.LJIIIIZZ();
            return;
        }
        boolean z2 = true;
        this.j++;
        int indexInBody = c16um.getIndexInBody();
        boolean zLJIIL = c16um.LJIIL();
        new ALambdaS2S0011000_25(indexInBody, zLJIIL, 0);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
        if (zLJIIL && indexInBody >= 0) {
            int i2 = this.b;
            if (indexInBody == 0) {
                i = 1;
            } else {
                i = 1 << indexInBody;
            }
            this.b = i2 | i;
            z = true;
        } else {
            z = false;
        }
        if (LIZLLL(c16um, Integer.valueOf(indexInBody))) {
            c16um.LJIIIIZZ();
            return;
        }
        c16um.LJIILLIIL();
        if (!z || !(!((ArrayList) this.i).isEmpty())) {
            z2 = false;
        }
        List<C16UI> list = this.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C16UI) it.next()).LIZ);
        }
        if (!arrayList.contains(c16um)) {
            C16UI c16ui = new C16UI(c16um, SystemClock.elapsedRealtime());
            ((ArrayList) this.i).add(c16ui);
            this.k.put(c16um, Integer.valueOf(this.j));
            LJI().sendMessageDelayed(Message.obtain(LJI(), this.j, c16ui), this.d);
        }
        if (z2) {
            LJII();
        }
    }

    public final boolean LIZLLL(C16UM c16um, Integer num) {
        int indexInBody;
        int i;
        if (num != null) {
            indexInBody = num.intValue();
        } else {
            indexInBody = c16um.getIndexInBody();
        }
        if (indexInBody < 0) {
            return true;
        }
        if (indexInBody >= this.c) {
            int i2 = this.b;
            int i3 = this.f;
            if ((i2 & i3) == i3) {
                return true;
            }
            return false;
        }
        int i4 = indexInBody + 1;
        if (i4 == 0) {
            i = 1;
        } else {
            i = (1 << i4) - 1;
        }
        if (i == (this.b & i)) {
            return true;
        }
        return false;
    }
}
