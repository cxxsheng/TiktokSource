package com.ss.android.ugc.aweme.homepage.notice.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFNoticeComponentFactory implements IBaseComponentFactory {
    public static volatile MPFNoticeComponentFactory LIZ;

    public static MPFNoticeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFNoticeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFNoticeComponentFactory();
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
        return 1700;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFNoticeComponent();
    }
}
