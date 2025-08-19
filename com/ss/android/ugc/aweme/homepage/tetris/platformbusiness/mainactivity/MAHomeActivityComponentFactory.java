package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAHomeActivityComponentFactory implements IBaseComponentFactory {
    public static volatile MAHomeActivityComponentFactory LIZ;

    public static MAHomeActivityComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAHomeActivityComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAHomeActivityComponentFactory();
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
        return 11000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAHomeActivityComponent();
    }
}
