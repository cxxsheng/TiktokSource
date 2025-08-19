package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFSuperEntranceComponentFactory implements IBaseComponentFactory {
    public static volatile MPFSuperEntranceComponentFactory LIZ;

    public static MPFSuperEntranceComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFSuperEntranceComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFSuperEntranceComponentFactory();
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
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFSuperEntranceComponent();
    }
}
