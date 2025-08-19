package com.ss.android.ugc.aweme.services.binding;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MaterialBindingDataSource implements Serializable {

    @SerializedName("source_id")
    public final String sourceId;

    @SerializedName("source_type")
    public final Integer sourceType;

    public final MaterialBindingDataSource copy(Integer num, String str) {
        return new MaterialBindingDataSource(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialBindingDataSource)) {
            return false;
        }
        MaterialBindingDataSource materialBindingDataSource = (MaterialBindingDataSource) obj;
        return Intrinsics.areEqual(this.sourceType, materialBindingDataSource.sourceType) && Intrinsics.areEqual(this.sourceId, materialBindingDataSource.sourceId);
    }

    public int hashCode() {
        Integer num = this.sourceType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.sourceId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialBindingDataSource(sourceType=");
        sb.append(this.sourceType);
        sb.append(", sourceId=");
        sb.append(this.sourceId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public MaterialBindingDataSource() {
        this(null, null);
    }

    public MaterialBindingDataSource(Integer num, String str) {
        this.sourceType = num;
        this.sourceId = str;
    }
}
