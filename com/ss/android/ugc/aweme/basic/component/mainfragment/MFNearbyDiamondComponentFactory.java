package com.ss.android.ugc.aweme.basic.component.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFNearbyDiamondComponentFactory implements IBaseComponentFactory {
    public static volatile MFNearbyDiamondComponentFactory LIZ;

    public static MFNearbyDiamondComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFNearbyDiamondComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFNearbyDiamondComponentFactory();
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
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFNearbyDiamondComponent();
    }
}
