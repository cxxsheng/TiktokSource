package com.ss.android.ugc.aweme.homepage.profile.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFProfileTabComponentFactory implements IBaseComponentFactory {
    public static volatile MPFProfileTabComponentFactory LIZ;

    public static MPFProfileTabComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFProfileTabComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFProfileTabComponentFactory();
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
        return new MPFProfileTabComponent();
    }
}
