package com.ss.android.ugc.aweme.homepage.miniapp_business.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MARequestPermissionsComponentFactory implements IBaseComponentFactory {
    public static volatile MARequestPermissionsComponentFactory LIZ;

    public static MARequestPermissionsComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MARequestPermissionsComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MARequestPermissionsComponentFactory();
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
        return 6000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MARequestPermissionsComponent();
    }
}
