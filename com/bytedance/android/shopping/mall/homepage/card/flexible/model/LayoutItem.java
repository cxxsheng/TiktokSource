package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import X.C0N1T;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LayoutItem implements Serializable {
    public static final C0N1T Companion = new Object() { // from class: X.0N1T
    };
    public static final String TYPE = "type";

    @SerializedName("id")
    public final String id;

    @SerializedName("is_container")
    public final Boolean isContainer;

    @SerializedName("items")
    public final List<LayoutItem> items;

    @SerializedName("params")
    public final BaseComponentParams params;

    @SerializedName("type")
    public final String type;

    public final LayoutItem copy(String str, String str2, Boolean bool, BaseComponentParams baseComponentParams, List<LayoutItem> list) {
        return new LayoutItem(str, str2, bool, baseComponentParams, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutItem)) {
            return false;
        }
        LayoutItem layoutItem = (LayoutItem) obj;
        return Intrinsics.areEqual(this.id, layoutItem.id) && Intrinsics.areEqual(this.type, layoutItem.type) && Intrinsics.areEqual(this.isContainer, layoutItem.isContainer) && Intrinsics.areEqual(this.params, layoutItem.params) && Intrinsics.areEqual(this.items, layoutItem.items);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isContainer;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        BaseComponentParams baseComponentParams = this.params;
        int iHashCode4 = (iHashCode3 + (baseComponentParams == null ? 0 : baseComponentParams.hashCode())) * 31;
        List<LayoutItem> list = this.items;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutItem(id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", isContainer=");
        sb.append(this.isContainer);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final List<LayoutItem> getItems() {
        return this.items;
    }

    public final BaseComponentParams getParams() {
        return this.params;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean isContainer() {
        return this.isContainer;
    }

    public LayoutItem() {
        this(null, null, Boolean.FALSE, null, null);
    }

    public LayoutItem(String str, String str2, Boolean bool, BaseComponentParams baseComponentParams, List<LayoutItem> list) {
        this.id = str;
        this.type = str2;
        this.isContainer = bool;
        this.params = baseComponentParams;
        this.items = list;
    }
}
