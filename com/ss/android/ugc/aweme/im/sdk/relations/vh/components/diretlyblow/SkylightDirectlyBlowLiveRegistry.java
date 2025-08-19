package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.diretlyblow;

import X.AbstractC1852350yC6;
import X.C1851760yB9;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightDirectlyBlowLiveRegistry implements SkylightComponentRegistry {
    public static volatile SkylightDirectlyBlowLiveRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightDirectlyBlowLiveRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightDirectlyBlowLiveRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightDirectlyBlowLiveRegistry();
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
        return new C1851760yB9();
    }

    public SkylightDirectlyBlowLiveRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJIIJJI;
        this.LIZIZ = C1852430yCE.LIZLLL;
    }
}
