package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class HomeSideBarLogicComponentFactory implements IBaseComponentFactory {
    public static volatile HomeSideBarLogicComponentFactory LIZ;

    public static HomeSideBarLogicComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HomeSideBarLogicComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HomeSideBarLogicComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 10000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HomeSideBarLogicComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen();
    }
}
