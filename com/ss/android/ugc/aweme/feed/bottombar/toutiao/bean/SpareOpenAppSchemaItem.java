package com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SpareOpenAppSchemaItem {

    @SerializedName(Constants.PACKAGE_NAME)
    public String packageName;

    @SerializedName("schema")
    public String schema;

    public final SpareOpenAppSchemaItem copy(String str, String str2) {
        return new SpareOpenAppSchemaItem(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpareOpenAppSchemaItem)) {
            return false;
        }
        SpareOpenAppSchemaItem spareOpenAppSchemaItem = (SpareOpenAppSchemaItem) obj;
        return Intrinsics.areEqual(this.packageName, spareOpenAppSchemaItem.packageName) && Intrinsics.areEqual(this.schema, spareOpenAppSchemaItem.schema);
    }

    public int hashCode() {
        String str = this.packageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpareOpenAppSchemaItem(packageName=");
        sb.append(this.packageName);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getSchema() {
        return this.schema;
    }

    public SpareOpenAppSchemaItem() {
        this(null, null);
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public SpareOpenAppSchemaItem(String str, String str2) {
        this.packageName = str;
        this.schema = str2;
    }
}
