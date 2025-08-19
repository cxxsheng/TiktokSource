package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MANightClearViewCachesComponentFactory implements IBaseComponentFactory {
    public static volatile MANightClearViewCachesComponentFactory LIZ;

    public static MANightClearViewCachesComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MANightClearViewCachesComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MANightClearViewCachesComponentFactory();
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
        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MANightClearViewCachesComponent();
    }
}
