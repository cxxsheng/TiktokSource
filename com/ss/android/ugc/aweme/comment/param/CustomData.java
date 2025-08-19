package com.ss.android.ugc.aweme.comment.param;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class CustomData implements Serializable {

    @SerializedName("custom_item")
    public List<? extends List<CustomItem>> customItem;

    public final List<List<CustomItem>> getCustomItem() {
        return this.customItem;
    }

    public final void setCustomItem(List<? extends List<CustomItem>> list) {
        this.customItem = list;
    }
}
