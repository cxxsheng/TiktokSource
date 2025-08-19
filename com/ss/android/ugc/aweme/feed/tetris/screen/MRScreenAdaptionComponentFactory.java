package com.ss.android.ugc.aweme.feed.tetris.screen;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MRScreenAdaptionComponentFactory implements IBaseComponentFactory {
    public static volatile MRScreenAdaptionComponentFactory LIZ;

    public static MRScreenAdaptionComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRScreenAdaptionComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRScreenAdaptionComponentFactory();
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
        return new MRScreenAdaptionComponent();
    }
}
