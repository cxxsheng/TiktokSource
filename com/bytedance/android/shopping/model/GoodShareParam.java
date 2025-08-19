package com.bytedance.android.shopping.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class GoodShareParam {
    public String authorId;
    public String shopId;

    public final GoodShareParam copy(String str, String str2) {
        return new GoodShareParam(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodShareParam)) {
            return false;
        }
        GoodShareParam goodShareParam = (GoodShareParam) obj;
        return Intrinsics.areEqual(this.authorId, goodShareParam.authorId) && Intrinsics.areEqual(this.shopId, goodShareParam.shopId);
    }

    public int hashCode() {
        String str = this.authorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shopId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodShareParam(authorId=");
        sb.append(this.authorId);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public GoodShareParam() {
        this(null, null);
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public GoodShareParam(String str, String str2) {
        this.authorId = str;
        this.shopId = str2;
    }
}
