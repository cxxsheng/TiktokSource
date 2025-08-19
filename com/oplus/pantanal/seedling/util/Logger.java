package com.oplus.pantanal.seedling.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Logger {
    public static final Logger INSTANCE = new Logger();

    private final String addThreadName(String str, boolean z) {
        String strRelease;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append((Object) ThreadMethodProxy.currentThread().getName());
            sb.append(") ");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        return Intrinsics.stringPlus(strRelease, str);
    }

    private final String getSdkTag(String str) {
        return Intrinsics.stringPlus("CardWidget_", str);
    }

    public final void d(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        Lazy lazy = e.LIZ;
    }

    public final void e(String str, String str2) {
    }

    public final void i(String str, String str2) {
    }

    public final void debug(String tag, String widgetCode, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(widgetCode, "widgetCode");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DEBUG_");
        sb.append(widgetCode);
        sb.append(']');
        sb.append(addThreadName(content, true));
        d(tag, StringBuilderCache.release(sb));
    }
}
