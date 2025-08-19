package com.ss.android.ugc.aweme.comment.ui.page.watermark;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.CommentSettingsForWatermark;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class CommentWatermarkSwitchComponentFactory implements IBaseComponentFactory {
    public static volatile CommentWatermarkSwitchComponentFactory LIZ;

    public static CommentWatermarkSwitchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (CommentWatermarkSwitchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new CommentWatermarkSwitchComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 23000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new CommentWatermarkSwitchComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return CommentSettingsForWatermark.LIZ();
    }
}
