package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C0O4J;
import com.ss.android.ugc.aweme.experiment.HpTabAutoRecoveryNew;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFHomeTabRecoveryComponentNewFactory implements IBaseComponentFactory {
    public static volatile MPFHomeTabRecoveryComponentNewFactory LIZ;

    public static MPFHomeTabRecoveryComponentNewFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFHomeTabRecoveryComponentNewFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFHomeTabRecoveryComponentNewFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 7000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFHomeTabRecoveryComponentNew();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return ((Boolean) HpTabAutoRecoveryNew.LIZ.getValue()).booleanValue();
    }
}
