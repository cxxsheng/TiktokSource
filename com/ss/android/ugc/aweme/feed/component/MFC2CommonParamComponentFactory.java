package com.ss.android.ugc.aweme.feed.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2CommonParamExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFC2CommonParamComponentFactory implements IBaseComponentFactory {
    public static volatile MFC2CommonParamComponentFactory LIZ;

    public static MFC2CommonParamComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFC2CommonParamComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFC2CommonParamComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 26000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFC2CommonParamComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return C2CommonParamExp.LIZ();
    }
}
