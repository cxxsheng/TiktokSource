package com.ss.android.ugc.aweme.basic.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomepageCommonFlavorService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MANearByComponentFactory implements IBaseComponentFactory {
    public static volatile MANearByComponentFactory LIZ;

    public static MANearByComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MANearByComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MANearByComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MANearByComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomepageCommonFlavorService.LJIILIIL().LIZLLL();
        return true;
    }
}
