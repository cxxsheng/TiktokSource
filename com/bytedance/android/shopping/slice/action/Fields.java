package com.bytedance.android.shopping.slice.action;

import X.C330710Cr4;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Fields implements Serializable {

    @SerializedName("btm_fields")
    public final C330710Cr4 btmFields;

    @SerializedName("click_actions")
    public final Map<String, Object> clickActions;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    public final Fields copy(String str, String str2, Map<String, ? extends Object> map, C330710Cr4 c330710Cr4) {
        return new Fields(str, str2, map, c330710Cr4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Fields)) {
            return false;
        }
        Fields fields = (Fields) obj;
        return Intrinsics.areEqual(this.text, fields.text) && Intrinsics.areEqual(this.schema, fields.schema) && Intrinsics.areEqual(this.clickActions, fields.clickActions) && Intrinsics.areEqual(this.btmFields, fields.btmFields);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.clickActions;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        C330710Cr4 c330710Cr4 = this.btmFields;
        return iHashCode3 + (c330710Cr4 != null ? c330710Cr4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fields(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", clickActions=");
        sb.append(this.clickActions);
        sb.append(", btmFields=");
        sb.append(this.btmFields);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C330710Cr4 getBtmFields() {
        return this.btmFields;
    }

    public final Map<String, Object> getClickActions() {
        return this.clickActions;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public Fields() {
        this(null, null, null, null);
    }

    public Fields(String str, String str2, Map<String, ? extends Object> map, C330710Cr4 c330710Cr4) {
        this.text = str;
        this.schema = str2;
        this.clickActions = map;
        this.btmFields = c330710Cr4;
    }
}
