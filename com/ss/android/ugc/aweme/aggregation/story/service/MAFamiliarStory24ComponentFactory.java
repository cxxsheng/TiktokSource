package com.ss.android.ugc.aweme.aggregation.story.service;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAFamiliarStory24ComponentFactory implements IBaseComponentFactory {
    public static volatile MAFamiliarStory24ComponentFactory LIZ;

    public static MAFamiliarStory24ComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAFamiliarStory24ComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAFamiliarStory24ComponentFactory();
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
        return 15000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFamiliarStory24Component();
    }
}
