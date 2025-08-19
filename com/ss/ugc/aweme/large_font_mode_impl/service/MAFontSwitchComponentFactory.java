package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes38.dex */
public final class MAFontSwitchComponentFactory implements IBaseComponentFactory {
    public static volatile MAFontSwitchComponentFactory LIZ;

    public static MAFontSwitchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAFontSwitchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAFontSwitchComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 13000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAFontSwitchComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return LargeFontHotSwitchExp.LIZ();
    }
}
