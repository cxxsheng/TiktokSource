package com.ss.android.ugc.aweme.homepage.edit.pintop;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFPinTopComponentFactory implements IBaseComponentFactory {
    public static volatile MFPinTopComponentFactory LIZ;

    public static MFPinTopComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFPinTopComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFPinTopComponentFactory();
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
        return 12000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFPinTopComponent();
    }
}
