package com.ss.android.ugc.aweme.commercialize.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ExtJson implements Serializable {

    @SerializedName("item_ext")
    public final ItemExt extItem;

    public final ExtJson copy(ItemExt itemExt) {
        return new ExtJson(itemExt);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExtJson) && Intrinsics.areEqual(this.extItem, ((ExtJson) obj).extItem);
    }

    public int hashCode() {
        ItemExt itemExt = this.extItem;
        if (itemExt == null) {
            return 0;
        }
        return itemExt.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtJson(extItem=");
        sb.append(this.extItem);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ItemExt getExtItem() {
        return this.extItem;
    }

    public ExtJson() {
        this(null);
    }

    public ExtJson(ItemExt itemExt) {
        this.extItem = itemExt;
    }
}
