package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card;

import X.C1686630tso;
import X.C1B93;
import X.C1B9A;
import X.C945360abD;
import X.InterfaceC2204151B8g;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2FeedFocusedViewHolder extends C2FeedBaseViewHolder implements C1B93 {
    public final C2Card i;
    public final Lazy j;

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        return String.valueOf(hashCode());
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        if (this.i.LJIJ().LIZ() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        View viewLJIJJLI;
        InterfaceC2204151B8g interfaceC2204151B8g = (InterfaceC2204151B8g) CollectionsKt___CollectionsKt.firstOrNull((List) this.j.getValue());
        if (interfaceC2204151B8g == null || (viewLJIJJLI = interfaceC2204151B8g.LJIJJLI()) == null) {
            return C945360abD.LIZ(this);
        }
        return viewLJIJJLI;
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        Object obj = this.i;
        if (obj instanceof InterfaceC2204151B8g) {
            if (((InterfaceC2204151B8g) obj).LJJIII()) {
                Iterator it = ((List) this.j.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC2204151B8g) it.next()).LJJIII()) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
        this.h.LJIJ().M70(new C1686630tso(), IDispatcher.EventType.NONE);
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Object obj = this.i;
        if (obj instanceof InterfaceC2204151B8g) {
            ((InterfaceC2204151B8g) obj).LJJZZI(contextState);
            Iterator it = ((List) this.j.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2204151B8g) it.next()).LJJZZI(contextState);
            }
        }
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        Object obj = this.i;
        if (obj instanceof InterfaceC2204151B8g) {
            ((InterfaceC2204151B8g) obj).LJJZZIII(contextState);
            Iterator it = ((List) this.j.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2204151B8g) it.next()).LJJZZIII(contextState);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedFocusedViewHolder(C2Card c2Card, View itemView, IC2DisplayListener displayListener) {
        super(c2Card, itemView, displayListener);
        Intrinsics.checkNotNullParameter(c2Card, "c2Card");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.i = c2Card;
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 294));
    }
}
