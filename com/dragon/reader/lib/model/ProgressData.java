package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class ProgressData {
    public String id;
    public int pageIndex;

    public String getId() {
        return this.id;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public static ProgressData empty() {
        return new ProgressData("", 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressData{id='");
        sb.append(this.id);
        sb.append('\'');
        sb.append(", pageIndex=");
        sb.append(this.pageIndex);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public ProgressData(String str, int i) {
        this.id = str;
        this.pageIndex = i;
    }
}
