package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFErrorHandlerTriggerComponentFactory implements IBaseComponentFactory {
    public static volatile MFErrorHandlerTriggerComponentFactory LIZ;

    public static MFErrorHandlerTriggerComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFErrorHandlerTriggerComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFErrorHandlerTriggerComponentFactory();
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
        return 21000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFErrorHandlerTriggerComponent();
    }
}
