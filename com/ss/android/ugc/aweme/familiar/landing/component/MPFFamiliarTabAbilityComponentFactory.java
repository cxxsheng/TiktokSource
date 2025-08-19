package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFFamiliarTabAbilityComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFamiliarTabAbilityComponentFactory LIZ;

    public static MPFFamiliarTabAbilityComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFamiliarTabAbilityComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFamiliarTabAbilityComponentFactory();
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
        return 2500;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFamiliarTabAbilityComponent();
    }
}
