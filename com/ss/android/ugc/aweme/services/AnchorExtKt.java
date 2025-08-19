package com.ss.android.ugc.aweme.services;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.commerce.Anchor;

/* loaded from: classes11.dex */
public final class AnchorExtKt {
    public static final String toString(Anchor anchor) {
        if (anchor == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(anchor.getId());
        sb.append(",type:");
        sb.append(anchor.getType());
        sb.append(",source:");
        sb.append(anchor.getSource());
        sb.append(",content:");
        sb.append(anchor.getContent());
        sb.append(",title:");
        sb.append(anchor.getTitle());
        sb.append(",openUrl:");
        sb.append(anchor.getOpenUrl());
        sb.append(",mpUrl:");
        sb.append(anchor.getMpUrl());
        sb.append(",webUrl:");
        sb.append(anchor.getWebUrl());
        sb.append(",tag:");
        sb.append(anchor.getTag());
        return StringBuilderCache.release(sb);
    }
}
