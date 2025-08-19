package com.ss.android.ugc.aweme.splash;

import X.C0O4J;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.splash.MainRedirectUtils;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MainPadComponentFactory implements IBaseComponentFactory {
    public static volatile MainPadComponentFactory LIZ;

    public static MainPadComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MainPadComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MainPadComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 16000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MainRedirectUtils.MainPadComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return PadCommonServiceImpl.LIZJ().isPad();
    }
}
