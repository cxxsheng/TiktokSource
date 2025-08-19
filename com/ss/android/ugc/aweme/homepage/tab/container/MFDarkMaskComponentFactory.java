package com.ss.android.ugc.aweme.homepage.tab.container;

import X.C0O4J;
import com.ss.android.ugc.aweme.homepage.experiment.HpMfWaterMaskExper;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFDarkMaskComponentFactory implements IBaseComponentFactory {
    public static volatile MFDarkMaskComponentFactory LIZ;

    public static MFDarkMaskComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFDarkMaskComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFDarkMaskComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 30000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFDarkMaskComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        boolean z;
        if (((String[]) HpMfWaterMaskExper.LIZIZ.getValue()).length == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
