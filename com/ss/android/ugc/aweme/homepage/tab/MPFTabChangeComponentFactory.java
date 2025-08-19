package com.ss.android.ugc.aweme.homepage.tab;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MPFTabChangeComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTabChangeComponentFactory LIZ;

    public static MPFTabChangeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTabChangeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTabChangeComponentFactory();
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
        return new MPFTabChangeComponent();
    }
}
