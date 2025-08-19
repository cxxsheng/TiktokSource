package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.HpTabAutoRecoveryNew;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomeTabRecoveryComponentFactory implements IBaseComponentFactory {
    public static volatile MPFHomeTabRecoveryComponentFactory LIZ;

    public static MPFHomeTabRecoveryComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomeTabRecoveryComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomeTabRecoveryComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 8000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomeTabRecoveryComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return !((Boolean) HpTabAutoRecoveryNew.LIZ.getValue()).booleanValue();
    }
}
