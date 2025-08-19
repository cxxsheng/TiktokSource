package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAKeyLongPressComponentFactory implements IBaseComponentFactory {
    public static volatile MAKeyLongPressComponentFactory LIZ;

    public static MAKeyLongPressComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAKeyLongPressComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAKeyLongPressComponentFactory();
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
        return 14000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAKeyLongPressComponent();
    }
}
