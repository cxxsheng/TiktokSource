package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes24.dex */
public final class PaymentUserItemsData implements Serializable {

    @SerializedName("cursor")
    public String cursor;

    @SerializedName("enable_bind")
    public boolean enableBind;

    @SerializedName("has_anchor_permission")
    public boolean hasAnchorPermission;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("item_list")
    public List<ItemDetail> itemList;
}
