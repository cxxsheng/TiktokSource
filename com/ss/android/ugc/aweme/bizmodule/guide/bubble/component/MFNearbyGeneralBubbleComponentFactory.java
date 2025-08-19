package com.ss.android.ugc.aweme.bizmodule.guide.bubble.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFNearbyGeneralBubbleComponentFactory implements IBaseComponentFactory {
    public static volatile MFNearbyGeneralBubbleComponentFactory LIZ;

    public static MFNearbyGeneralBubbleComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFNearbyGeneralBubbleComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFNearbyGeneralBubbleComponentFactory();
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
        return 7000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFNearbyGeneralBubbleComponent();
    }
}
