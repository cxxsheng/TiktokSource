package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes46.dex */
public final class PageStruct implements Serializable {

    @SerializedName("cursor")
    public final Integer cursor;

    @SerializedName("more")
    public final boolean more;

    public final Integer getCursor() {
        return this.cursor;
    }

    public final boolean getMore() {
        return this.more;
    }
}
