package com.ss.android.ugc.aweme.feed.tetris.dislike;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MRDislikeComponentFactory implements IBaseComponentFactory {
    public static volatile MRDislikeComponentFactory LIZ;

    public static MRDislikeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRDislikeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRDislikeComponentFactory();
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
        return new MRDislikeComponent();
    }
}
