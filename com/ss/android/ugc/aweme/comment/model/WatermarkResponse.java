package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class WatermarkResponse {

    @SerializedName("algorithm")
    public final String algorithm;

    @SerializedName("com_bk_link")
    public final String comLink;

    @SerializedName("is_gray")
    public final boolean is_gray;

    @SerializedName("link")
    public final String link;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WatermarkResponse)) {
            return false;
        }
        WatermarkResponse watermarkResponse = (WatermarkResponse) obj;
        return Intrinsics.areEqual(this.link, watermarkResponse.link) && Intrinsics.areEqual(this.comLink, watermarkResponse.comLink) && Intrinsics.areEqual(this.algorithm, watermarkResponse.algorithm) && this.is_gray == watermarkResponse.is_gray;
    }

    public final int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.comLink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.algorithm;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.is_gray ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatermarkResponse(link=");
        sb.append(this.link);
        sb.append(", comLink=");
        sb.append(this.comLink);
        sb.append(", algorithm=");
        sb.append(this.algorithm);
        sb.append(", is_gray=");
        sb.append(this.is_gray);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.comLink;
    }

    public final String LIZIZ() {
        return this.link;
    }

    public WatermarkResponse() {
        this(null, null, null, false);
    }

    public WatermarkResponse(String str, String str2, String str3, boolean z) {
        this.link = str;
        this.comLink = str2;
        this.algorithm = str3;
        this.is_gray = z;
    }
}
