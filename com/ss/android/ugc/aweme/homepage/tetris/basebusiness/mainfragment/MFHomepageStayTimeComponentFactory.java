package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFHomepageStayTimeComponentFactory implements IBaseComponentFactory {
    public static volatile MFHomepageStayTimeComponentFactory LIZ;

    public static MFHomepageStayTimeComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFHomepageStayTimeComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFHomepageStayTimeComponentFactory();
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
        return 11000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFHomepageStayTimeComponent();
    }
}
