package com.bytedance.unisus.uniservice.security;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public final class UnisusSecuritySearchResult {
    public String keyword;
    public long tableId;

    public final String getKeyword() {
        return this.keyword;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.keyword);
        sb.append(": ");
        sb.append(this.tableId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setTableId(long j) {
        this.tableId = j;
    }

    public UnisusSecuritySearchResult(String str, long j) {
        this.keyword = str;
        this.tableId = j;
    }
}
