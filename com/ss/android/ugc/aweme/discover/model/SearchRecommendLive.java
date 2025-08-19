package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public class SearchRecommendLive {

    @SerializedName("data")
    public Room liveRoomStruct;

    @SerializedName("rid")
    public String rid;

    @SerializedName("type")
    public int type;
}
