package com.bytedance.android.shopping.slice.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MenuItem implements Serializable {

    @SerializedName("fields")
    public final Fields fields;

    @SerializedName("menu_params")
    public final MenuParams menuParams;

    @SerializedName("type")
    public final String type;

    public final MenuItem copy(String str, Fields fields, MenuParams menuParams) {
        return new MenuItem(str, fields, menuParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuItem)) {
            return false;
        }
        MenuItem menuItem = (MenuItem) obj;
        return Intrinsics.areEqual(this.type, menuItem.type) && Intrinsics.areEqual(this.fields, menuItem.fields) && Intrinsics.areEqual(this.menuParams, menuItem.menuParams);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Fields fields = this.fields;
        int iHashCode2 = (iHashCode + (fields == null ? 0 : fields.hashCode())) * 31;
        MenuParams menuParams = this.menuParams;
        return iHashCode2 + (menuParams != null ? menuParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MenuItem(type=");
        sb.append(this.type);
        sb.append(", fields=");
        sb.append(this.fields);
        sb.append(", menuParams=");
        sb.append(this.menuParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Fields getFields() {
        return this.fields;
    }

    public final MenuParams getMenuParams() {
        return this.menuParams;
    }

    public final String getType() {
        return this.type;
    }

    public MenuItem() {
        this(null, null, null);
    }

    public MenuItem(String str, Fields fields, MenuParams menuParams) {
        this.type = str;
        this.fields = fields;
        this.menuParams = menuParams;
    }
}
