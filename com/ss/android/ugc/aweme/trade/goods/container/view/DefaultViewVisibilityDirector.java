package com.ss.android.ugc.aweme.trade.goods.container.view;

import X.C16V5;
import X.C16V6;
import X.C16V9;
import X.InterfaceC20823416Tt;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.trade.goods.container.view.DefaultViewVisibilityDirector;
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
public final class DefaultViewVisibilityDirector implements InterfaceC20823416Tt, Handler.Callback {
    public int b;
    public boolean e;
    public View h;
    public int j;
    public final C16V6 a = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.16V6
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                this.a.LJII();
                return;
            }
            Handler handlerLJI = this.a.LJI();
            final DefaultViewVisibilityDirector defaultViewVisibilityDirector = this.a;
            handlerLJI.post(new Runnable() { // from class: X.16V8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    defaultViewVisibilityDirector.LJII();
                }
            });
        }
    };
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 379));
    public final int c = 3;
    public final int f = 7;
    public final long d = 300;
    public final List<C16V5> i = new ArrayList();
    public final Map<C16V9, Integer> k = new LinkedHashMap();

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
        AFLambdaS340S0000000_42.get$arr$(334);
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
            C16V9 c16v9 = ((C16V5) it.next()).LIZ;
            int indexInBody = c16v9.getIndexInBody();
            if (c16v9.LJIIL()) {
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
            C16V5 c16v5 = (C16V5) it2.next();
            C16V9 c16v92 = c16v5.LIZ;
            if (LIZLLL(c16v92, null)) {
                c16v92.LJIIIIZZ();
                new ALambdaS567S0200000_42(c16v92, c16v5, 54);
                Integer num = (Integer) ((LinkedHashMap) this.k).get(c16v92);
                if (num != null) {
                    QmiHandler.removeMessages2(LJI(), num.intValue());
                }
                it2.remove();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16V6] */
    public DefaultViewVisibilityDirector(int i) {
    }

    @Override // X.InterfaceC20823416Tt
    public final void LIZ(final C16V9 targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(targetView);
        } else {
            LJI().post(new Runnable() { // from class: X.16V7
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
        AFLambdaS340S0000000_42.get$arr$(333);
    }

    public final boolean LJFF(Message msg) {
        C16V5 c16v5;
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if ((obj instanceof C16V5) && (c16v5 = (C16V5) obj) != null) {
            C16V9 c16v9 = c16v5.LIZ;
            new ALambdaS873S0100000_42(c16v5, 600);
            this.k.remove(c16v9);
            int indexInBody = c16v9.getIndexInBody();
            int i2 = this.b;
            if (indexInBody == 0) {
                i = 1;
            } else {
                i = 1 << indexInBody;
            }
            this.b = i | i2;
            c16v9.LJIIIIZZ();
            ((ArrayList) this.i).remove(c16v5);
            LJII();
            return true;
        }
        return false;
    }

    public final void LIZIZ(C16V9 c16v9) {
        boolean z;
        int i;
        if (this.e) {
            c16v9.LJIIIIZZ();
            return;
        }
        boolean z2 = true;
        this.j++;
        int indexInBody = c16v9.getIndexInBody();
        boolean zLJIIL = c16v9.LJIIL();
        new ALambdaS2S0011000_25(indexInBody, zLJIIL, 1);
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
        if (LIZLLL(c16v9, Integer.valueOf(indexInBody))) {
            c16v9.LJIIIIZZ();
            return;
        }
        c16v9.LJIILLIIL();
        if (!z || !(!((ArrayList) this.i).isEmpty())) {
            z2 = false;
        }
        List<C16V5> list = this.i;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((C16V5) it.next()).LIZ);
        }
        if (!arrayList.contains(c16v9)) {
            C16V5 c16v5 = new C16V5(c16v9, SystemClock.elapsedRealtime());
            ((ArrayList) this.i).add(c16v5);
            this.k.put(c16v9, Integer.valueOf(this.j));
            LJI().sendMessageDelayed(Message.obtain(LJI(), this.j, c16v5), this.d);
        }
        if (z2) {
            LJII();
        }
    }

    public final boolean LIZLLL(C16V9 c16v9, Integer num) {
        int indexInBody;
        int i;
        if (num != null) {
            indexInBody = num.intValue();
        } else {
            indexInBody = c16v9.getIndexInBody();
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
