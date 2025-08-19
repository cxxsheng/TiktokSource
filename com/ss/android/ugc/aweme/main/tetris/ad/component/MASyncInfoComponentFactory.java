package com.ss.android.ugc.aweme.main.tetris.ad.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MASyncInfoComponentFactory implements IBaseComponentFactory {
    public static volatile MASyncInfoComponentFactory LIZ;

    public static MASyncInfoComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MASyncInfoComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MASyncInfoComponentFactory();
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
        return new MASyncInfoComponent();
    }
}
