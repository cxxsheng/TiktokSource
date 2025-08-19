package com.ss.android.ugc.aweme.homepage.notice.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MANoticeCountHotLaunchRequestComponentFactory implements IBaseComponentFactory {
    public static volatile MANoticeCountHotLaunchRequestComponentFactory LIZ;

    public static MANoticeCountHotLaunchRequestComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MANoticeCountHotLaunchRequestComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MANoticeCountHotLaunchRequestComponentFactory();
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
        return 21000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MANoticeCountHotLaunchRequestComponent();
    }
}
