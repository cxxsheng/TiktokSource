package com.ss.android.ugc.aweme.homepage.tabclean;

import X.C0O4J;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.HomepageFragmentRecyclePitayaExp;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFFragmentRecyclePitayaComponentFactory implements IBaseComponentFactory {
    public static volatile MPFFragmentRecyclePitayaComponentFactory LIZ;

    public static MPFFragmentRecyclePitayaComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFFragmentRecyclePitayaComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFFragmentRecyclePitayaComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 51000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFFragmentRecyclePitayaComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return Intrinsics.areEqual(HomepageFragmentRecyclePitayaExp.LIZ().LIZIZ(), Boolean.TRUE);
    }
}
