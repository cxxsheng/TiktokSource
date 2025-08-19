package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MPFTaskPageGuideComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTaskPageGuideComponentFactory LIZ;

    public static MPFTaskPageGuideComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTaskPageGuideComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTaskPageGuideComponentFactory();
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
        return new MPFTaskPageGuideComponent();
    }
}
