package com.ss.android.ugc.aweme.specact.homepage;

import X.AnonymousClass0367;
import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class HpSpecactMPFComponentFactory implements IBaseComponentFactory {
    public static volatile HpSpecactMPFComponentFactory LIZ;

    public static HpSpecactMPFComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HpSpecactMPFComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HpSpecactMPFComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 46000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HpSpecactMPFComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return AnonymousClass0367.LIZIZ.LIZIZ();
    }
}
