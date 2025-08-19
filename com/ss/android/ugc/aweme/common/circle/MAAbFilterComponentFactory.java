package com.ss.android.ugc.aweme.common.circle;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAAbFilterComponentFactory implements IBaseComponentFactory {
    public static volatile MAAbFilterComponentFactory LIZ;

    public static MAAbFilterComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAAbFilterComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAAbFilterComponentFactory();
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
        return 7000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAAbFilterComponent();
    }
}
