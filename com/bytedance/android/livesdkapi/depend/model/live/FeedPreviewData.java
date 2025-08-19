package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@IgnoreProtoFieldCheck
/* loaded from: classes16.dex */
public final class FeedPreviewData {

    @SerializedName("fields")
    public final List<String> fields;

    @SerializedName("room")
    public final Room room;

    public final List<String> getFields() {
        return this.fields;
    }

    public final Room getRoom() {
        return this.room;
    }
}
