package com.ss.android.ugc.aweme.follow.tetris.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFFollowComponentFactory implements IBaseComponentFactory {
    public static volatile MFFollowComponentFactory LIZ;

    public static MFFollowComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFFollowComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFFollowComponentFactory();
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
        return 9000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFFollowComponent();
    }
}
