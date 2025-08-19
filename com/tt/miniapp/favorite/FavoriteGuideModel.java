package com.tt.miniapp.favorite;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class FavoriteGuideModel {
    public String content;
    public String position;
    public String type;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavoriteGuideModel{type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append(", position='");
        sb.append(this.position);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FavoriteGuideModel(String str, String str2, String str3) {
        this.type = str;
        this.content = str2;
        this.position = str3;
    }
}
