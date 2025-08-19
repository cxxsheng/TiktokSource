package com.ss.android.ugc.aweme.miniluna.vip.view;

import X.C1885650z3o;
import X.C1B06;
import android.animation.Animator;
import android.view.View;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes42.dex */
public abstract class Popup {
    public volatile boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 864));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 861));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 862));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 863));
    public final int LJFF = 17;
    public final C1B06 LJI = new C1B06();

    public abstract long LIZ();

    public abstract int LIZLLL();

    public int LJFF() {
        return 0;
    }

    public abstract int LJII();

    public abstract Animator LJIIIIZZ(boolean z);

    public abstract Animator LJIIIZ();

    public abstract C1885650z3o LJIIJ();

    public int LIZJ() {
        return this.LJFF;
    }

    public final View LJI() {
        return (View) this.LIZIZ.getValue();
    }

    public final Animator LIZIZ() {
        EnsureManager.ensureTrue(this.LIZ, "You should call `view` before call `exitAnimator`");
        if (LJI().getParent() == null && LJI().isAttachedToWindow()) {
            return null;
        }
        return (Animator) this.LIZLLL.getValue();
    }

    public final Animator LJ() {
        EnsureManager.ensureTrue(this.LIZ, "You should call `view` before call `hideAnimator`");
        if (LJI().getParent() == null && LJI().isAttachedToWindow()) {
            return null;
        }
        return (Animator) this.LJ.getValue();
    }
}
