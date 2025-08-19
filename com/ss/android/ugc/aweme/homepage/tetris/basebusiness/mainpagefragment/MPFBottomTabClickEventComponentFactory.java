package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFBottomTabClickEventComponentFactory implements IBaseComponentFactory {
    public static volatile MPFBottomTabClickEventComponentFactory LIZ;

    public static MPFBottomTabClickEventComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFBottomTabClickEventComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFBottomTabClickEventComponentFactory();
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
        return 15000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFBottomTabClickEventComponent();
    }
}
