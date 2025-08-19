package com.ss.android.ugc.aweme.homepage.notice.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPullNewsCountComponentFactory implements IBaseComponentFactory {
    public static volatile MAPullNewsCountComponentFactory LIZ;

    public static MAPullNewsCountComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPullNewsCountComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPullNewsCountComponentFactory();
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
        return new MAPullNewsCountComponent();
    }
}
