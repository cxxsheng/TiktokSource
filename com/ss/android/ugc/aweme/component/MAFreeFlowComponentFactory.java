package com.ss.android.ugc.aweme.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAFreeFlowComponentFactory implements IBaseComponentFactory {
    public static volatile MAFreeFlowComponentFactory LIZ;

    public static MAFreeFlowComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAFreeFlowComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAFreeFlowComponentFactory();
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
        return new MAFreeFlowComponent();
    }
}
