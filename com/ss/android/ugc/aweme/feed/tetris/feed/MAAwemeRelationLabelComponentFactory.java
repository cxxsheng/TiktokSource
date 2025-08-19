package com.ss.android.ugc.aweme.feed.tetris.feed;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAAwemeRelationLabelComponentFactory implements IBaseComponentFactory {
    public static volatile MAAwemeRelationLabelComponentFactory LIZ;

    public static MAAwemeRelationLabelComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAAwemeRelationLabelComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAAwemeRelationLabelComponentFactory();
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
        return new MAAwemeRelationLabelComponent();
    }
}
