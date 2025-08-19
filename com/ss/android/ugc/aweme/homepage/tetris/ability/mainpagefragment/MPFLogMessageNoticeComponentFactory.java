package com.ss.android.ugc.aweme.homepage.tetris.ability.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFLogMessageNoticeComponentFactory implements IBaseComponentFactory {
    public static volatile MPFLogMessageNoticeComponentFactory LIZ;

    public static MPFLogMessageNoticeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFLogMessageNoticeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFLogMessageNoticeComponentFactory();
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
        return new MPFLogMessageNoticeComponent();
    }
}
