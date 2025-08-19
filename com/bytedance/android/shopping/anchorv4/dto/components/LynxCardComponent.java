package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxCardComponent implements Serializable {

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String data;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("wrap_content")
    public final boolean wrapContent;

    public final LynxCardComponent copy(String str, String str2, Integer num, boolean z) {
        return new LynxCardComponent(str, str2, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxCardComponent)) {
            return false;
        }
        LynxCardComponent lynxCardComponent = (LynxCardComponent) obj;
        return Intrinsics.areEqual(this.data, lynxCardComponent.data) && Intrinsics.areEqual(this.schema, lynxCardComponent.schema) && Intrinsics.areEqual(this.height, lynxCardComponent.height) && this.wrapContent == lynxCardComponent.wrapContent;
    }

    public int hashCode() {
        String str = this.data;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.height;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.wrapContent ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCardComponent(data=");
        sb.append(this.data);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", wrapContent=");
        sb.append(this.wrapContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean getWrapContent() {
        return this.wrapContent;
    }

    public LynxCardComponent() {
        this(null, null, null, false);
    }

    public LynxCardComponent(String str, String str2, Integer num, boolean z) {
        this.data = str;
        this.schema = str2;
        this.height = num;
        this.wrapContent = z;
    }
}
