package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class Schema {

    @SerializedName("bcm")
    public final Map<String, Object> bcm;

    @SerializedName("btm")
    public final String btm;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final SchemaExtra extra;

    @SerializedName("link")
    public final String link;

    public final Schema copy(String str, String str2, Map<String, ? extends Object> map, SchemaExtra schemaExtra) {
        return new Schema(str, str2, map, schemaExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Schema)) {
            return false;
        }
        Schema schema = (Schema) obj;
        return Intrinsics.areEqual(this.link, schema.link) && Intrinsics.areEqual(this.btm, schema.btm) && Intrinsics.areEqual(this.bcm, schema.bcm) && Intrinsics.areEqual(this.extra, schema.extra);
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.btm;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.bcm;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        SchemaExtra schemaExtra = this.extra;
        return iHashCode3 + (schemaExtra != null ? schemaExtra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Schema(link=");
        sb.append(this.link);
        sb.append(", btm=");
        sb.append(this.btm);
        sb.append(", bcm=");
        sb.append(this.bcm);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getBcm() {
        return this.bcm;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final SchemaExtra getExtra() {
        return this.extra;
    }

    public final String getLink() {
        return this.link;
    }

    public Schema() {
        this(null, null, null, null);
    }

    public Schema(String str, String str2, Map<String, ? extends Object> map, SchemaExtra schemaExtra) {
        this.link = str;
        this.btm = str2;
        this.bcm = map;
        this.extra = schemaExtra;
    }
}
