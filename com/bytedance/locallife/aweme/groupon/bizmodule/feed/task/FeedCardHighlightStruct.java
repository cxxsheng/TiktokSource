package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class FeedCardHighlightStruct {

    @SerializedName("frame_attr")
    public final CardFrameAttr frameAttr;

    @SerializedName("index")
    public final int index;

    public final CardFrameAttr getFrameAttr() {
        return this.frameAttr;
    }

    public final int getIndex() {
        return this.index;
    }

    public FeedCardHighlightStruct() {
        this(-1, null);
    }

    public FeedCardHighlightStruct(int i, CardFrameAttr cardFrameAttr) {
        this.index = i;
        this.frameAttr = cardFrameAttr;
    }
}
