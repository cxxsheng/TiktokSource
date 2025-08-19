package com.bytedance.vcloud.iesnetworkpredictnative;

import X.AbstractC20007813Ab;
import X.AnonymousClass1392;
import X.C13A0;
import X.C13A1;

/* loaded from: classes36.dex */
public class IntelligentSpeedModelClient {
    public C13A1 component;

    public static class Holder {
        public static final IntelligentSpeedModelClient INSTANCE = new IntelligentSpeedModelClient();
    }

    public static IntelligentSpeedModelClient INSTANCE() {
        return Holder.INSTANCE;
    }

    public C13A1 component() {
        return this.component;
    }

    public void release() {
        C13A1 c13a1 = this.component;
        if (c13a1 != null) {
            AnonymousClass1392 anonymousClass1392 = c13a1.LIZJ;
            if (anonymousClass1392 != null) {
                AbstractC20007813Ab abstractC20007813Ab = (AbstractC20007813Ab) anonymousClass1392;
                abstractC20007813Ab.LIZLLL();
                abstractC20007813Ab.LIZIZ = null;
                abstractC20007813Ab.LJI = false;
            }
            c13a1.LIZ = 0;
            this.component = null;
        }
    }

    public C13A1 configurate(C13A0 c13a0) {
        C13A1 c13a1 = new C13A1(c13a0);
        this.component = c13a1;
        return c13a1;
    }
}
