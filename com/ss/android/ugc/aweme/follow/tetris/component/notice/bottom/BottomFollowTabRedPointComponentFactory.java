package com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom;

import X.C0O4J;
import X.C1021870cac;
import X.C376701Rq;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes17.dex */
public final class BottomFollowTabRedPointComponentFactory implements IBaseComponentFactory {
    public static volatile BottomFollowTabRedPointComponentFactory LIZ;

    public static BottomFollowTabRedPointComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (BottomFollowTabRedPointComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new BottomFollowTabRedPointComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 2025;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new BottomFollowTabRedPointComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        if (C1021870cac.LIZ) {
            C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
            if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
