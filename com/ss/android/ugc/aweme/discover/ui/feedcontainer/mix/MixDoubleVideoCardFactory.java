package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC870180Xy9;
import X.C867130XtE;

/* loaded from: classes15.dex */
public final class MixDoubleVideoCardFactory extends AbstractC870180Xy9 {
    public static volatile MixDoubleVideoCardFactory LJ;
    public final boolean LIZLLL;

    public static MixDoubleVideoCardFactory LIZIZ() {
        if (LJ == null) {
            synchronized (MixDoubleVideoCardFactory.class) {
                if (LJ == null) {
                    LJ = new MixDoubleVideoCardFactory();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC870180Xy9
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public MixDoubleVideoCardFactory() {
        super("2534528", C867130XtE.f2478X);
        this.LIZLLL = true;
    }
}
