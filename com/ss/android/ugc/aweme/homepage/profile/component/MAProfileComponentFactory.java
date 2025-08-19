package com.ss.android.ugc.aweme.homepage.profile.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAProfileComponentFactory implements IBaseComponentFactory {
    public static volatile MAProfileComponentFactory LIZ;

    public static MAProfileComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAProfileComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAProfileComponentFactory();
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
        return 18000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAProfileComponent();
    }
}
