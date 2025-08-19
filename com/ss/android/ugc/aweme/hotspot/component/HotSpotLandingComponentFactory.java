package com.ss.android.ugc.aweme.hotspot.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class HotSpotLandingComponentFactory implements IBaseComponentFactory {
    public static volatile HotSpotLandingComponentFactory LIZ;

    public static HotSpotLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HotSpotLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HotSpotLandingComponentFactory();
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
        return 3400;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HotSpotLandingComponent();
    }
}
