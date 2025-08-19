package com.bytedance.android.shopping.feed.cardlist.framework.model;

import X.C342520DOd;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class InflowCardListResponse extends CommerceBaseResponse {

    @SerializedName("cursor")
    public final C342520DOd cursor;

    @SerializedName("feeds")
    public final List<InflowListItem> items;

    public final C342520DOd getCursor() {
        return this.cursor;
    }

    public final List<InflowListItem> getItems() {
        return this.items;
    }
}
