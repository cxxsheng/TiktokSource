package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFGuideComponentFactory implements IBaseComponentFactory {
    public static volatile MFGuideComponentFactory LIZ;

    public static MFGuideComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFGuideComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFGuideComponentFactory();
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
        return 15000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFGuideComponent();
    }
}
