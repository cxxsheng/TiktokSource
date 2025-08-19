package com.ss.android.ugc.aweme.ml.video.channel.tab;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MLSchemaLandingComponentFactory implements IBaseComponentFactory {
    public static volatile MLSchemaLandingComponentFactory LIZ;

    public static MLSchemaLandingComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MLSchemaLandingComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MLSchemaLandingComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 3300;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MLSchemaLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJIIIIZZ();
        return true;
    }
}
