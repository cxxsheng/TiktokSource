package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MADataCenterComponentFactory implements IBaseComponentFactory {
    public static volatile MADataCenterComponentFactory LIZ;

    public static MADataCenterComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MADataCenterComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MADataCenterComponentFactory();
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
        return 10000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MADataCenterComponent();
    }
}
