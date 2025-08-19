package com.ss.android.ugc.aweme.homepage.tetris.platformbusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPreinstallComponentFactory implements IBaseComponentFactory {
    public static volatile MAPreinstallComponentFactory LIZ;

    public static MAPreinstallComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPreinstallComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPreinstallComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAPreinstallComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomepageCommonFlavorService.LJIILIIL().LIZJ();
        return true;
    }
}
