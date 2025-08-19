package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MASideBarComponentFactory implements IBaseComponentFactory {
    public static volatile MASideBarComponentFactory LIZ;

    public static MASideBarComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MASideBarComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MASideBarComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 13000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MASideBarComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomepageCommonFlavorService.LJIILIIL().LJIIJ();
        return true;
    }
}
