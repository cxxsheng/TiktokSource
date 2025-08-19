package com.ss.android.ugc.aweme.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SpecialTopicLiveCardStruct implements Serializable {

    @SerializedName("rooms")
    public final List<Object> rooms;

    public final SpecialTopicLiveCardStruct copy(List<Object> list) {
        return new SpecialTopicLiveCardStruct(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SpecialTopicLiveCardStruct) && Intrinsics.areEqual(this.rooms, ((SpecialTopicLiveCardStruct) obj).rooms);
    }

    public int hashCode() {
        List<Object> list = this.rooms;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialTopicLiveCardStruct(rooms=");
        sb.append(this.rooms);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getRooms() {
        return this.rooms;
    }

    public SpecialTopicLiveCardStruct() {
        this(null);
    }

    public SpecialTopicLiveCardStruct(List<Object> list) {
        this.rooms = list;
    }
}
