package com.ss.android.ugc.aweme.homepage.tetris.task;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MALegoTaskComponentFactory implements IBaseComponentFactory {
    public static volatile MALegoTaskComponentFactory LIZ;

    public static MALegoTaskComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MALegoTaskComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MALegoTaskComponentFactory();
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
        return new MALegoTaskComponent();
    }
}
