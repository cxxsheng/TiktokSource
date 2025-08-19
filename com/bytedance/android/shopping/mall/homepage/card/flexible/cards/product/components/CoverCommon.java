package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CoverCommon {

    @SerializedName("cover")
    public final Cover cover;

    public final CoverCommon copy(Cover cover) {
        return new CoverCommon(cover);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CoverCommon) && Intrinsics.areEqual(this.cover, ((CoverCommon) obj).cover);
    }

    public int hashCode() {
        Cover cover = this.cover;
        if (cover == null) {
            return 0;
        }
        return cover.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverCommon(cover=");
        sb.append(this.cover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Cover getCover() {
        return this.cover;
    }

    public CoverCommon() {
        this(null);
    }

    public CoverCommon(Cover cover) {
        this.cover = cover;
    }
}
