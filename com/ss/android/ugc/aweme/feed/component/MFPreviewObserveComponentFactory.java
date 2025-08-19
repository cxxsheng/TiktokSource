package com.ss.android.ugc.aweme.feed.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFPreviewObserveComponentFactory implements IBaseComponentFactory {
    public static volatile MFPreviewObserveComponentFactory LIZ;

    public static MFPreviewObserveComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFPreviewObserveComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFPreviewObserveComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 24000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFPreviewObserveComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return C2FeedSwitchPreviewEntry.LIZIZ();
    }
}
