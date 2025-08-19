package com.ss.android.ugc.aweme.familiar.landing.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFFeedFamiliarAbilityComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFeedFamiliarAbilityComponentFactory LIZ;

    public static MPFFeedFamiliarAbilityComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFeedFamiliarAbilityComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFeedFamiliarAbilityComponentFactory();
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
        return 2800;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFeedFamiliarAbilityComponent();
    }
}
