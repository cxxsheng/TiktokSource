package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFCommonTaskPageComponentFactory implements IBaseComponentFactory {
    public static volatile MPFCommonTaskPageComponentFactory LIZ;

    public static MPFCommonTaskPageComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFCommonTaskPageComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFCommonTaskPageComponentFactory();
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
        return 44000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFCommonTaskPageComponent();
    }
}
