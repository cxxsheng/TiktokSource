package com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems;

import X.AbstractC767830TxS;
import X.C1395270mIs;
import X.C767920Txb;
import X.InterfaceC767910Txa;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class AbsUnifyEditorFunctionalItem {
    public final InterfaceC767910Txa a;
    public C767920Txb b;
    public ItemState c;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract CharSequence LJ();

    public abstract int LJFF();

    public abstract AbstractC767830TxS LJII();

    public abstract int LJIIIIZZ();

    public abstract boolean LJIIIZ();

    public void LIZLLL() {
        LIZIZ();
    }

    public final float LJI() {
        ItemState itemState = this.c;
        if (itemState != ItemState.STATE_DISABLE && itemState != ItemState.STATE_DISABLE_ON) {
            return 1.0f;
        }
        return 0.5f;
    }

    public final void LIZJ() {
        C767920Txb c767920Txb = new C767920Txb(LJII(), LJFF(), LJIIIIZZ(), LJ(), LJIIIZ(), this.c, LJI());
        if (Intrinsics.areEqual(c767920Txb, this.b)) {
            return;
        }
        this.b = c767920Txb;
        C1395270mIs.LIZJ(0L, new ALambdaS543S0200000_18(this, c767920Txb, 88));
    }

    public AbsUnifyEditorFunctionalItem(InterfaceC767910Txa container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = container;
        this.c = ItemState.STATE_ACTIVE;
    }

    public final void LJIIJ(ItemState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.c = state;
        LIZJ();
    }
}
