package com.ss.ugc.aweme.large_font_mode_impl.service;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes38.dex */
public final class MPFFontSwitchComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFontSwitchComponentFactory LIZ;

    public static MPFFontSwitchComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFontSwitchComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFontSwitchComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 54000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFontSwitchComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return LargeFontHotSwitchExp.LIZ();
    }
}
