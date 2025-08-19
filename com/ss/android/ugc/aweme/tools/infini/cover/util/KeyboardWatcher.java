package com.ss.android.ugc.aweme.tools.infini.cover.util;

import X.InterfaceC1372720liV;
import X.InterfaceC1372730liW;
import X.InterfaceC1372740liX;
import android.app.Activity;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class KeyboardWatcher implements InterfaceC1372720liV {
    public final Activity LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public final HashSet<InterfaceC1372730liW> LIZLLL;

    public final void LIZ(InterfaceC1372730liW listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.add(listener);
    }

    @Override // X.InterfaceC1372720liV
    public final void keyBoardHide(int i) {
        Iterator<InterfaceC1372730liW> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LJII(i);
        }
    }

    @Override // X.InterfaceC1372720liV
    public final void keyBoardShow(int i) {
        this.LIZJ = i;
        Iterator<InterfaceC1372730liW> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onKeyboardShow(i);
        }
    }

    public KeyboardWatcher(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS860S0100000_29(this, 897));
        this.LIZLLL = new HashSet<>();
    }

    @Override // X.InterfaceC1372720liV
    public final void keyBoardModify(int i) {
        this.LIZJ += i;
        Iterator<InterfaceC1372730liW> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            InterfaceC1372730liW next = it.next();
            if (next instanceof InterfaceC1372740liX) {
                ((InterfaceC1372740liX) next).LJIIJJI(i);
            }
        }
    }
}
