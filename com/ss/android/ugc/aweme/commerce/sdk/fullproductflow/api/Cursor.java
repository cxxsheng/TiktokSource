package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class Cursor implements Serializable {

    @SerializedName("cursor")
    public String cursor = "";

    @SerializedName("has_more")
    public boolean hasMore;

    public final String getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final void setCursor(String str) {
        this.cursor = str;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }
}
