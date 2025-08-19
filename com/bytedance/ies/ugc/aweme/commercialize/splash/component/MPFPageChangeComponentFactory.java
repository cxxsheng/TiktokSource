package com.bytedance.ies.ugc.aweme.commercialize.splash.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPageChangeComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPageChangeComponentFactory LIZ;

    public static MPFPageChangeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPageChangeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPageChangeComponentFactory();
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
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPageChangeComponent();
    }
}
