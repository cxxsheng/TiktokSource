package com.bytedance.livesdk.impl.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class IndependentTaskComponentFactory implements IBaseComponentFactory {
    public static volatile IndependentTaskComponentFactory LIZ;

    public static IndependentTaskComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (IndependentTaskComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new IndependentTaskComponentFactory();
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
        return new IndependentTaskComponent();
    }
}
