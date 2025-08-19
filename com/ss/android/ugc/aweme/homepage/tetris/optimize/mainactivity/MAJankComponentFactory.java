package com.ss.android.ugc.aweme.homepage.tetris.optimize.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAJankComponentFactory implements IBaseComponentFactory {
    public static volatile MAJankComponentFactory LIZ;

    public static MAJankComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAJankComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAJankComponentFactory();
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
        return 13000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAJankComponent();
    }
}
