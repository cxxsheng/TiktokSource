package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PicSearchGoodsData implements Serializable {

    @SerializedName("data")
    public final PicSearchItemData data;

    public final PicSearchGoodsData copy(PicSearchItemData picSearchItemData) {
        return new PicSearchGoodsData(picSearchItemData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PicSearchGoodsData) && Intrinsics.areEqual(this.data, ((PicSearchGoodsData) obj).data);
    }

    public int hashCode() {
        PicSearchItemData picSearchItemData = this.data;
        if (picSearchItemData == null) {
            return 0;
        }
        return picSearchItemData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicSearchGoodsData(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PicSearchItemData getData() {
        return this.data;
    }

    public PicSearchGoodsData() {
        this(null);
    }

    public PicSearchGoodsData(PicSearchItemData picSearchItemData) {
        this.data = picSearchItemData;
    }
}
