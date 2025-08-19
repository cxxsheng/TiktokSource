package com.ss.android.ugc.aweme.familiar.notice.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class FamiliarDotTopComponentFactory implements IBaseComponentFactory {
    public static volatile FamiliarDotTopComponentFactory LIZ;

    public static FamiliarDotTopComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (FamiliarDotTopComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarDotTopComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new FamiliarDotTopComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return BaseMainPageExperimentHelper.LIZ();
    }
}
