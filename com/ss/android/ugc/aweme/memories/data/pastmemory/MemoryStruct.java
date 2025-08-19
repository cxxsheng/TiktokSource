package com.ss.android.ugc.aweme.memories.data.pastmemory;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoryStruct {
    public final List<Aweme> aweme_list;
    public final int cursor;
    public final int has_more;
    public final int status_code;
    public final String status_msg;
    public final int total;

    public final MemoryStruct copy(List<? extends Aweme> list, int i, String str, int i2, int i3, int i4) {
        return new MemoryStruct(list, i, str, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoryStruct)) {
            return false;
        }
        MemoryStruct memoryStruct = (MemoryStruct) obj;
        return Intrinsics.areEqual(this.aweme_list, memoryStruct.aweme_list) && this.status_code == memoryStruct.status_code && Intrinsics.areEqual(this.status_msg, memoryStruct.status_msg) && this.cursor == memoryStruct.cursor && this.has_more == memoryStruct.has_more && this.total == memoryStruct.total;
    }

    public int hashCode() {
        List<Aweme> list = this.aweme_list;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.status_code) * 31;
        String str = this.status_msg;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.cursor) * 31) + this.has_more) * 31) + this.total;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryStruct(aweme_list=");
        sb.append(this.aweme_list);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", status_msg=");
        sb.append(this.status_msg);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAweme_list() {
        return this.aweme_list;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final int getHas_more() {
        return this.has_more;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public final int getTotal() {
        return this.total;
    }

    public MemoryStruct() {
        this(null, -1, null, 0, 1, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryStruct(List<? extends Aweme> list, int i, String str, int i2, int i3, int i4) {
        this.aweme_list = list;
        this.status_code = i;
        this.status_msg = str;
        this.cursor = i2;
        this.has_more = i3;
        this.total = i4;
    }
}
