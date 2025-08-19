package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability;

import X.AbstractC2204171B8i;
import X.C0ME7;
import X.C1B63;
import X.C1B8N;
import X.C1BBI;
import X.C1BBR;
import X.C2204461B9l;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.ClientShowV2Type;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.CardShowMobVM;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobFeedClientShowV2Presenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 187));

    public final boolean LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C2Scene[]{C2Scene.HOMEPAGE_SQUARE, C2Scene.HOMEPAGE_HANGOUT}).contains(getPageContext().getScene());
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        super.onCardClick();
        if (LIZ()) {
            Object value = this.a.getValue();
            C1B63 c1b63 = getPageContext().getViewContext().LIZ;
            ClientShowV2Type clientShowV2Type = ClientShowV2Type.CLICK;
            value.getClass();
            CardShowMobVM.bl1(c1b63, clientShowV2Type);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (LIZ() && getPageContext().y31().LIZLLL()) {
            final C1BBI c1bbiLJ = C1BBR.LJ(this);
            final C2204461B9l c2204461B9l = (C2204461B9l) getCardContext().LJII(C2204461B9l.class);
            if (getPageContext().getArguments().LIZJ.b) {
                C1B8N.LIZ(getPageContext(), new Runnable() { // from class: X.1BC8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MobEventsKt.LJIIJ(c1bbiLJ, ClientShowV2Type.SHOW, C0ME7.LIZIZ(1.0f), c2204461B9l);
                    }
                });
            } else {
                MobEventsKt.LJIIJ(c1bbiLJ, ClientShowV2Type.SHOW, C0ME7.LIZIZ(1.0f), c2204461B9l);
            }
        }
    }
}
