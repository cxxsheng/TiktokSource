package com.bytedance.ies.ugc.aweme.commercialize.splash.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFPageChangeComponentFactory implements IBaseComponentFactory {
    public static volatile MFPageChangeComponentFactory LIZ;

    public static MFPageChangeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFPageChangeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFPageChangeComponentFactory();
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
        return new MFPageChangeComponent();
    }
}
