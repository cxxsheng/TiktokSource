package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import X.AbstractC892640YtH;
import X.C893560Yul;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC889820Yoj;
import X.InterfaceC889970Yoy;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FeedbackEntranceAbility extends AbstractC892640YtH implements InterfaceC887450Yku {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 958));

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "FeedbackEntranceAbility";
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.c.getValue();
    }

    public final C893560Yul LJIILL() {
        if (LJIIJ() != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            Intrinsics.checkNotNull(interfaceC889820YojLJIIJ);
            InterfaceC889970Yoy interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
            Intrinsics.checkNotNull(interfaceC889970YoyLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
            return (C893560Yul) interfaceC889970YoyLIZJ;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }
}
