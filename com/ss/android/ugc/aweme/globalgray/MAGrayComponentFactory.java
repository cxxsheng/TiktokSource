package com.ss.android.ugc.aweme.globalgray;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAGrayComponentFactory implements IBaseComponentFactory {
    public static volatile MAGrayComponentFactory LIZ;

    public static MAGrayComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAGrayComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAGrayComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 14000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAGrayComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return DefaultHomepageCommonFlavorService.LJIILIIL().LJIIIIZZ();
    }
}
