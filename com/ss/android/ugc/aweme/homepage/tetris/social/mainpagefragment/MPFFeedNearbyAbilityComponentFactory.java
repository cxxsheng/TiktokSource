package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFFeedNearbyAbilityComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFeedNearbyAbilityComponentFactory LIZ;

    public static MPFFeedNearbyAbilityComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFeedNearbyAbilityComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFeedNearbyAbilityComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 3100;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFeedNearbyAbilityComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        LegouExperimentServiceDefault.LJIJJ().LJIIZILJ();
        return true;
    }
}
