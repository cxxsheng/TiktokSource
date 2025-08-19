package com.ss.android.ugc.aweme.homepage.tabclean;

import X.C0O4J;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.BottomTabFragmentCleanExp;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.TopTabFragmentCleanExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFTabFragmentCleanComponentFactory implements IBaseComponentFactory {
    public static volatile MPFTabFragmentCleanComponentFactory LIZ;

    public static MPFTabFragmentCleanComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFTabFragmentCleanComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFTabFragmentCleanComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 50000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFTabFragmentCleanComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        if (!TopTabFragmentCleanExp.LIZ().LJII() && !BottomTabFragmentCleanExp.LIZ().LJI()) {
            return false;
        }
        return true;
    }
}
