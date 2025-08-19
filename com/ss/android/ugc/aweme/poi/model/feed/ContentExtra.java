package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ContentExtra implements Serializable {

    @SerializedName("rec_food_extra")
    public final RecFoodsDetailGroup recFoodExtra;

    public final ContentExtra copy(RecFoodsDetailGroup recFoodsDetailGroup) {
        return new ContentExtra(recFoodsDetailGroup);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ContentExtra) && Intrinsics.areEqual(this.recFoodExtra, ((ContentExtra) obj).recFoodExtra);
    }

    public int hashCode() {
        RecFoodsDetailGroup recFoodsDetailGroup = this.recFoodExtra;
        if (recFoodsDetailGroup == null) {
            return 0;
        }
        return recFoodsDetailGroup.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentExtra(recFoodExtra=");
        sb.append(this.recFoodExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RecFoodsDetailGroup getRecFoodExtra() {
        return this.recFoodExtra;
    }

    public ContentExtra() {
        this(null);
    }

    public ContentExtra(RecFoodsDetailGroup recFoodsDetailGroup) {
        this.recFoodExtra = recFoodsDetailGroup;
    }
}
