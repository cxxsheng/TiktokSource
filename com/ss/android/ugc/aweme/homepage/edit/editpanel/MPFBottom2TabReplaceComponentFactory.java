package com.ss.android.ugc.aweme.homepage.edit.editpanel;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFBottom2TabReplaceComponentFactory implements IBaseComponentFactory {
    public static volatile MPFBottom2TabReplaceComponentFactory LIZ;

    public static MPFBottom2TabReplaceComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFBottom2TabReplaceComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFBottom2TabReplaceComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 42000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFBottom2TabReplaceComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJIILJJIL();
        return true;
    }
}
