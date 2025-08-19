package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAPrintViewScreenshotComponentFactory implements IBaseComponentFactory {
    public static volatile MAPrintViewScreenshotComponentFactory LIZ;

    public static MAPrintViewScreenshotComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAPrintViewScreenshotComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAPrintViewScreenshotComponentFactory();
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
        return 7000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAPrintViewScreenshotComponent();
    }
}
