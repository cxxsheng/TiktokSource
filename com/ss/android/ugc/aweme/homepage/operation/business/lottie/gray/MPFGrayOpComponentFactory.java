package com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray;

import X.C0O4J;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFGrayOpComponentFactory implements IBaseComponentFactory {
    public static volatile MPFGrayOpComponentFactory LIZ;

    public static MPFGrayOpComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFGrayOpComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFGrayOpComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 47000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFGrayOpComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return HomeGrayConfigMigrateExp.INSTANCE.getEnable();
    }
}
