package com.bytedance.android.ug.expore;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAExploreComponentFactory implements IBaseComponentFactory {
    public static volatile MAExploreComponentFactory LIZ;

    public static MAExploreComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAExploreComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAExploreComponentFactory();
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
        return new MAExploreComponent();
    }
}
