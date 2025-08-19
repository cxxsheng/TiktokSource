package com.ss.android.ugc.aweme.discover.mixfeed.player.program;

import X.InterfaceC942950aXK;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSStatusListenerDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS13S0100200_22;
import kotlin.jvm.internal.ALambdaS198S1100000_22;
import kotlin.jvm.internal.ALambdaS19S0102000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SearchVSStatusListenerDelegate implements InterfaceC942950aXK {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(737));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(736));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(738));
    public boolean d;

    @Override // X.InterfaceC942950aXK
    public final void LIZIZ() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 661));
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZJ() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 663));
    }

    @Override // X.InterfaceC942950aXK
    public final void LJ() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 655));
    }

    @Override // X.InterfaceC942950aXK
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 652));
    }

    public final Set<InterfaceC942950aXK> LJI() {
        return (Set) this.a.getValue();
    }

    @Override // X.InterfaceC942950aXK
    public final void onBind() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 653));
    }

    @Override // X.InterfaceC942950aXK
    public final void onDestroy() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 654));
    }

    @Override // X.InterfaceC942950aXK
    public final void onFinish() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 656));
    }

    @Override // X.InterfaceC942950aXK
    public final void onFirstFrame() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 657));
    }

    @Override // X.InterfaceC942950aXK
    public final void onIdle() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 658));
    }

    @Override // X.InterfaceC942950aXK
    public final void onInit() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 659));
    }

    @Override // X.InterfaceC942950aXK
    public final void onPause() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 660));
    }

    @Override // X.InterfaceC942950aXK
    public final void onPlaying() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 662));
    }

    @Override // X.InterfaceC942950aXK
    public final void onStop() {
        LJIIIIZZ(new ALambdaS853S0100000_22(this, 664));
    }

    @Override // X.InterfaceC942950aXK
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LJIIIIZZ(new ALambdaS198S1100000_22(this, info, 11));
    }

    public final void LIZ(final InterfaceC942950aXK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (this.d) {
                ((Set) this.b.getValue()).add(listener);
                return;
            } else {
                LJI().add(listener);
                return;
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0aXL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchVSStatusListenerDelegate searchVSStatusListenerDelegate = this.a;
                InterfaceC942950aXK interfaceC942950aXK = listener;
                if (searchVSStatusListenerDelegate.d) {
                    ((Set) searchVSStatusListenerDelegate.b.getValue()).add(interfaceC942950aXK);
                } else {
                    searchVSStatusListenerDelegate.LJI().add(interfaceC942950aXK);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LJIIIIZZ(Function0<? extends T> function0) {
        this.d = true;
        T tInvoke = function0.invoke();
        this.d = false;
        if (!((Set) this.b.getValue()).isEmpty()) {
            Iterator it = ((Set) this.b.getValue()).iterator();
            while (it.hasNext()) {
                LJI().add(it.next());
            }
            ((Set) this.b.getValue()).clear();
        }
        if (true ^ ((Set) this.c.getValue()).isEmpty()) {
            Iterator it2 = ((Set) this.c.getValue()).iterator();
            while (it2.hasNext()) {
                LJI().remove(it2.next());
            }
            ((Set) this.c.getValue()).clear();
        }
        return tInvoke;
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZLLL(long j, long j2) {
        LJIIIIZZ(new ALambdaS13S0100200_22(this, j, j2, 1));
    }

    public final void LJII(int i, int i2) {
        LJIIIIZZ(new ALambdaS19S0102000_22(this, i, i2, 1));
    }

    @Override // X.InterfaceC942950aXK
    public final void LJIIL(final long j, final boolean z) {
        LJIIIIZZ(new Function0<List<? extends Unit>>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSStatusListenerDelegate$onSeek$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Unit> invoke() {
                Set<InterfaceC942950aXK> setLJI = this.this$0.LJI();
                long j2 = j;
                boolean z2 = z;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLJI, 10));
                Iterator<T> it = setLJI.iterator();
                while (it.hasNext()) {
                    ((InterfaceC942950aXK) it.next()).LJIIL(j2, z2);
                    arrayList.add(Unit.INSTANCE);
                }
                return arrayList;
            }
        });
    }
}
