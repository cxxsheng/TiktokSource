package com.ss.android.ugc.aweme.ml.video.channel.pad;

import X.C0O4J;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFMLVideoTabLandingComponentFactory implements IBaseComponentFactory {
    public static volatile MPFMLVideoTabLandingComponentFactory LIZ;

    public static MPFMLVideoTabLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFMLVideoTabLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFMLVideoTabLandingComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1400;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFMLVideoTabLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return MLVideoChannelImpl.LJJIL().LJIL();
    }
}
