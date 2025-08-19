package com.ss.android.ugc.aweme.closefriends.vh.component;

import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import X.C1852920yD1;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightColorRingClickRegistry implements SkylightComponentRegistry {
    public static volatile SkylightColorRingClickRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightColorRingClickRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightColorRingClickRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightColorRingClickRegistry();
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
        return new C1852920yD1();
    }

    public SkylightColorRingClickRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJI;
        this.LIZIZ = C1852430yCE.LJ;
    }
}
