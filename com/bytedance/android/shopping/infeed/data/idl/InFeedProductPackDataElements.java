package com.bytedance.android.shopping.infeed.data.idl;

import X.C20618315fO;
import X.C20619915fe;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class InFeedProductPackDataElements implements Serializable {

    @SerializedName("author")
    public final C20619915fe author;

    @SerializedName("products")
    public final List<C20618315fO> products;

    public final C20619915fe getAuthor() {
        return this.author;
    }

    public final List<C20618315fO> getProducts() {
        return this.products;
    }

    public InFeedProductPackDataElements() {
        this(null, null);
    }

    public InFeedProductPackDataElements(List<C20618315fO> list, C20619915fe c20619915fe) {
        this.products = list;
        this.author = c20619915fe;
    }
}
