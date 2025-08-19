package com.bytedance.oscar.api.director;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes13.dex */
public final class AccountInfo {
    public List<AccountInfoItem> data;

    public final List<AccountInfoItem> getData() {
        return this.data;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountInfo(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(List<AccountInfoItem> list) {
        this.data = list;
    }
}
