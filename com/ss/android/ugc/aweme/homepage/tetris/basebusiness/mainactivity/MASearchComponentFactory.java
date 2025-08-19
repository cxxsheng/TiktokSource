package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MASearchComponentFactory implements IBaseComponentFactory {
    public static volatile MASearchComponentFactory LIZ;

    public static MASearchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MASearchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MASearchComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 12000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MASearchComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomepageCommonFlavorService.LJIILIIL().LJIIIZ();
        return true;
    }
}
