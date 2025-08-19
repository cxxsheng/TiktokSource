package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.click;

import X.AbstractC1852350yC6;
import X.C1852430yCE;
import X.C1852440yCF;
import X.C198100im;
import X.C960590azm;
import X.C962640b35;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightCommonClickRegistry implements SkylightComponentRegistry {
    public static volatile SkylightCommonClickRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightCommonClickRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightCommonClickRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightCommonClickRegistry();
                }
            }
        }
        return LIZJ;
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
        return new SklightCommonClickComponent();
    }

    public SkylightCommonClickRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJII;
        this.LIZIZ = C1852430yCE.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.vh.SkylightComponentRegistry
    public final boolean LIZ() {
        C960590azm c960590azm = C962640b35.LIZ;
        if (!C962640b35.LIZIZ) {
            boolean z = C198100im.LIZ;
            if (!C198100im.LIZ) {
                return false;
            }
            return true;
        }
        return true;
    }
}
