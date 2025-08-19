package com.bytedance.ies.bullet.kit.resourceloader.loggger;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "该类已经废弃，请使用HybridLogger进行日志打印")
/* loaded from: classes26.dex */
public final class RLLogger {
    public static final RLLogger INSTANCE = new RLLogger();
    public static Logger LIZ = new Logger() { // from class: X.0po3
        @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
        public final void d(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
        public final void e(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
        public final void e(String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
        }

        @Override // com.bytedance.ies.bullet.kit.resourceloader.loggger.Logger
        public final void w(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    };

    public final void setLogger(Logger logger) {
        if (logger != null) {
            LIZ = logger;
        }
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Logger logger = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ResourceLoader] ");
        sb.append(msg);
        logger.d(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Logger logger = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ResourceLoader] ");
        sb.append(msg);
        logger.e(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Logger logger = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ResourceLoader] ");
        sb.append(msg);
        logger.w(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        Logger logger = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ResourceLoader] ");
        sb.append(msg);
        logger.e(StringBuilderCache.release(sb), tr);
    }
}
