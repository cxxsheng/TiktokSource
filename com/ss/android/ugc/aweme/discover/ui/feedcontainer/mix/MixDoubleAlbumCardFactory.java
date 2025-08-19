package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC870180Xy9;
import X.C867050Xt6;

/* loaded from: classes15.dex */
public final class MixDoubleAlbumCardFactory extends AbstractC870180Xy9 {
    public static volatile MixDoubleAlbumCardFactory LJ;
    public final boolean LIZLLL;

    public static MixDoubleAlbumCardFactory LIZIZ() {
        if (LJ == null) {
            synchronized (MixDoubleAlbumCardFactory.class) {
                if (LJ == null) {
                    LJ = new MixDoubleAlbumCardFactory();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC870180Xy9
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public MixDoubleAlbumCardFactory() {
        super("7082624", C867050Xt6.V0);
        this.LIZLLL = true;
    }
}
