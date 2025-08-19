package com.ss.android.ugc.aweme.homepage.edit.editpanel;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFEditPanelComponentFactory implements IBaseComponentFactory {
    public static volatile MFEditPanelComponentFactory LIZ;

    public static MFEditPanelComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFEditPanelComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFEditPanelComponentFactory();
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
        return 13000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFEditPanelComponent();
    }
}
