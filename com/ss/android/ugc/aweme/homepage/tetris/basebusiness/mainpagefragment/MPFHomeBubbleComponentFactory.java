package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomeBubbleComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHomeBubbleComponentFactory LIZ;

    public static MPFHomeBubbleComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomeBubbleComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomeBubbleComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 20000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomeBubbleComponent();
    }
}
