package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.HpEdgeLeftSideGestureExclusionExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFGestureExclusionComponentFactory implements IBaseComponentFactory {
    public static volatile MFGestureExclusionComponentFactory LIZ;

    public static MFGestureExclusionComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFGestureExclusionComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFGestureExclusionComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 31000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFGestureExclusionComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) HpEdgeLeftSideGestureExclusionExp.LIZ.getValue()).booleanValue();
    }
}
