package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Tab implements Serializable {

    @SerializedName("element_index_id")
    public final List<String> elementIndexId;

    @SerializedName("id")
    public final int id;

    @SerializedName("product_list")
    public final List<String> productList;

    public final Tab copy(List<String> list, List<String> list2, int i) {
        return new Tab(list, list2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tab)) {
            return false;
        }
        Tab tab = (Tab) obj;
        return Intrinsics.areEqual(this.elementIndexId, tab.elementIndexId) && Intrinsics.areEqual(this.productList, tab.productList) && this.id == tab.id;
    }

    public int hashCode() {
        List<String> list = this.elementIndexId;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.productList;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.id;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tab(elementIndexId=");
        sb.append(this.elementIndexId);
        sb.append(", productList=");
        sb.append(this.productList);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getElementIndexId() {
        return this.elementIndexId;
    }

    public final int getId() {
        return this.id;
    }

    public final List<String> getProductList() {
        return this.productList;
    }

    public Tab() {
        this(null, null, 1);
    }

    public Tab(List<String> list, List<String> list2, int i) {
        this.elementIndexId = list;
        this.productList = list2;
        this.id = i;
    }
}
