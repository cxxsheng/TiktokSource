package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C0O4J;
import com.ss.android.ugc.aweme.homepage.experiment.HomeActivityLottieEffectControlExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFTabLottieComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTabLottieComponentFactory LIZ;

    public static MPFTabLottieComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTabLottieComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTabLottieComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 49000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFTabLottieComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        if (!HomeTabLottiePreloadExp.LIZ() && !HomeTabLottieHambOptExp.LIZ() && !HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
            return false;
        }
        return true;
    }
}
