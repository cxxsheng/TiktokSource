package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFSwipeRefreshComponentFactory implements IBaseComponentFactory {
    public static volatile MFSwipeRefreshComponentFactory LIZ;

    public static MFSwipeRefreshComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFSwipeRefreshComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFSwipeRefreshComponentFactory();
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
        return 8000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFSwipeRefreshComponent();
    }
}
