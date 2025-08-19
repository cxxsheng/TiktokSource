package com.ss.android.ugc.aweme.tetris;

import X.C0O4J;

/* loaded from: classes12.dex */
public final class ActivityWorkComponentFactory implements IBaseComponentFactory {
    public static volatile ActivityWorkComponentFactory LIZ;

    public static ActivityWorkComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (ActivityWorkComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new ActivityWorkComponentFactory();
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
        return new ActivityWorkComponent();
    }
}
