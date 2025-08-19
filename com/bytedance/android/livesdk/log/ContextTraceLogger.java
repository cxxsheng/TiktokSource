package com.bytedance.android.livesdk.log;

import X.AbstractC212611182c;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ContextTraceLogger {
    public final String LIZ;
    public final String LIZIZ;

    public final void d(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LIZ(str, strRelease);
    }

    public final void i(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ(str, strRelease);
    }

    public ContextTraceLogger(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(Integer.toHexString(hashCode()));
            sb.append(']');
            str = StringBuilderCache.release(sb);
        }
        this.LIZIZ = str;
    }
}
