package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability;

import X.AbstractC2204171B8i;
import X.C0LRY;
import X.C1230330i0q;
import X.C1BBR;
import X.C1BCM;
import X.C1BCR;
import X.C1BJI;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobFMPPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 186));
    public boolean b = true;

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        C1BCR c1bcr = (C1BCR) this.a.getValue();
        if (c1bcr == null) {
            return;
        }
        if (!c1bcr.LJII && (C1BCM.LJIJ(aweme) || C1BCM.LJIILL(aweme) || C1BCM.LJI(aweme))) {
            getPageContext().M70(new C1230330i0q(C1BBR.LJ(this), true, this.b), IDispatcher.EventType.NONE);
            C1BCR c1bcr2 = (C1BCR) this.a.getValue();
            if (c1bcr2 != null) {
                c1bcr2.LJII = true;
            }
            this.b = false;
        }
        if (!c1bcr.LJIIIIZZ && !C1BCM.LJIJ(aweme) && !C1BCM.LJIILL(aweme) && !C1BCM.LJI(aweme)) {
            getPageContext().M70(new C1230330i0q(C1BBR.LJ(this), false, this.b), IDispatcher.EventType.NONE);
            C1BCR c1bcr3 = (C1BCR) this.a.getValue();
            if (c1bcr3 != null) {
                c1bcr3.LJIIIIZZ = true;
            }
            this.b = false;
            C1BJI.LIZ.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
            getPageContext().M70(new C0LRY(0), IDispatcher.EventType.NONE);
        }
    }
}
