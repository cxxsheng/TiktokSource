package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFScrollGestureMobComponentFactory implements IBaseComponentFactory {
    public static volatile MFScrollGestureMobComponentFactory LIZ;

    public static MFScrollGestureMobComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFScrollGestureMobComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFScrollGestureMobComponentFactory();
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
        return 29000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFScrollGestureMobComponent();
    }
}
