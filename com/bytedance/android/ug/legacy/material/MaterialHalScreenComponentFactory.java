package com.bytedance.android.ug.legacy.material;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MaterialHalScreenComponentFactory implements IBaseComponentFactory {
    public static volatile MaterialHalScreenComponentFactory LIZ;

    public static MaterialHalScreenComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MaterialHalScreenComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MaterialHalScreenComponentFactory();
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
        return 39000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MaterialHalScreenComponent();
    }
}
