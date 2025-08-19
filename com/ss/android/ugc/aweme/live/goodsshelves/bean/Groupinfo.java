package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class Groupinfo implements Serializable {

    @SerializedName("group_count")
    public final int groupCount;

    @SerializedName("group_order")
    public final int groupOrder;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.groupCount), Integer.valueOf(this.groupOrder)};
    }

    public final Groupinfo copy(int i, int i2) {
        return new Groupinfo(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Groupinfo) {
            return CheckNpe.checkEqual(((Groupinfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Groupinfo:%s,%s", LIZ());
    }

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final int getGroupOrder() {
        return this.groupOrder;
    }

    public Groupinfo() {
        this(0, 0);
    }

    public Groupinfo(int i, int i2) {
        this.groupCount = i;
        this.groupOrder = i2;
    }
}
