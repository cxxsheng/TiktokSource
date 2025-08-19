package com.ss.android.ugc.aweme.comment.capture;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class CommentScreenshotComponentFactory implements IBaseComponentFactory {
    public static volatile CommentScreenshotComponentFactory LIZ;

    public static CommentScreenshotComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (CommentScreenshotComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new CommentScreenshotComponentFactory();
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
        return 22000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new CommentScreenshotComponent();
    }
}
