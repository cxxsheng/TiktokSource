package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EventNodePatternDsl {

    @SerializedName("token")
    public String LIZ;

    @SerializedName("restrict")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventNodePatternDsl)) {
            return false;
        }
        EventNodePatternDsl eventNodePatternDsl = (EventNodePatternDsl) obj;
        return Intrinsics.areEqual(this.LIZ, eventNodePatternDsl.LIZ) && Intrinsics.areEqual(this.LIZIZ, eventNodePatternDsl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventNodePatternDsl(token=");
        sb.append(this.LIZ);
        sb.append(", restrict=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRestrict() {
        return this.LIZIZ;
    }

    public final String getToken() {
        return this.LIZ;
    }

    public EventNodePatternDsl() {
        this(null, null);
    }

    public EventNodePatternDsl(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
