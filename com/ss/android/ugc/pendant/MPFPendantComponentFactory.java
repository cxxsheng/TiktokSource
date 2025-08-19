package com.ss.android.ugc.pendant;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPendantComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPendantComponentFactory LIZ;

    public static MPFPendantComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPendantComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPendantComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 43000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPendantComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJIILIIL();
        return true;
    }
}
