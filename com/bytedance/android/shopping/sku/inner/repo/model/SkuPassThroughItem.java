package com.bytedance.android.shopping.sku.inner.repo.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public final class SkuPassThroughItem implements Serializable {
    public final transient Map<String, String> a;

    @SerializedName("data")
    public final String data;

    @SerializedName("to")
    public final List<String> to;

    public final String getData() {
        return this.data;
    }

    public final Map<String, String> getRawMap() {
        return this.a;
    }

    public final List<String> getTo() {
        return this.to;
    }

    public SkuPassThroughItem() {
        this(null, null, null);
    }

    public SkuPassThroughItem(List<String> list, String str, Map<String, String> map) {
        this.to = list;
        this.data = str;
        this.a = map;
    }
}
