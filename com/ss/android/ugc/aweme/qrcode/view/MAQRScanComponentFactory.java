package com.ss.android.ugc.aweme.qrcode.view;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MAQRScanComponentFactory implements IBaseComponentFactory {
    public static volatile MAQRScanComponentFactory LIZ;

    public static MAQRScanComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAQRScanComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAQRScanComponentFactory();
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
        return 16000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAQRScanComponent();
    }
}
