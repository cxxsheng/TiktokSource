package com.ss.android.ugc.aweme.pad_impl.business.tab;

import X.C0O4J;
import X.C2396821IlR;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes42.dex */
public final class MPFPadBottomControlComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPadBottomControlComponentFactory LIZ;

    public static MPFPadBottomControlComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPadBottomControlComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPadBottomControlComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 13000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPadBottomControlComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        if (C2396821IlR.LIZIZ.LJIJJLI() != 0) {
            return true;
        }
        return false;
    }
}
