package com.bytedance.minigame.merge.cpapi.impl.handler.file;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public final class FileApiUtil {
    public static final FileApiUtil INSTANCE = new FileApiUtil();

    public final String appendBlankIfStringNotEmpty(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
