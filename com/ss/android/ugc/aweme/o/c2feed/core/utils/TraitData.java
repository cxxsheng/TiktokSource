package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TraitData implements Serializable {

    @SerializedName("sd")
    public final Long duration;

    @SerializedName("id")
    public final String id;

    public final TraitData copy(String str, Long l) {
        return new TraitData(str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TraitData)) {
            return false;
        }
        TraitData traitData = (TraitData) obj;
        return Intrinsics.areEqual(this.id, traitData.id) && Intrinsics.areEqual(this.duration, traitData.duration);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.duration;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraitData(id=");
        sb.append(this.id);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getId() {
        return this.id;
    }

    public TraitData() {
        this(null, null);
    }

    public TraitData(String str, Long l) {
        this.id = str;
        this.duration = l;
    }
}
