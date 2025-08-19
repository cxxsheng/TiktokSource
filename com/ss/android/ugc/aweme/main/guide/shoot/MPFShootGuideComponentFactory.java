package com.ss.android.ugc.aweme.main.guide.shoot;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFShootGuideComponentFactory implements IBaseComponentFactory {
    public static volatile MPFShootGuideComponentFactory LIZ;

    public static MPFShootGuideComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFShootGuideComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFShootGuideComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 25000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFShootGuideComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJFF();
        return true;
    }
}
