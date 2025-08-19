package com.ss.android.ugc.aweme.sidebar.entrance;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class HomeSideBarEntranceLogicContainerComponentFactory implements IBaseComponentFactory {
    public static volatile HomeSideBarEntranceLogicContainerComponentFactory LIZ;

    public static HomeSideBarEntranceLogicContainerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HomeSideBarEntranceLogicContainerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HomeSideBarEntranceLogicContainerComponentFactory();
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
        return 9000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HomeSideBarEntranceLogicContainerComponent();
    }
}
