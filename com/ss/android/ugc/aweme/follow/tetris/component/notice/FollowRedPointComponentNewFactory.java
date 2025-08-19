package com.ss.android.ugc.aweme.follow.tetris.component.notice;

import X.C0O4J;
import X.C1021870cac;
import X.C376701Rq;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes17.dex */
public final class FollowRedPointComponentNewFactory implements IBaseComponentFactory {
    public static volatile FollowRedPointComponentNewFactory LIZ;

    public static FollowRedPointComponentNewFactory LIZJ() {
        if (LIZ == null) {
            synchronized (FollowRedPointComponentNewFactory.class) {
                if (LIZ == null) {
                    LIZ = new FollowRedPointComponentNewFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 11000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new FollowRedPointComponentNew();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB) && !C1021870cac.LIZ) {
            return true;
        }
        return false;
    }
}
