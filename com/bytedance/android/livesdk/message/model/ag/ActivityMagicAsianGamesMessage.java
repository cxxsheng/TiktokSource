package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ActivityMagicAsianGamesMessage")
/* loaded from: classes51.dex */
public class ActivityMagicAsianGamesMessage extends BaseLiveMessage {

    @SerializedName("collect")
    public CollectModule collect;

    @SerializedName("hot_live")
    public LatestNewsModule hot_live;

    @SerializedName("medal_list")
    public MedalRankListModule medal_list;

    @SerializedName("platform")
    public int platform;

    @SerializedName("popular_star")
    public ScheduleModule popular_star;

    @SerializedName("push_content")
    public String push_content;

    @SerializedName("push_id")
    public String push_id;

    @SerializedName("video_card")
    public VideoCardPushModule video_card;

    public ActivityMagicAsianGamesMessage() {
        this.type = MessageType.ACTIVITY_MAGIC_ASIAN_GAMES_MESSAGE;
    }
}
