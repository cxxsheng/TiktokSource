package com.ss.android.ugc.aweme.commercialize.feed.displayscheduler;

import X.C08OV;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C18RX;
import X.C18RY;
import X.C929260aBF;
import X.InterfaceC21326018Rb;
import Y.AObjectS181S0100000_44;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RemainingTimeScheduler implements InterfaceC21326018Rb {
    public final C146D LIZ;
    public long LIZIZ;
    public long LIZJ;
    public C1673740tY1 LIZLLL;
    public final Lazy LJ;
    public final ArrayList<C18RX> LJFF;
    public boolean LJI;
    public final AObjectS181S0100000_44 LJII;
    public final AObjectS181S0100000_44 LJIIIIZZ;

    public final long LIZIZ() {
        return (this.LIZIZ + System.currentTimeMillis()) - this.LIZJ;
    }

    @Override // X.InterfaceC21326018Rb
    public final long getProgress() {
        if (this.LJI) {
            return LIZIZ();
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21326018Rb
    public final void release() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C929260aBF> c1673830tYA2;
        C1673740tY1 c1673740tY1 = this.LIZLLL;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.j) != null) {
            c1673830tYA2.removeObserver(this.LJII);
        }
        C1673740tY1 c1673740tY12 = this.LIZLLL;
        if (c1673740tY12 != null && (c1673830tYA = c1673740tY12.d) != null) {
            c1673830tYA.removeObserver(this.LJIIIIZZ);
        }
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC21326018Rb
    public final void init() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C929260aBF> c1673830tYA2;
        Fragment fragment = this.LIZ.getFragment();
        if (fragment != null) {
            C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.LIZ.getFragment(), 6);
            this.LIZLLL = c1673740tY1LIZ;
            if (c1673740tY1LIZ != null && (c1673830tYA2 = c1673740tY1LIZ.j) != null) {
                c1673830tYA2.observe(fragment, this.LJII, false);
            }
            C1673740tY1 c1673740tY1 = this.LIZLLL;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.d) != null) {
                c1673830tYA.observe(fragment, this.LJIIIIZZ, false);
            }
        }
    }

    public RemainingTimeScheduler(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 214));
        this.LJFF = new ArrayList<>();
        this.LJII = new AObjectS181S0100000_44(this, 80);
        this.LJIIIIZZ = new AObjectS181S0100000_44(this, 79);
    }

    @Override // X.InterfaceC21326018Rb
    public final void LIZ(C18RY taskInfo) {
        C18RX c18rx;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        if ((taskInfo instanceof C18RX) && (c18rx = (C18RX) taskInfo) != null) {
            long jLongValue = c18rx.LIZ.invoke().longValue();
            if (LIZIZ() >= jLongValue) {
                if (this.LJI) {
                    c18rx.LIZIZ.invoke(Long.valueOf(getProgress()));
                }
            } else {
                this.LJFF.add(c18rx);
                if (this.LJI) {
                    ((Handler) this.LJ.getValue()).sendEmptyMessageDelayed(0, jLongValue - LIZIZ());
                }
            }
        }
    }
}
