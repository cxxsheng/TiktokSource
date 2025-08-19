package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ParamPredicate extends VersionSection implements Serializable {

    @SerializedName("allowed")
    public final List<Object> allowed;

    @SerializedName("error_msg")
    public final String errorMsg;

    @SerializedName("forbidden")
    public final List<Object> forbidden;

    @SerializedName("name")
    public final String name;

    @SerializedName("parent_name")
    public final String parentName;

    @SerializedName("required")
    public final Boolean required;

    @SerializedName("type")
    public final String type;

    public final ParamPredicate copy(String str, Boolean bool, String str2, List<? extends Object> list, List<? extends Object> list2, String str3, String str4) {
        return new ParamPredicate(str, bool, str2, list, list2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamPredicate)) {
            return false;
        }
        ParamPredicate paramPredicate = (ParamPredicate) obj;
        return Intrinsics.areEqual(this.name, paramPredicate.name) && Intrinsics.areEqual(this.required, paramPredicate.required) && Intrinsics.areEqual(this.type, paramPredicate.type) && Intrinsics.areEqual(this.allowed, paramPredicate.allowed) && Intrinsics.areEqual(this.forbidden, paramPredicate.forbidden) && Intrinsics.areEqual(this.errorMsg, paramPredicate.errorMsg) && Intrinsics.areEqual(this.parentName, paramPredicate.parentName);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.required;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.allowed;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.forbidden;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.errorMsg;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.parentName;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamPredicate(name=");
        sb.append(this.name);
        sb.append(", required=");
        sb.append(this.required);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", allowed=");
        sb.append(this.allowed);
        sb.append(", forbidden=");
        sb.append(this.forbidden);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", parentName=");
        sb.append(this.parentName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getAllowed() {
        return this.allowed;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final List<Object> getForbidden() {
        return this.forbidden;
    }

    public final String getName() {
        return this.name;
    }

    public final String getParentName() {
        return this.parentName;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public final String getType() {
        return this.type;
    }

    public ParamPredicate() {
        this(null, null, null, null, null, null, null);
    }

    public ParamPredicate(String str, Boolean bool, String str2, List<? extends Object> list, List<? extends Object> list2, String str3, String str4) {
        this.name = str;
        this.required = bool;
        this.type = str2;
        this.allowed = list;
        this.forbidden = list2;
        this.errorMsg = str3;
        this.parentName = str4;
    }
}
