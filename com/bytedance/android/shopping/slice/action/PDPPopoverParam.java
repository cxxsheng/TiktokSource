package com.bytedance.android.shopping.slice.action;

import X.C0D16;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPPopoverParam implements Serializable {
    public static final C0D16 Companion = new Object() { // from class: X.0D16
    };
    public static final String TYPE = "type";

    @SerializedName("menu_items")
    public final List<MenuItem> menuItems;

    public final PDPPopoverParam copy(List<MenuItem> list) {
        return new PDPPopoverParam(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PDPPopoverParam) && Intrinsics.areEqual(this.menuItems, ((PDPPopoverParam) obj).menuItems);
    }

    public int hashCode() {
        List<MenuItem> list = this.menuItems;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPPopoverParam(menuItems=");
        sb.append(this.menuItems);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MenuItem> getMenuItems() {
        return this.menuItems;
    }

    public PDPPopoverParam() {
        this(null);
    }

    public PDPPopoverParam(List<MenuItem> list) {
        this.menuItems = list;
    }
}
