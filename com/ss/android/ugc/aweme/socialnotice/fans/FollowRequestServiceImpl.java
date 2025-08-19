package com.ss.android.ugc.aweme.socialnotice.fans;

import com.ss.android.ugc.aweme.socialnotice.api.FollowRequestService;

/* loaded from: classes12.dex */
public final class FollowRequestServiceImpl implements FollowRequestService {
    public static volatile FollowRequestServiceImpl LIZ;

    public static FollowRequestServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FollowRequestServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FollowRequestServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
