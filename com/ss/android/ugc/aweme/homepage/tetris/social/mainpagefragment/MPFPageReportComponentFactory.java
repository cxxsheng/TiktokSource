package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPageReportComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPageReportComponentFactory LIZ;

    public static MPFPageReportComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPageReportComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPageReportComponentFactory();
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
        return 27000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPageReportComponent();
    }
}
