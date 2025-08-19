package com.ss.android.ugc.aweme.pad_impl.feed.autoplay;

import X.C0O4J;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadAutoPlayIconMultiAppsExperiment;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class PadMFAutoPlayComponentFactory implements IBaseComponentFactory {
    public static volatile PadMFAutoPlayComponentFactory LIZ;

    public static PadMFAutoPlayComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (PadMFAutoPlayComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new PadMFAutoPlayComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 20000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new PadMFAutoPlayComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        if (PadAutoPlayIconMultiAppsExperiment.LIZ() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return true;
        }
        return false;
    }
}
