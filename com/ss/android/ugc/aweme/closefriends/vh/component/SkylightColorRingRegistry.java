package com.ss.android.ugc.aweme.closefriends.vh.component;

import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightColorRingRegistry implements SkylightComponentRegistry {
    public static volatile SkylightColorRingRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightColorRingRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightColorRingRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightColorRingRegistry();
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
    public final AbstractC1852350yC6 create() {
        return new SkylightColorRingComponent();
    }

    public SkylightColorRingRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJIIIZ;
        this.LIZIZ = C1852430yCE.LIZLLL;
    }
}
