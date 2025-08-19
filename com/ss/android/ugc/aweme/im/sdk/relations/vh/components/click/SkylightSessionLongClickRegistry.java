package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.click;

import X.AbstractC1851640yAx;
import X.AbstractC1852350yC6;
import X.C1852040yBb;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightSessionLongClickRegistry implements SkylightComponentRegistry {
    public static volatile SkylightSessionLongClickRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightSessionLongClickRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightSessionLongClickRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightSessionLongClickRegistry();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852440yCF getGroup() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final C1852430yCE getPriority() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final AbstractC1852350yC6<? extends InterfaceC1852290yC0> create() {
        return new AbstractC1851640yAx<C1852040yBb>() { // from class: X.0yBM
            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                return new C1852040yBb(c0bii);
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                C1852870yCw c1852870yCw;
                Object obj = null;
                if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw.LIZJ;
                }
                if ((obj instanceof RecommendFriendsInfo) && obj != null) {
                    return true;
                }
                return false;
            }
        };
    }

    public SkylightSessionLongClickRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJFF;
        this.LIZIZ = C1852430yCE.LIZJ;
    }
}
