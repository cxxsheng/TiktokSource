package com.bytedance.android.shopping.mall.homepage.card.flexible.model;

import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.Schema;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductExtra {

    @SerializedName("similar_link")
    public final Schema similarLink;

    public final ProductExtra copy(Schema schema) {
        return new ProductExtra(schema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProductExtra) && Intrinsics.areEqual(this.similarLink, ((ProductExtra) obj).similarLink);
    }

    public int hashCode() {
        Schema schema = this.similarLink;
        if (schema == null) {
            return 0;
        }
        return schema.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductExtra(similarLink=");
        sb.append(this.similarLink);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Schema getSimilarLink() {
        return this.similarLink;
    }

    public ProductExtra() {
        this(null);
    }

    public ProductExtra(Schema schema) {
        this.similarLink = schema;
    }
}
