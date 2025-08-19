package com.ss.android.ugc.aweme.friend_video_share.spi;

import com.ss.android.ugc.aweme.goldbooster_api.friend_video_share.IFriendVideoShareService;

/* loaded from: classes12.dex */
public final class FriendVideoShareDefaultServiceImpl implements IFriendVideoShareService {
    public static volatile FriendVideoShareDefaultServiceImpl LIZ;

    public static FriendVideoShareDefaultServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FriendVideoShareDefaultServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FriendVideoShareDefaultServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.friend_video_share.IFriendVideoShareService
    public final boolean isFriendVideoShareFeedSchema(String str) {
        return false;
    }
}
