package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live;

import X.InterfaceC20453814tx;
import X.RunnableC20453714tw;
import Y.ASListenerS29S0100000_41;
import android.graphics.Rect;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.IMLivePlayManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMLivePlayManager implements LifecycleObserver, ByteXGenericLifecycleObserver {
    public final RecyclerView a;
    public final Function0<Boolean> b;
    public boolean c;
    public final Lazy d;
    public HashMap<String, Room> e;
    public InterfaceC20453814tx f;
    public final List<InterfaceC20453814tx> g;
    public boolean h;
    public Boolean i;
    public final RunnableC20453714tw j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZLLL() {
        InterfaceC20453814tx interfaceC20453814tx = this.f;
        if (interfaceC20453814tx != null) {
            interfaceC20453814tx.stop();
        }
        this.c = false;
    }

    public final InterfaceC20453814tx LIZIZ() {
        ArrayList arrayList = (ArrayList) LIZ();
        InterfaceC20453814tx interfaceC20453814tx = null;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((Number) pair.getSecond()).floatValue() == 1.0f) {
                    interfaceC20453814tx = (InterfaceC20453814tx) pair.getFirst();
                }
            }
        }
        return interfaceC20453814tx;
    }

    public final List<Pair<InterfaceC20453814tx, Float>> LIZ() {
        int width;
        float f;
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[2];
        Rect rect = new Rect();
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
        }
        int height = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            width = recyclerView2.getWidth();
        } else {
            width = 0;
        }
        int i3 = width + i;
        int i4 = iArr[1];
        RecyclerView recyclerView3 = this.a;
        if (recyclerView3 != null) {
            height = recyclerView3.getHeight();
        }
        rect.set(i, i2, i3, i4 + height);
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            InterfaceC20453814tx interfaceC20453814tx = (InterfaceC20453814tx) it.next();
            Rect location = interfaceC20453814tx.getLocation();
            int iHeight = location.height();
            int i5 = location.bottom;
            int i6 = rect.bottom;
            float f2 = 1.0f;
            if (i5 > i6) {
                f = i6 - location.top;
            } else {
                int i7 = location.top;
                int i8 = rect.top;
                if (i7 >= i8) {
                    arrayList.add(new Pair(interfaceC20453814tx, Float.valueOf(f2)));
                } else {
                    f = i5 - i8;
                }
            }
            f2 = (f * 1.0f) / iHeight;
            arrayList.add(new Pair(interfaceC20453814tx, Float.valueOf(f2)));
        }
        return arrayList;
    }

    public final void LIZJ(InterfaceC20453814tx targetLiveCard) {
        Intrinsics.checkNotNullParameter(targetLiveCard, "targetLiveCard");
        if (this.b.invoke().booleanValue()) {
            LIZLLL();
            return;
        }
        if (!Intrinsics.areEqual(this.f, targetLiveCard) || !this.c) {
            LIZLLL();
            this.f = targetLiveCard;
            targetLiveCard.play();
            this.c = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.14tw] */
    public IMLivePlayManager(RecyclerView recyclerView, Function0<Boolean> isHalfScreen) {
        Intrinsics.checkNotNullParameter(isHalfScreen, "isHalfScreen");
        this.a = recyclerView;
        this.b = isHalfScreen;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(391));
        this.g = new ArrayList();
        this.j = new Runnable() { // from class: X.14tw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMLivePlayManager iMLivePlayManager = this.a;
                InterfaceC20453814tx interfaceC20453814txLIZIZ = iMLivePlayManager.LIZIZ();
                if (interfaceC20453814txLIZIZ != null) {
                    iMLivePlayManager.LIZJ(interfaceC20453814txLIZIZ);
                }
            }
        };
        ASListenerS29S0100000_41 aSListenerS29S0100000_41 = new ASListenerS29S0100000_41(this, 0);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(aSListenerS29S0100000_41);
        }
    }
}
