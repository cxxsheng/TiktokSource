package com.bytedance.android.livesdkapi.depend.model.live;

import X.C2534109pg;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RoomInteractData")
/* loaded from: classes51.dex */
public class RoomInteractData {

    @SerializedName("landscape_comment_style")
    public long LIZ;

    @SerializedName("vs_component_extra")
    public IEpisodeExtraInfo LIZIZ;

    @SerializedName("public_screen_speed_conf")
    public PublicScreenSpeedConfig LIZJ;

    @SerializedName("public_room_intro_label")
    public RoomIntroLabel LIZLLL;

    @SerializedName("input_default_config")
    public C2534109pg LJ;

    @SerializedName("low_pcu_guide_info")
    public LowPcuGuideData LJFF;

    @SerializedName("featured_public_screen_data")
    public PSSelectedMessageInfo selectedMessageInfo;
}
