package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCpsInfo implements Serializable {

    @SerializedName("poi_extra_content")
    public String poiExtraContent;

    @SerializedName("cps_info_str")
    public String value;

    public final PoiCpsInfo copy(String str, String str2) {
        return new PoiCpsInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCpsInfo)) {
            return false;
        }
        PoiCpsInfo poiCpsInfo = (PoiCpsInfo) obj;
        return Intrinsics.areEqual(this.value, poiCpsInfo.value) && Intrinsics.areEqual(this.poiExtraContent, poiCpsInfo.poiExtraContent);
    }

    public int hashCode() {
        String str = this.value;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.poiExtraContent;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCpsInfo(value=");
        sb.append(this.value);
        sb.append(", poiExtraContent=");
        sb.append(this.poiExtraContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPoiExtraContent() {
        return this.poiExtraContent;
    }

    public final String getValue() {
        return this.value;
    }

    public PoiCpsInfo() {
        this(null, null);
    }

    public final void setPoiExtraContent(String str) {
        this.poiExtraContent = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public PoiCpsInfo(String str, String str2) {
        this.value = str;
        this.poiExtraContent = str2;
    }
}
