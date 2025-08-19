package com.ss.android.ugc.aweme.face2face.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAShakeAndFriendComponentFactory implements IBaseComponentFactory {
    public static volatile MAShakeAndFriendComponentFactory LIZ;

    public static MAShakeAndFriendComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAShakeAndFriendComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAShakeAndFriendComponentFactory();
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
        return new MAShakeAndFriendComponent();
    }
}
