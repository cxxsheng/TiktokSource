package com.ss.android.ugc.aweme.splash;

import X.C0O4J;
import com.ss.android.ugc.aweme.splash.MainRedirectUtils;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MainRedirectComponentFactory implements IBaseComponentFactory {
    public static volatile MainRedirectComponentFactory LIZ;

    public static MainRedirectComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MainRedirectComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MainRedirectComponentFactory();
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
        return 15000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MainRedirectUtils.MainRedirectComponent();
    }
}
