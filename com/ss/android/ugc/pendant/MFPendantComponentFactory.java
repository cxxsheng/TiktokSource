package com.ss.android.ugc.pendant;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFPendantComponentFactory implements IBaseComponentFactory {
    public static volatile MFPendantComponentFactory LIZ;

    public static MFPendantComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFPendantComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFPendantComponentFactory();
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
        return 27000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFPendantComponent();
    }
}
