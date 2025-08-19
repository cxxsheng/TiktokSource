package com.ss.android.ugc.aweme.tools.external.ma;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MARecordSceneComponentFactory implements IBaseComponentFactory {
    public static volatile MARecordSceneComponentFactory LIZ;

    public static MARecordSceneComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MARecordSceneComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MARecordSceneComponentFactory();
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
        return new MARecordSceneComponent();
    }
}
