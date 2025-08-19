package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.TextExtraItem")
/* loaded from: classes51.dex */
public class PublishItemTextExtraInfo {

    @SerializedName("start")
    public int start;

    @SerializedName("stop")
    public int stop;

    @SerializedName("type")
    public int type;

    @SerializedName("user_id")
    public String userId;
}
