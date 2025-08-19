package com.ss.android.ugc.aweme.tools.external.mr;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MRRecordFragmentComponentFactory implements IBaseComponentFactory {
    public static volatile MRRecordFragmentComponentFactory LIZ;

    public static MRRecordFragmentComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MRRecordFragmentComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MRRecordFragmentComponentFactory();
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
        return 3000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MRRecordFragmentComponent();
    }
}
