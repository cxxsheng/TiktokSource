package com.ss.android.ugc.aweme.account.credential.component;

import X.C01AN;
import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFAccountCredentialProfileDotComponentFactory implements IBaseComponentFactory {
    public static volatile MPFAccountCredentialProfileDotComponentFactory LIZ;

    public static MPFAccountCredentialProfileDotComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFAccountCredentialProfileDotComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFAccountCredentialProfileDotComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return C01AN.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 1060;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFAccountCredentialProfileDotComponent();
    }
}
