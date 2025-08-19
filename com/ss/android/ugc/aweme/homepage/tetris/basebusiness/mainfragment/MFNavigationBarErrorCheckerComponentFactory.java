package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.HpNavigationBarErrorCheckerEnable;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFNavigationBarErrorCheckerComponentFactory implements IBaseComponentFactory {
    public static volatile MFNavigationBarErrorCheckerComponentFactory LIZ;

    public static MFNavigationBarErrorCheckerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFNavigationBarErrorCheckerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFNavigationBarErrorCheckerComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 23000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFNavigationBarErrorCheckerComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) HpNavigationBarErrorCheckerEnable.LIZ.getValue()).booleanValue();
    }
}
