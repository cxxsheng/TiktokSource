package com.bytedance.live.livelink.kmp.api.base.config;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* loaded from: classes8.dex */
public enum InteractMode {
    PK(0, "pk"),
    NORMAL(1, LiveAudienceAvatarConfig.DEFAULT),
    FM(2, "fm"),
    VIDEO_TALK(3, "video_talk"),
    VIDEO_TALK_CAMERA(4, "video_talk_camera"),
    MULTI_ANCHOR(5, "multi_anchor"),
    SHARE_VIDEO(6, "share_video"),
    SHARE_VIDEO_PRI(7, "share_video_pri"),
    KTV(8, "ktv"),
    KTV_CAMERA(9, "ktv_camera"),
    KTV_PRI(10, "ktv_pri"),
    EQUAL_TALK_ROOM(11, "equal_talk_room"),
    MVP(12, "mvp"),
    GAME_AUDIO(13, "game_audio"),
    PK_CROSS(14, "pk_cross");

    public final String nameStr;
    public final int value;

    public final String getNameStr() {
        return this.nameStr;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.nameStr;
    }

    InteractMode(int i, String str) {
        this.value = i;
        this.nameStr = str;
    }
}
