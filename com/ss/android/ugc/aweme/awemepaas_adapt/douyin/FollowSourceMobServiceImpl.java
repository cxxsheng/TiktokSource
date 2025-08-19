package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.services.IFollowSourceMobService;

/* loaded from: classes12.dex */
public final class FollowSourceMobServiceImpl implements IFollowSourceMobService {
    public static volatile FollowSourceMobServiceImpl LIZ;

    public static FollowSourceMobServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FollowSourceMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FollowSourceMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IFollowSourceMobService
    public final int getFollowFromTypeInFullScreen(String str) {
        return 18;
    }
}
