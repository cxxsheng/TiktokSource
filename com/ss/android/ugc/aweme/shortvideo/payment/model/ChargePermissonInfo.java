package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChargePermissonInfo implements Serializable {

    @SerializedName("deny_sub_types")
    public final ArrayList<Integer> denySubTypes;

    @SerializedName("permission")
    public final Boolean permission;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("schema_text")
    public final String schema_text;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final Integer type;

    public final ChargePermissonInfo copy(Integer num, String str, Boolean bool, String str2, String str3, ArrayList<Integer> arrayList) {
        return new ChargePermissonInfo(num, str, bool, str2, str3, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChargePermissonInfo)) {
            return false;
        }
        ChargePermissonInfo chargePermissonInfo = (ChargePermissonInfo) obj;
        return Intrinsics.areEqual(this.type, chargePermissonInfo.type) && Intrinsics.areEqual(this.text, chargePermissonInfo.text) && Intrinsics.areEqual(this.permission, chargePermissonInfo.permission) && Intrinsics.areEqual(this.schema, chargePermissonInfo.schema) && Intrinsics.areEqual(this.schema_text, chargePermissonInfo.schema_text) && Intrinsics.areEqual(this.denySubTypes, chargePermissonInfo.denySubTypes);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.permission;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema_text;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayList<Integer> arrayList = this.denySubTypes;
        return iHashCode5 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChargePermissonInfo(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", permission=");
        sb.append(this.permission);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", schema_text=");
        sb.append(this.schema_text);
        sb.append(", denySubTypes=");
        sb.append(this.denySubTypes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<Integer> getDenySubTypes() {
        return this.denySubTypes;
    }

    public final Boolean getPermission() {
        return this.permission;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSchema_text() {
        return this.schema_text;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getType() {
        return this.type;
    }

    public ChargePermissonInfo() {
        this(null, null, null, null, null, null);
    }

    public ChargePermissonInfo(Integer num, String str, Boolean bool, String str2, String str3, ArrayList<Integer> arrayList) {
        this.type = num;
        this.text = str;
        this.permission = bool;
        this.schema = str2;
        this.schema_text = str3;
        this.denySubTypes = arrayList;
    }
}
