package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MARelaunchComponentFactory implements IBaseComponentFactory {
    public static volatile MARelaunchComponentFactory LIZ;

    public static MARelaunchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MARelaunchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MARelaunchComponentFactory();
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
        return 12000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MARelaunchComponent();
    }
}
