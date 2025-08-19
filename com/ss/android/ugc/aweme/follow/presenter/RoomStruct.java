package com.ss.android.ugc.aweme.follow.presenter;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.StreamUrlStruct;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes51.dex */
public class RoomStruct extends LiveRoomStruct {
    public static LiveMode getStreamType(LiveRoomStruct liveRoomStruct) {
        if (liveRoomStruct.isScreenshot) {
            return LiveMode.SCREEN_RECORD;
        }
        if (liveRoomStruct.isThirdParty) {
            return LiveMode.THIRD_PARTY;
        }
        if (liveRoomStruct.liveTypeAudio) {
            return LiveMode.AUDIO;
        }
        return LiveMode.VIDEO;
    }

    public static RoomStruct fromAweme(Aweme aweme) {
        UrlModel avatarThumb;
        RoomStruct roomStruct = new RoomStruct();
        User author = aweme.getAuthor();
        roomStruct.owner = author;
        if (author != null) {
            roomStruct.id = author.roomId;
        }
        if (aweme.getRoom() != null) {
            roomStruct.id = aweme.getRoom().roomId;
            roomStruct.tvStationRoomStruct = aweme.getRoom().tvStationRoomStruct;
        }
        if (aweme.getAuthor() != null) {
            if (aweme.getAuthor().roomCover != null) {
                avatarThumb = aweme.getAuthor().roomCover;
            } else {
                avatarThumb = aweme.getAuthor().getAvatarThumb();
            }
            roomStruct.roomCover = avatarThumb;
        }
        if (aweme.getStreamUrlModel() != null) {
            StreamUrlStruct streamUrlStruct = new StreamUrlStruct();
            roomStruct.stream_url = streamUrlStruct;
            streamUrlStruct.rtmp_pull_url = aweme.getStreamUrlModel().rtmpPullUrl;
        }
        roomStruct.isOfficialType = false;
        roomStruct.isScreenshot = false;
        roomStruct.isThirdParty = false;
        roomStruct.liveTypeAudio = false;
        if (aweme.getVideoFeedTag() != null) {
            roomStruct.videoFeedTag = aweme.getVideoFeedTag();
        }
        return roomStruct;
    }
}
