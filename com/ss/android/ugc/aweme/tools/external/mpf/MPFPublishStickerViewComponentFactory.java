package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tools.external.DefaultToolsExternalFlavorServiceImpl;

/* loaded from: classes12.dex */
public final class MPFPublishStickerViewComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPublishStickerViewComponentFactory LIZ;

    public static MPFPublishStickerViewComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPublishStickerViewComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPublishStickerViewComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 5000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFPublishStickerViewComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        DefaultToolsExternalFlavorServiceImpl.LJ().LIZJ();
        return true;
    }
}
