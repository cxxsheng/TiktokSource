package com.bytedance.android.shopping.slice.action;

import X.C327780CmL;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LawHintParam implements Serializable {
    public static final C327780CmL Companion = new Object() { // from class: X.0CmL
    };

    @SerializedName("promotion_source")
    public final Long promotionSource;

    public final LawHintParam copy(Long l) {
        return new LawHintParam(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LawHintParam) && Intrinsics.areEqual(this.promotionSource, ((LawHintParam) obj).promotionSource);
    }

    public int hashCode() {
        Long l = this.promotionSource;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LawHintParam(promotionSource=");
        sb.append(this.promotionSource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getPromotionSource() {
        return this.promotionSource;
    }

    public LawHintParam() {
        this(0L);
    }

    public LawHintParam(Long l) {
        this.promotionSource = l;
    }
}
