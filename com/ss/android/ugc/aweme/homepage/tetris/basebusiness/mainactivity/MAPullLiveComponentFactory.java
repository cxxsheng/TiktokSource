package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPullLiveComponentFactory implements IBaseComponentFactory {
    public static volatile MAPullLiveComponentFactory LIZ;

    public static MAPullLiveComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPullLiveComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPullLiveComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAPullLiveComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomepageCommonFlavorService.LJIILIIL().LJI();
        return true;
    }
}
