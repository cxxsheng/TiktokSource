package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UrlMapWithSize implements Serializable {

    @SerializedName("200*200")
    public final String coverUrl200;

    @SerializedName("400*400")
    public final String coverUrl400;

    public final UrlMapWithSize copy(String str, String str2) {
        return new UrlMapWithSize(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlMapWithSize)) {
            return false;
        }
        UrlMapWithSize urlMapWithSize = (UrlMapWithSize) obj;
        return Intrinsics.areEqual(this.coverUrl200, urlMapWithSize.coverUrl200) && Intrinsics.areEqual(this.coverUrl400, urlMapWithSize.coverUrl400);
    }

    public int hashCode() {
        String str = this.coverUrl200;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coverUrl400;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlMapWithSize(coverUrl200=");
        sb.append(this.coverUrl200);
        sb.append(", coverUrl400=");
        sb.append(this.coverUrl400);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverUrl200() {
        return this.coverUrl200;
    }

    public final String getCoverUrl400() {
        return this.coverUrl400;
    }

    public UrlMapWithSize() {
        this(null, null);
    }

    public UrlMapWithSize(String str, String str2) {
        this.coverUrl200 = str;
        this.coverUrl400 = str2;
    }
}
