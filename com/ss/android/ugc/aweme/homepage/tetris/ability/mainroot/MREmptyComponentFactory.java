package com.ss.android.ugc.aweme.homepage.tetris.ability.mainroot;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.UnLoadTetrisComponentListExp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MREmptyComponentFactory implements IBaseComponentFactory {
    public static volatile MREmptyComponentFactory LIZ;

    public static MREmptyComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MREmptyComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MREmptyComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MREmptyComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return UnLoadTetrisComponentListExp.LIZ();
    }
}
