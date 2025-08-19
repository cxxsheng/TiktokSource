package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkMic.LinkMicBattleScore")
/* loaded from: classes51.dex */
public class LinkMicBattleScore {

    @SerializedName("score")
    public int score;

    @SerializedName("open_id")
    public String userId;
}
