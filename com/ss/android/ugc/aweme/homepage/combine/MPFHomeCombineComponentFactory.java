package com.ss.android.ugc.aweme.homepage.combine;

import X.AnonymousClass0364;
import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomeCombineComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHomeCombineComponentFactory LIZ;

    public static MPFHomeCombineComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomeCombineComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomeCombineComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 37000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomeCombineComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return AnonymousClass0364.LIZIZ.LIZ();
    }
}
