package com.ss.android.ugc.aweme.homepage.dot;

import X.C0O4J;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundExp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MFTopTabBadgeStyleComponentFactory implements IBaseComponentFactory {
    public static volatile MFTopTabBadgeStyleComponentFactory LIZ;

    public static MFTopTabBadgeStyleComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFTopTabBadgeStyleComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFTopTabBadgeStyleComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MFTopTabBadgeStyleComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return HpBadgeAdapterBackgroundExp.LIZIZ();
    }
}
