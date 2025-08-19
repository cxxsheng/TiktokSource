package com.ss.android.ugc.aweme.dito.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MobDiffItem implements Serializable {

    @SerializedName("name")
    public final String name;

    @SerializedName("nodeTag")
    public final String nodeTag;

    @SerializedName("rec")
    public final String rec;

    @SerializedName("type")
    public final int type;

    public final MobDiffItem copy(int i, String str, String str2, String str3) {
        return new MobDiffItem(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobDiffItem)) {
            return false;
        }
        MobDiffItem mobDiffItem = (MobDiffItem) obj;
        return this.type == mobDiffItem.type && Intrinsics.areEqual(this.rec, mobDiffItem.rec) && Intrinsics.areEqual(this.name, mobDiffItem.name) && Intrinsics.areEqual(this.nodeTag, mobDiffItem.nodeTag);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.rec;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nodeTag;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobDiffItem(type=");
        sb.append(this.type);
        sb.append(", rec=");
        sb.append(this.rec);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", nodeTag=");
        sb.append(this.nodeTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final String getNodeTag() {
        return this.nodeTag;
    }

    public final String getRec() {
        return this.rec;
    }

    public final int getType() {
        return this.type;
    }

    public MobDiffItem(int i, String str, String str2, String str3) {
        this.type = i;
        this.rec = str;
        this.name = str2;
        this.nodeTag = str3;
    }
}
