package com.bytedance.novel.open_novel_impl.resource;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.NovelConst;

/* loaded from: classes13.dex */
public final class ResourceConfig {
    public static final ResourceConfig LIZ = new ResourceConfig();
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        NovelConst.INSTANCE.getClass();
        sb.append((String) NovelConst.LIZIZ.getValue());
        sb.append("feoffline/novel_phoenix/douyin_lite/offline-channel-v1.html");
        LIZIZ = StringBuilderCache.release(sb);
    }
}
