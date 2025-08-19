package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Cursor implements Serializable {

    @SerializedName("cursor")
    public final String cursor;

    @SerializedName("has_more")
    public final boolean hasMore;

    public final Cursor copy(String str, boolean z) {
        return new Cursor(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cursor)) {
            return false;
        }
        Cursor cursor = (Cursor) obj;
        return Intrinsics.areEqual(this.cursor, cursor.cursor) && this.hasMore == cursor.hasMore;
    }

    public int hashCode() {
        String str = this.cursor;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.hasMore ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cursor(cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public Cursor() {
        this(null, false);
    }

    public Cursor(String str, boolean z) {
        this.cursor = str;
        this.hasMore = z;
    }
}
