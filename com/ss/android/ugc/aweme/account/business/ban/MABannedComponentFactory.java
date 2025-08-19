package com.ss.android.ugc.aweme.account.business.ban;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MABannedComponentFactory implements IBaseComponentFactory {
    public static volatile MABannedComponentFactory LIZ;

    public static MABannedComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MABannedComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MABannedComponentFactory();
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
        return new MABannedComponent();
    }
}
