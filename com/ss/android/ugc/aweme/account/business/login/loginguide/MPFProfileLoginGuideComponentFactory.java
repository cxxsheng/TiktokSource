package com.ss.android.ugc.aweme.account.business.login.loginguide;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFProfileLoginGuideComponentFactory implements IBaseComponentFactory {
    public static volatile MPFProfileLoginGuideComponentFactory LIZ;

    public static MPFProfileLoginGuideComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFProfileLoginGuideComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFProfileLoginGuideComponentFactory();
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
        return 1030;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFProfileLoginGuideComponent();
    }
}
