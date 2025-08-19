package com.ss.android.ugc.aweme.common.launch;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MARelationComponentFactory implements IBaseComponentFactory {
    public static volatile MARelationComponentFactory LIZ;

    public static MARelationComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MARelationComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MARelationComponentFactory();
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
        return new MARelationComponent();
    }
}
