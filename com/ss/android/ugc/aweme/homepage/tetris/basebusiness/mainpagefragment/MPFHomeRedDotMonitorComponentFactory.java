package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabDotCheckAB;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomeRedDotMonitorComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHomeRedDotMonitorComponentFactory LIZ;

    public static MPFHomeRedDotMonitorComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomeRedDotMonitorComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomeRedDotMonitorComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 38000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomeRedDotMonitorComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) TabDotCheckAB.LIZ.getValue()).booleanValue();
    }
}
