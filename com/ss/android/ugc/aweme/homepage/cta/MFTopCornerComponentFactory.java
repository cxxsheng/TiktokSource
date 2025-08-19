package com.ss.android.ugc.aweme.homepage.cta;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFTopCornerComponentFactory implements IBaseComponentFactory {
    public static volatile MFTopCornerComponentFactory LIZ;

    public static MFTopCornerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFTopCornerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFTopCornerComponentFactory();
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
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFTopCornerComponent();
    }
}
