package com.ss.android.ugc.aweme.homepage.basebusiness.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MRIMComponentFactory implements IBaseComponentFactory {
    public static volatile MRIMComponentFactory LIZ;

    public static MRIMComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRIMComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRIMComponentFactory();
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
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MRIMComponent();
    }
}
