package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC870180Xy9;
import X.C866820Xsj;

/* loaded from: classes15.dex */
public final class MixDoubleXiGuaCardFactory extends AbstractC870180Xy9 {
    public static volatile MixDoubleXiGuaCardFactory LJ;
    public final boolean LIZLLL;

    public static MixDoubleXiGuaCardFactory LIZIZ() {
        if (LJ == null) {
            synchronized (MixDoubleXiGuaCardFactory.class) {
                if (LJ == null) {
                    LJ = new MixDoubleXiGuaCardFactory();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC870180Xy9
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public MixDoubleXiGuaCardFactory() {
        super("6892416", C866820Xsj.Z);
        this.LIZLLL = true;
    }
}
