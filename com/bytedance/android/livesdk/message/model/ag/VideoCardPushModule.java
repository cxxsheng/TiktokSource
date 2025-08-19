package com.bytedance.android.livesdk.message.model.ag;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.VideoCardPushModule")
/* loaded from: classes51.dex */
public class VideoCardPushModule {

    @SerializedName("delete_list")
    public List<String> delete_list;

    @SerializedName("module_id")
    public long module_id;

    @SerializedName("module_version")
    public long module_version;

    @SerializedName("update_list")
    public List<VideoBigCard> update_list;
}
