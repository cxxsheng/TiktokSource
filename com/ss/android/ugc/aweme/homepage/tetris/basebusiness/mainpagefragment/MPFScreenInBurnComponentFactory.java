package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MPFScreenInBurnComponentFactory implements IBaseComponentFactory {
    public static volatile MPFScreenInBurnComponentFactory LIZ;

    public static MPFScreenInBurnComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFScreenInBurnComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFScreenInBurnComponentFactory();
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
        return new MPFScreenInBurnComponent();
    }
}
