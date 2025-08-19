package com.bytedance.locallife.host.search;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class CommentExtraInfo implements Serializable {

    @SerializedName("display")
    public final boolean display;

    @SerializedName("highlight")
    public final String highlight;

    @SerializedName("qrec_for_search")
    public final String qrecForSearch;

    @SerializedName("rel_info")
    public final String relInfo;

    public final boolean getDisplay() {
        return this.display;
    }

    public final String getHighlight() {
        return this.highlight;
    }

    public final String getQrecForSearch() {
        return this.qrecForSearch;
    }

    public final String getRelInfo() {
        return this.relInfo;
    }
}
