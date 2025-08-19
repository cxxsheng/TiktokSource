package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.VideoBigCard")
/* loaded from: classes51.dex */
public class VideoBigCard {

    @SerializedName("background_url")
    public String background_url;

    @SerializedName("card_type")
    public int card_type;

    @SerializedName("corner_mark")
    public CornerMark corner_mark;

    @SerializedName("cover_url")
    public String cover_url;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_match")
    public boolean is_match;

    @SerializedName("link_info")
    public LinkInfo link_info;

    @SerializedName("stats_param")
    public StatsParam stats_param;

    @SerializedName("sub_title")
    public String sub_title;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("unique_id")
    public String unique_id;

    @SerializedName("video_size")
    public VideoCardSize video_size;

    @SerializedName("video_source")
    public String video_source;

    @ProtoMessage("webcast.im.VideoBigCard.CornerMark")
    public static class CornerMark {

        @SerializedName("show")
        public boolean show;

        @SerializedName("type")
        public int type;
    }
}
