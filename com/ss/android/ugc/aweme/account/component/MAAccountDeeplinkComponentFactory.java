package com.ss.android.ugc.aweme.account.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes12.dex */
public final class MAAccountDeeplinkComponentFactory implements IBaseComponentFactory {
    public static volatile MAAccountDeeplinkComponentFactory LIZ;

    public static MAAccountDeeplinkComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAAccountDeeplinkComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAAccountDeeplinkComponentFactory();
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
        return new MAAccountDeeplinkComponent();
    }
}
