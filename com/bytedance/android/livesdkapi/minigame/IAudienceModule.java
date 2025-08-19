package com.bytedance.android.livesdkapi.minigame;

/* loaded from: classes25.dex */
public interface IAudienceModule {
    void fetchAudienceList(AudienceListCallback audienceListCallback);

    void fetchRoomData(RoomDataCallback roomDataCallback);

    void follow(String str, FollowCallback followCallback);

    void setAudienceCountListener(AudienceCountListener audienceCountListener);

    void setLikeCountListener(LikeCountListener likeCountListener);
}
