package com.ss.android.ugc.aweme.text;

import X.C740580Sub;
import X.InterfaceC740680Sul;
import X.InterfaceC740690Sum;
import X.InterfaceC740750Sus;
import android.app.Activity;
import com.GlobalProxyLancet;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KeyboardWatcher implements InterfaceC740750Sus {
    public final Activity LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public final HashSet<InterfaceC740680Sul> LIZLLL;

    public final void LIZ() {
        C740580Sub c740580Sub = (C740580Sub) this.LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c740580Sub.LIZ.getViewTreeObserver(), c740580Sub.LJ);
        C740580Sub c740580Sub2 = (C740580Sub) this.LIZIZ.getValue();
        c740580Sub2.getClass();
        c740580Sub2.LIZLLL.add(this);
    }

    @Override // X.InterfaceC740750Sus
    public final void keyBoardHide(int i) {
        Iterator<InterfaceC740680Sul> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LJII(i);
        }
    }

    @Override // X.InterfaceC740750Sus
    public final void keyBoardShow(int i) {
        this.LIZJ = i;
        Iterator<InterfaceC740680Sul> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onKeyboardShow(i);
        }
    }

    public KeyboardWatcher(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS848S0100000_17(this, 359));
        this.LIZLLL = new HashSet<>();
    }

    @Override // X.InterfaceC740750Sus
    public final void keyBoardModify(int i) {
        this.LIZJ += i;
        Iterator<InterfaceC740680Sul> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            InterfaceC740680Sul next = it.next();
            if (next instanceof InterfaceC740690Sum) {
                ((InterfaceC740690Sum) next).LJIIJJI(i);
            }
        }
    }
}
