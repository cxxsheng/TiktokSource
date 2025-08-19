package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component;

import X.C0O4J;
import X.C1027220cjF;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultHomePageFlavorService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MPFMallComponentFactory implements IBaseComponentFactory {
    public static volatile MPFMallComponentFactory LIZ;

    public static MPFMallComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFMallComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFMallComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 17000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        BaseComponent<ViewModel> mPFMallComponent = C1027220cjF.LIZIZ().getMPFMallComponent();
        Intrinsics.checkNotNull(mPFMallComponent);
        return mPFMallComponent;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultHomePageFlavorService.LJIJJ().LJII();
        if (C1027220cjF.LIZIZ().hasMPFMallComponent()) {
            return true;
        }
        return false;
    }
}
