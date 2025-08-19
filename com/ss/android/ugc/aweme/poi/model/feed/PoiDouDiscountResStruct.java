package com.ss.android.ugc.aweme.poi.model.feed;

import X.C2081907yw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiDouDiscountResStruct implements Serializable {
    public static final C2081907yw Companion = new Object() { // from class: X.07yw
    };
    public static final long serialVersionUID = 1;

    @SerializedName("tabs")
    public final List<Object> tabs;

    public final PoiDouDiscountResStruct copy(List<Object> list) {
        return new PoiDouDiscountResStruct(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiDouDiscountResStruct) && Intrinsics.areEqual(this.tabs, ((PoiDouDiscountResStruct) obj).tabs);
    }

    public int hashCode() {
        List<Object> list = this.tabs;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDouDiscountResStruct(tabs=");
        sb.append(this.tabs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getTabs() {
        return this.tabs;
    }

    public PoiDouDiscountResStruct() {
        this(null);
    }

    public PoiDouDiscountResStruct(List<Object> list) {
        this.tabs = list;
    }
}
