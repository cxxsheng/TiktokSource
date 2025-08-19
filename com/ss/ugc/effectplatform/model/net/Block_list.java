package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Block_list implements Serializable {
    public long block_end;
    public long block_start;
    public String uri;

    public final Block_list copy(String str, long j, long j2) {
        return new Block_list(str, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Block_list)) {
            return false;
        }
        Block_list block_list = (Block_list) obj;
        return Intrinsics.areEqual(this.uri, block_list.uri) && this.block_start == block_list.block_start && this.block_end == block_list.block_end;
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.block_start;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.block_end;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Block_list(uri=");
        sb.append((Object) this.uri);
        sb.append(", block_start=");
        sb.append(this.block_start);
        sb.append(", block_end=");
        sb.append(this.block_end);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getBlock_end() {
        return this.block_end;
    }

    public final long getBlock_start() {
        return this.block_start;
    }

    public final String getUri() {
        return this.uri;
    }

    public Block_list() {
        this(null, 0L, 0L);
    }

    public final void setBlock_end(long j) {
        this.block_end = j;
    }

    public final void setBlock_start(long j) {
        this.block_start = j;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public Block_list(String str, long j, long j2) {
        this.uri = str;
        this.block_start = j;
        this.block_end = j2;
    }
}
