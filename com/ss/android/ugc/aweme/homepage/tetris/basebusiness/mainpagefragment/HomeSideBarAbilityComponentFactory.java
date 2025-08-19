package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import X.C0XT5;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class HomeSideBarAbilityComponentFactory implements IBaseComponentFactory {
    public static volatile HomeSideBarAbilityComponentFactory LIZ;

    public static HomeSideBarAbilityComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HomeSideBarAbilityComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HomeSideBarAbilityComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 11000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HomeSideBarAbilityComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return C0XT5.LIZ();
    }
}
