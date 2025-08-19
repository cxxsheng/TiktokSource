package com.ss.android.ugc.aweme.feed.guide;

import com.ss.android.ugc.aweme.hotsoon.feed.follow.service.IFollowUIService;

/* loaded from: classes12.dex */
public final class FollowUIService implements IFollowUIService {
    public static volatile FollowUIService LIZ;

    public static FollowUIService LIZ() {
        if (LIZ == null) {
            synchronized (FollowUIService.class) {
                if (LIZ == null) {
                    LIZ = new FollowUIService();
                }
            }
        }
        return LIZ;
    }
}
