package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFAfterPublishComponentFactory implements IBaseComponentFactory {
    public static volatile MPFAfterPublishComponentFactory LIZ;

    public static MPFAfterPublishComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFAfterPublishComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFAfterPublishComponentFactory();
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
        return 6000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFAfterPublishComponent();
    }
}
