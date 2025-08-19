package com.ss.android.ugc.aweme.tetris;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes12.dex */
public final class MFPerfComponentFactory implements IBaseComponentFactory {
    public static volatile MFPerfComponentFactory LIZ;

    public static MFPerfComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFPerfComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFPerfComponentFactory();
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
        return new MFPerfComponent();
    }
}
