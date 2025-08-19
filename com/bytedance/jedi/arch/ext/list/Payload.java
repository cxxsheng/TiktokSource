package com.bytedance.jedi.arch.ext.list;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class Payload {
    public final int cursor;
    public final DistinctBoolean hasMore;

    public final int getCursor() {
        return this.cursor;
    }

    public final DistinctBoolean getHasMore() {
        return this.hasMore;
    }

    public Payload() {
        this(true, 0);
    }

    public int hashCode() {
        return (this.hasMore.hashCode() * 31) + this.cursor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Payload)) {
            return false;
        }
        Payload payload = (Payload) obj;
        if (Intrinsics.areEqual(this.hasMore, payload.hasMore) && this.cursor == payload.cursor) {
            return true;
        }
        return false;
    }

    public Payload(boolean z, int i) {
        this.cursor = i;
        this.hasMore = new DistinctBoolean(z);
    }
}
