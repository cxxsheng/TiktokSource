package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RoomInfoStruct {

    @SerializedName("tags")
    public final List<NearbyVideoAttribute.GrouponBottomTag> tags;

    public final RoomInfoStruct copy(List<? extends NearbyVideoAttribute.GrouponBottomTag> list) {
        return new RoomInfoStruct(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RoomInfoStruct) && Intrinsics.areEqual(this.tags, ((RoomInfoStruct) obj).tags);
    }

    public int hashCode() {
        List<NearbyVideoAttribute.GrouponBottomTag> list = this.tags;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomInfoStruct(tags=");
        sb.append(this.tags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NearbyVideoAttribute.GrouponBottomTag> getTags() {
        return this.tags;
    }

    public RoomInfoStruct() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoomInfoStruct(List<? extends NearbyVideoAttribute.GrouponBottomTag> list) {
        this.tags = list;
    }
}
