package com.ss.android.ugc.aweme.specact.homepage;

import X.AnonymousClass0367;
import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class HpSpecactMFComponentFactory implements IBaseComponentFactory {
    public static volatile HpSpecactMFComponentFactory LIZ;

    public static HpSpecactMFComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HpSpecactMFComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HpSpecactMFComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 28000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HpSpecactMFComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return AnonymousClass0367.LIZIZ.LIZLLL();
    }
}
