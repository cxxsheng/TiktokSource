package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import X.C506660JnB;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public class BaseTransitionPresenter extends AbstractC1071370dsS {
    public final FragmentActivity h;
    public boolean i;
    public final int j;
    public final int k;
    public final OwnerViewModelLazy l;

    public boolean LJJJIL() {
        return false;
    }

    public void LJJJJJL() {
    }

    public int LJJJ() {
        return this.j;
    }

    public int LJJJI() {
        return this.k;
    }

    public void LJJJJIZL() {
        LJJIZ(0);
    }

    public final C1071660dsv LJJJJ() {
        return (C1071660dsv) this.l.getValue();
    }

    public void LJJJJI() {
        C1071660dsv c1071660dsvLJJJJ = LJJJJ();
        c1071660dsvLJJJJ.f = false;
        c1071660dsvLJJJJ.g.LJIIIIZZ(Unit.INSTANCE);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        LJJJJJL();
        LJJJJ().b.LIZLLL(getOwner(), new C506660JnB(new ALambdaS917S0100000_33(this, 78)));
        LJJJJ().c.LIZLLL(getOwner(), new C506660JnB(new ALambdaS917S0100000_33(this, 79)));
        LJJJJ().h.LIZLLL(getOwner(), new C506660JnB(new ALambdaS917S0100000_33(this, 80)));
    }

    public final void LJJIZ(int i) {
        int i2;
        int i3 = 0;
        if (i != 1) {
            if (i != 2) {
                i3 = R.anim.slide_in_right;
                i2 = R.anim.slide_out_right;
            } else {
                i2 = 0;
            }
        } else {
            i2 = R.anim.__res_0x7f0103b7;
        }
        this.h.finish();
        this.h.overridePendingTransition(i3, i2);
    }

    public BaseTransitionPresenter(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.h = activity;
        this.j = R.anim.slide_in_right;
        this.k = R.anim.slide_out_right;
        this.l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS864S0100000_33(this, 88), null);
    }
}
