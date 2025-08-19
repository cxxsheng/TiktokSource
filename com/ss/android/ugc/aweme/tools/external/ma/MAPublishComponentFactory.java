package com.ss.android.ugc.aweme.tools.external.ma;

import X.C0O4J;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPublishComponentFactory implements IBaseComponentFactory {
    public static volatile MAPublishComponentFactory LIZ;

    public static MAPublishComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPublishComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPublishComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAPublishComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        LegouExperimentServiceDefault.LJIJJ().LJIILL();
        return true;
    }
}
