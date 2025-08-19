package com.ss.android.ugc.aweme.tools.external.mr;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MRSuperEntranceComponentV2Factory implements IBaseComponentFactory {
    public static volatile MRSuperEntranceComponentV2Factory LIZ;

    public static MRSuperEntranceComponentV2Factory LIZJ() {
        if (LIZ == null) {
            synchronized (MRSuperEntranceComponentV2Factory.class) {
                if (LIZ == null) {
                    LIZ = new MRSuperEntranceComponentV2Factory();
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
        return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MRSuperEntranceComponentV2();
    }
}
