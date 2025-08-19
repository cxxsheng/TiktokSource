package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPausePanelComponentFactory implements IBaseComponentFactory {
    public static volatile MAPausePanelComponentFactory LIZ;

    public static MAPausePanelComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPausePanelComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPausePanelComponentFactory();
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
        return new MAPausePanelComponent();
    }
}
