package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFBarContainerComponentFactory implements IBaseComponentFactory {
    public static volatile MFBarContainerComponentFactory LIZ;

    public static MFBarContainerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFBarContainerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFBarContainerComponentFactory();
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
        return 16000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFBarContainerComponent();
    }
}
