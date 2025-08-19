package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MPFSuperEntranceHelperComponentV2Factory implements IBaseComponentFactory {
    public static volatile MPFSuperEntranceHelperComponentV2Factory LIZ;

    public static MPFSuperEntranceHelperComponentV2Factory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFSuperEntranceHelperComponentV2Factory.class) {
                if (LIZ == null) {
                    LIZ = new MPFSuperEntranceHelperComponentV2Factory();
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
        return new MPFSuperEntranceHelperComponentV2();
    }
}
