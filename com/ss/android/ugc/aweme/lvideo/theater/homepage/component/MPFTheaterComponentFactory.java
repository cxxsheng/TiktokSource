package com.ss.android.ugc.aweme.lvideo.theater.homepage.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFTheaterComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTheaterComponentFactory LIZ;

    public static MPFTheaterComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTheaterComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTheaterComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 18000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFTheaterComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return LVTServiceImpl.LJJI().LJIILLIIL();
    }
}
