package com.ss.ugc.effectplatform.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class SimpleVideoInfo implements Serializable {
    public List<String> cover_url_list;
    public String group_id;
    public String id;

    public SimpleVideoInfo() {
        this(null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleVideoInfo(cover_url_list=");
        sb.append(this.cover_url_list);
        sb.append(", id=");
        sb.append((Object) this.id);
        sb.append(", group_id=");
        sb.append((Object) this.group_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SimpleVideoInfo(List<String> list, String str, String str2) {
        this.cover_url_list = list;
        this.id = str;
        this.group_id = str2;
    }
}
