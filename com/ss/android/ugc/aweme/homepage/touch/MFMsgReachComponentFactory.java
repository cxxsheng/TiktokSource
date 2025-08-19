package com.ss.android.ugc.aweme.homepage.touch;

import X.C0O4J;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import java.lang.ref.WeakReference;

/* loaded from: classes17.dex */
public final class MFMsgReachComponentFactory implements IBaseComponentFactory {
    public static volatile MFMsgReachComponentFactory LIZ;

    public static MFMsgReachComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MFMsgReachComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MFMsgReachComponentFactory();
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
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        MFMsgReachComponent mFMsgReachComponent = new MFMsgReachComponent();
        if (MsgReachOptimizeLinkAB.LIZ()) {
            MsgReachFetcher msgReachFetcher = MsgReachFetcher.b;
            WeakReference<MFMsgReachComponent> weakReference = new WeakReference<>(mFMsgReachComponent);
            msgReachFetcher.getClass();
            MsgReachFetcher.h = weakReference;
        }
        return mFMsgReachComponent;
    }
}
