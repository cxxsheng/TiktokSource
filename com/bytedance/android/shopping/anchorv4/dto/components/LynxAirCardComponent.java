package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxAirCardComponent implements Serializable {

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String data;

    @SerializedName("height")
    public final Integer height;

    @SerializedName("schema")
    public final String schema;

    public final LynxAirCardComponent copy(String str, String str2, Integer num) {
        return new LynxAirCardComponent(str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxAirCardComponent)) {
            return false;
        }
        LynxAirCardComponent lynxAirCardComponent = (LynxAirCardComponent) obj;
        return Intrinsics.areEqual(this.data, lynxAirCardComponent.data) && Intrinsics.areEqual(this.schema, lynxAirCardComponent.schema) && Intrinsics.areEqual(this.height, lynxAirCardComponent.height);
    }

    public int hashCode() {
        String str = this.data;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.height;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxAirCardComponent(data=");
        sb.append(this.data);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", height=");
        sb.append(this.height);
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

    public LynxAirCardComponent() {
        this(null, null, null);
    }

    public LynxAirCardComponent(String str, String str2, Integer num) {
        this.data = str;
        this.schema = str2;
        this.height = num;
    }
}
