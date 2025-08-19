package com.ss.android.ugc.aweme.pad_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PadLandingTask {

    @SerializedName("id")
    public String id;

    @SerializedName("schema")
    public String schema;

    @SerializedName("schema_type")
    public Integer schemaType;

    public final PadLandingTask copy(String str, String str2, Integer num) {
        return new PadLandingTask(str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadLandingTask)) {
            return false;
        }
        PadLandingTask padLandingTask = (PadLandingTask) obj;
        return Intrinsics.areEqual(this.id, padLandingTask.id) && Intrinsics.areEqual(this.schema, padLandingTask.schema) && Intrinsics.areEqual(this.schemaType, padLandingTask.schemaType);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.schemaType;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadLandingTask(id=");
        sb.append(this.id);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", schemaType=");
        sb.append(this.schemaType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public PadLandingTask() {
        this(null, null, null);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSchemaType(Integer num) {
        this.schemaType = num;
    }

    public PadLandingTask(String str, String str2, Integer num) {
        this.id = str;
        this.schema = str2;
        this.schemaType = num;
    }
}
