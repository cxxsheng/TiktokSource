package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFGuideComponentFactory implements IBaseComponentFactory {
    public static volatile MPFGuideComponentFactory LIZ;

    public static MPFGuideComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFGuideComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFGuideComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 24000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFGuideComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJI();
        return true;
    }
}
