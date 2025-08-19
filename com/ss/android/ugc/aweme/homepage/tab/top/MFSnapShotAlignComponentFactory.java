package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C0O4J;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFSnapShotAlignComponentFactory implements IBaseComponentFactory {
    public static volatile MFSnapShotAlignComponentFactory LIZ;

    public static MFSnapShotAlignComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFSnapShotAlignComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFSnapShotAlignComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFSnapShotAlignComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return SurfaceSnapShotAB.LIZIZ();
    }
}
