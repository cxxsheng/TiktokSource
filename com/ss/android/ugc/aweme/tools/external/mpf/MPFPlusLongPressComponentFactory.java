package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPlusLongPressComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPlusLongPressComponentFactory LIZ;

    public static MPFPlusLongPressComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPlusLongPressComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPlusLongPressComponentFactory();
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
        return new MPFPlusLongPressComponent();
    }
}
