package com.ss.android.ugc.aweme.homepage.controller;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomeControllerGuideComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHomeControllerGuideComponentFactory LIZ;

    public static MPFHomeControllerGuideComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomeControllerGuideComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomeControllerGuideComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 34000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomeControllerGuideComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return DefaultHomePageFlavorService.LJIJJ().LIZIZ();
    }
}
