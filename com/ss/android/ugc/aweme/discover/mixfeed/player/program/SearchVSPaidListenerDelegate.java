package com.ss.android.ugc.aweme.discover.mixfeed.player.program;

import X.InterfaceC942990aXO;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSPaidListenerDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SearchVSPaidListenerDelegate implements InterfaceC942990aXO {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(734));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(733));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(735));
    public boolean d;

    @Override // X.InterfaceC942990aXO
    public final void LIZ() {
        LIZLLL(new ALambdaS853S0100000_22(this, 650));
    }

    public final Set<InterfaceC942990aXO> LIZJ() {
        return (Set) this.a.getValue();
    }

    @Override // X.InterfaceC942990aXO
    public final void LJI() {
        LIZLLL(new ALambdaS853S0100000_22(this, 648));
    }

    @Override // X.InterfaceC942990aXO
    public final void LJIIJJI() {
        LIZLLL(new ALambdaS853S0100000_22(this, 649));
    }

    @Override // X.InterfaceC942990aXO
    public final void LJIILJJIL() {
        LIZLLL(new ALambdaS853S0100000_22(this, 651));
    }

    public final void LIZIZ(final InterfaceC942990aXO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (this.d) {
                ((Set) this.b.getValue()).add(listener);
                return;
            } else {
                LIZJ().add(listener);
                return;
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0aXN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchVSPaidListenerDelegate searchVSPaidListenerDelegate = this.a;
                InterfaceC942990aXO interfaceC942990aXO = listener;
                if (searchVSPaidListenerDelegate.d) {
                    ((Set) searchVSPaidListenerDelegate.b.getValue()).add(interfaceC942990aXO);
                } else {
                    searchVSPaidListenerDelegate.LIZJ().add(interfaceC942990aXO);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LIZLLL(Function0<? extends T> function0) {
        this.d = true;
        T tInvoke = function0.invoke();
        this.d = false;
        if (!((Set) this.b.getValue()).isEmpty()) {
            Iterator it = ((Set) this.b.getValue()).iterator();
            while (it.hasNext()) {
                LIZJ().add(it.next());
            }
            ((Set) this.b.getValue()).clear();
        }
        if (true ^ ((Set) this.c.getValue()).isEmpty()) {
            Iterator it2 = ((Set) this.c.getValue()).iterator();
            while (it2.hasNext()) {
                LIZJ().remove(it2.next());
            }
            ((Set) this.c.getValue()).clear();
        }
        return tInvoke;
    }
}
