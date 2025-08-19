package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFC2BottomTabEntranceComponentFactory implements IBaseComponentFactory {
    public static volatile MFC2BottomTabEntranceComponentFactory LIZ;

    public static MFC2BottomTabEntranceComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFC2BottomTabEntranceComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFC2BottomTabEntranceComponentFactory();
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
        return 25000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFC2BottomTabEntranceComponent();
    }
}
