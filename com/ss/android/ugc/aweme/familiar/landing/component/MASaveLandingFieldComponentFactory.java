package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MASaveLandingFieldComponentFactory implements IBaseComponentFactory {
    public static volatile MASaveLandingFieldComponentFactory LIZ;

    public static MASaveLandingFieldComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MASaveLandingFieldComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MASaveLandingFieldComponentFactory();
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
        return 9000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MASaveLandingFieldComponent();
    }
}
