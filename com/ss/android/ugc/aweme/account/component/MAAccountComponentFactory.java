package com.ss.android.ugc.aweme.account.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAAccountComponentFactory implements IBaseComponentFactory {
    public static volatile MAAccountComponentFactory LIZ;

    public static MAAccountComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAAccountComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAAccountComponentFactory();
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
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAAccountComponent();
    }
}
