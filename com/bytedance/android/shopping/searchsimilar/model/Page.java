package com.bytedance.android.shopping.searchsimilar.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class Page implements Serializable {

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
