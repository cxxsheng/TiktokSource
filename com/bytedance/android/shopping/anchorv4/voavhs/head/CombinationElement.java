package com.bytedance.android.shopping.anchorv4.voavhs.head;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CombinationElement implements Serializable {

    @SerializedName("tags")
    public final List<CombinationTagElement> tags;

    public final CombinationElement copy(List<CombinationTagElement> list) {
        return new CombinationElement(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CombinationElement) && Intrinsics.areEqual(this.tags, ((CombinationElement) obj).tags);
    }

    public int hashCode() {
        List<CombinationTagElement> list = this.tags;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinationElement(tags=");
        sb.append(this.tags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CombinationTagElement> getTags() {
        return this.tags;
    }

    public CombinationElement() {
        this(null);
    }

    public CombinationElement(List<CombinationTagElement> list) {
        this.tags = list;
    }
}
