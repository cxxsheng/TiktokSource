package com.ss.android.ugc.aweme.im.sdk.relations.vh.components.click;

import X.AbstractC1851610yAu;
import X.AbstractC1852350yC6;
import X.C1852040yBb;
import X.C1852430yCE;
import X.C1852440yCF;
import X.InterfaceC1852290yC0;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.OnlineListPrivacySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.vh.SkylightComponentRegistry;

/* loaded from: classes31.dex */
public final class SkylightConfigureClickRegistry implements SkylightComponentRegistry {
    public static volatile SkylightConfigureClickRegistry LIZJ;
    public final C1852440yCF LIZ;
    public final C1852430yCE LIZIZ;

    public static SkylightConfigureClickRegistry LIZIZ() {
        if (LIZJ == null) {
            synchronized (SkylightConfigureClickRegistry.class) {
                if (LIZJ == null) {
                    LIZJ = new SkylightConfigureClickRegistry();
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
        return new AbstractC1851610yAu<C1852040yBb>() { // from class: X.0yBG
            @Override // X.AbstractC1852350yC6
            public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
                return new C1852040yBb(c0bii);
            }

            @Override // X.AbstractC1852350yC6
            public final boolean LJJLL(C0BII c0bii) {
                Object obj;
                Object obj2;
                C1852870yCw c1852870yCw;
                C1852870yCw c1852870yCw2;
                boolean z = c0bii instanceof C1852870yCw;
                Object obj3 = null;
                if (z && (c1852870yCw2 = (C1852870yCw) c0bii) != null) {
                    obj = c1852870yCw2.LIZJ;
                } else {
                    obj = null;
                }
                if (!(obj instanceof IconInfo)) {
                    obj = null;
                }
                if (z && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                    obj2 = c1852870yCw.LIZJ;
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof OnlineListPrivacySetting) {
                    obj3 = obj2;
                }
                if (obj == null && obj3 == null) {
                    return false;
                }
                return true;
            }
        };
    }

    public SkylightConfigureClickRegistry() {
        C1852440yCF c1852440yCF = C1852440yCF.LIZJ;
        this.LIZ = C1852440yCF.LJI;
        this.LIZIZ = C1852430yCE.LIZLLL;
    }
}
