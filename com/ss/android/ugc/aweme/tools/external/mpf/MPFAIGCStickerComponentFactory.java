package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFAIGCStickerComponentFactory implements IBaseComponentFactory {
    public static volatile MPFAIGCStickerComponentFactory LIZ;

    public static MPFAIGCStickerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFAIGCStickerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFAIGCStickerComponentFactory();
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
        return 8000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFAIGCStickerComponent();
    }
}
