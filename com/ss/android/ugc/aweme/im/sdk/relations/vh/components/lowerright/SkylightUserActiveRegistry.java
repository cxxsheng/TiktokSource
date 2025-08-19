package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright;

import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightUserActiveRegistry implements SkylightComponentRegistry {
    public static volatile SkylightUserActiveRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightUserActiveRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightUserActiveRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightUserActiveRegistry();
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
        return new SkylightUserActiveComponent();
    }

    public SkylightUserActiveRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJ;
        this.LIZIZ = C1852430yCE.LIZJ;
    }
}
