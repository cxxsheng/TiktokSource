package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiSpu implements Serializable {

    @SerializedName("schema_type")
    public final Integer schemaType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url")
    public final String url;

    public final PoiSpu copy(Integer num, String str, String str2) {
        return new PoiSpu(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpu)) {
            return false;
        }
        PoiSpu poiSpu = (PoiSpu) obj;
        return Intrinsics.areEqual(this.schemaType, poiSpu.schemaType) && Intrinsics.areEqual(this.url, poiSpu.url) && Intrinsics.areEqual(this.title, poiSpu.title);
    }

    public int hashCode() {
        Integer num = this.schemaType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpu(schemaType=");
        sb.append(this.schemaType);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiSpu() {
        this(null, null, null);
    }

    public PoiSpu(Integer num, String str, String str2) {
        this.schemaType = num;
        this.url = str;
        this.title = str2;
    }
}
