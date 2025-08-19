package com.ss.android.ugc.aweme.pad_impl.landing_task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PadTaskInfo {

    @SerializedName("id")
    public String id;

    @SerializedName("schema")
    public String schema;

    public final PadTaskInfo copy(String str, String str2) {
        return new PadTaskInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadTaskInfo)) {
            return false;
        }
        PadTaskInfo padTaskInfo = (PadTaskInfo) obj;
        return Intrinsics.areEqual(this.id, padTaskInfo.id) && Intrinsics.areEqual(this.schema, padTaskInfo.schema);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadTaskInfo(id=");
        sb.append(this.id);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSchema() {
        return this.schema;
    }

    public PadTaskInfo() {
        this(null, null);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public PadTaskInfo(String str, String str2) {
        this.id = str;
        this.schema = str2;
    }
}
