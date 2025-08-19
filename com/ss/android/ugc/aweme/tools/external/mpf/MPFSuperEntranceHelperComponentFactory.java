package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFSuperEntranceHelperComponentFactory implements IBaseComponentFactory {
    public static volatile MPFSuperEntranceHelperComponentFactory LIZ;

    public static MPFSuperEntranceHelperComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFSuperEntranceHelperComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFSuperEntranceHelperComponentFactory();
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
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFSuperEntranceHelperComponent();
    }
}
