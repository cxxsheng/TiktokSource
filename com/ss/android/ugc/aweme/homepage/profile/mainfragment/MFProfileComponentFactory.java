package com.ss.android.ugc.aweme.homepage.profile.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFProfileComponentFactory implements IBaseComponentFactory {
    public static volatile MFProfileComponentFactory LIZ;

    public static MFProfileComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFProfileComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFProfileComponentFactory();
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
        return new MFProfileComponent();
    }
}
