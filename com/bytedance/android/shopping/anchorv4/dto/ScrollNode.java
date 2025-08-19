package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ScrollNode implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("log_name")
    public final String logName;

    @SerializedName("name")
    public final String name;

    public final ScrollNode copy(String str, String str2, String str3) {
        return new ScrollNode(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollNode)) {
            return false;
        }
        ScrollNode scrollNode = (ScrollNode) obj;
        return Intrinsics.areEqual(this.name, scrollNode.name) && Intrinsics.areEqual(this.id, scrollNode.id) && Intrinsics.areEqual(this.logName, scrollNode.logName);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollNode(name=");
        sb.append(this.name);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", logName=");
        sb.append(this.logName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLogName() {
        return this.logName;
    }

    public final String getName() {
        return this.name;
    }

    public ScrollNode() {
        this(null, null, null);
    }

    public ScrollNode(String str, String str2, String str3) {
        this.name = str;
        this.id = str2;
        this.logName = str3;
    }
}
