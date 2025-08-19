package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class PageResponse implements Serializable {

    @SerializedName("more")
    public Boolean more;

    @SerializedName("post_back")
    public String postBack;

    public final Boolean getMore() {
        return this.more;
    }

    public final String getPostBack() {
        return this.postBack;
    }

    public final void setMore(Boolean bool) {
        this.more = bool;
    }

    public final void setPostBack(String str) {
        this.postBack = str;
    }
}
