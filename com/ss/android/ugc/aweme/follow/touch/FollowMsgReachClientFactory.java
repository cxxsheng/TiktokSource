package com.ss.android.ugc.aweme.follow.touch;

import X.InterfaceC1021410cZs;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;

/* loaded from: classes12.dex */
public final class FollowMsgReachClientFactory implements IMsgReachClientFactory {
    public static volatile FollowMsgReachClientFactory LIZIZ;

    public static FollowMsgReachClientFactory LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FollowMsgReachClientFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FollowMsgReachClientFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory
    public final InterfaceC1021410cZs LIZ() {
        return new FollowMsgReachClient();
    }
}
