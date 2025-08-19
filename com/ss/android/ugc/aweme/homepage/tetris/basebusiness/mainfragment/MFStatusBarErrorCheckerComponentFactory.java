package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.HpStatusBarErrorCheckerEnable;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFStatusBarErrorCheckerComponentFactory implements IBaseComponentFactory {
    public static volatile MFStatusBarErrorCheckerComponentFactory LIZ;

    public static MFStatusBarErrorCheckerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFStatusBarErrorCheckerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFStatusBarErrorCheckerComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 22000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFStatusBarErrorCheckerComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) HpStatusBarErrorCheckerEnable.LIZ.getValue()).booleanValue();
    }
}
