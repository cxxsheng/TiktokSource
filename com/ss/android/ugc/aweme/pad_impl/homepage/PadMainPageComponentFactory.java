package com.ss.android.ugc.aweme.pad_impl.homepage;

import X.C0O4J;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class PadMainPageComponentFactory implements IBaseComponentFactory {
    public static volatile PadMainPageComponentFactory LIZ;

    public static PadMainPageComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (PadMainPageComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new PadMainPageComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 56000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new PadMainPageComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return false;
        }
        return true;
    }
}
