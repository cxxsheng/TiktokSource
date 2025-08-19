package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes13.dex */
public final class ItemDetail implements Serializable {

    @SerializedName("item_id")
    public String itemId;

    public String toString() {
        String str = this.itemId;
        if (str == null) {
            return "";
        }
        return str;
    }
}
