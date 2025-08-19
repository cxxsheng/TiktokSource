package com.bytedance.android.shopping.anchorv4.voavhs.logistics;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OpenInfoMeta implements Serializable {

    @SerializedName("desc")
    public final String desc;

    @SerializedName("page_type")
    public final String pageType;

    @SerializedName("url")
    public final String url;

    public final OpenInfoMeta copy(String str, String str2, String str3) {
        return new OpenInfoMeta(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenInfoMeta)) {
            return false;
        }
        OpenInfoMeta openInfoMeta = (OpenInfoMeta) obj;
        return Intrinsics.areEqual(this.url, openInfoMeta.url) && Intrinsics.areEqual(this.pageType, openInfoMeta.pageType) && Intrinsics.areEqual(this.desc, openInfoMeta.desc);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenInfoMeta(url=");
        sb.append(this.url);
        sb.append(", pageType=");
        sb.append(this.pageType);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getUrl() {
        return this.url;
    }

    public OpenInfoMeta() {
        this(null, null, null);
    }

    public OpenInfoMeta(String str, String str2, String str3) {
        this.url = str;
        this.pageType = str2;
        this.desc = str3;
    }
}
