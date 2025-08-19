package com.ss.android.ugc.aweme.plugin.common.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PluginLogger {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new PluginLogger();
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ(tag, msg);
    }

    @JvmStatic
    public static final String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("aweme_plugin", LIZIZ(tag, msg));
    }

    @JvmStatic
    public static final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e("aweme_plugin", LIZIZ(tag, msg));
    }

    @JvmStatic
    public static final void LIZ(String tag, String msg, Throwable exception) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(exception, "exception");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append('\n');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(exception));
        ALog.e("aweme_plugin", LIZIZ(tag, StringBuilderCache.release(sb)));
    }
}
