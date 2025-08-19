package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import X.C0N1S;
import X.C590980Mzt;
import X.C590990Mzu;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ComponentDataItem {
    public static final C0N1S Companion = new Object() { // from class: X.0N1S
    };
    public static final String TYPE = "type";

    @SerializedName("component_events")
    public final List<C590980Mzt> componentEvents;

    @SerializedName("data")
    public final Object data;

    @SerializedName("global_events")
    public final List<C590990Mzu> globalEvents;

    @SerializedName("id")
    public final String id;

    @SerializedName("type")
    public final String type;

    public final ComponentDataItem copy(String str, String str2, Object obj, List<C590980Mzt> list, List<C590990Mzu> list2) {
        return new ComponentDataItem(str, str2, obj, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentDataItem)) {
            return false;
        }
        ComponentDataItem componentDataItem = (ComponentDataItem) obj;
        return Intrinsics.areEqual(this.id, componentDataItem.id) && Intrinsics.areEqual(this.type, componentDataItem.type) && Intrinsics.areEqual(this.data, componentDataItem.data) && Intrinsics.areEqual(this.componentEvents, componentDataItem.componentEvents) && Intrinsics.areEqual(this.globalEvents, componentDataItem.globalEvents);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.data;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        List<C590980Mzt> list = this.componentEvents;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<C590990Mzu> list2 = this.globalEvents;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentDataItem(id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", componentEvents=");
        sb.append(this.componentEvents);
        sb.append(", globalEvents=");
        sb.append(this.globalEvents);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C590980Mzt> getComponentEvents() {
        return this.componentEvents;
    }

    public final Object getData() {
        return this.data;
    }

    public final List<C590990Mzu> getGlobalEvents() {
        return this.globalEvents;
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public ComponentDataItem() {
        this(null, null, null, null, null);
    }

    public ComponentDataItem(String str, String str2, Object obj, List<C590980Mzt> list, List<C590990Mzu> list2) {
        this.id = str;
        this.type = str2;
        this.data = obj;
        this.componentEvents = list;
        this.globalEvents = list2;
    }
}
