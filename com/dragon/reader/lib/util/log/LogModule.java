package com.dragon.reader.lib.util.log;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* loaded from: classes.dex */
public final class LogModule {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LogModule();
    }

    @JvmStatic
    public static final String htmlParse(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReaderLog");
        sb.append("-htmlParse-");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
