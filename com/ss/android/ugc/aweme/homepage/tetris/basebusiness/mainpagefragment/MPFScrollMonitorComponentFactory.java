package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFScrollMonitorComponentFactory implements IBaseComponentFactory {
    public static volatile MPFScrollMonitorComponentFactory LIZ;

    public static MPFScrollMonitorComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFScrollMonitorComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFScrollMonitorComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 45000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFScrollMonitorComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return DefaultHomePageFlavorService.LJIJJ().LJIJ();
    }
}
