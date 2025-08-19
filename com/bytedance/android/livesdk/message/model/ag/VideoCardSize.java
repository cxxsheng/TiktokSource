package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.VideoCardSize")
/* loaded from: classes51.dex */
public class VideoCardSize {

    @SerializedName("height")
    public long height;

    @SerializedName("width")
    public long width;
}
