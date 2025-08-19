package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAFloatWindowAdaptationComponentFactory implements IBaseComponentFactory {
    public static volatile MAFloatWindowAdaptationComponentFactory LIZ;

    public static MAFloatWindowAdaptationComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAFloatWindowAdaptationComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAFloatWindowAdaptationComponentFactory();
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
        return new MAFloatWindowAdaptationComponent();
    }
}
