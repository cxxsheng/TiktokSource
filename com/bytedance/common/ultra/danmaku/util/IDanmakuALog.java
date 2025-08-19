package com.bytedance.common.ultra.danmaku.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public interface IDanmakuALog {
    public static final Companion Companion = Companion.$$INSTANCE;

    void log(String str, String str2, Throwable th);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final void debug(Function1<? super IDanmakuALog, Unit> provider) {
            IDanmakuALog debugALog;
            Intrinsics.checkNotNullParameter(provider, "provider");
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
                provider.invoke(debugALog);
            }
        }

        public final void error(Function1<? super IDanmakuALog, Unit> provider) {
            IDanmakuALog errorALog;
            Intrinsics.checkNotNullParameter(provider, "provider");
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 6 && (errorALog = danmakuLogInstanceHolder.getErrorALog()) != null) {
                provider.invoke(errorALog);
            }
        }

        public final void info(Function1<? super IDanmakuALog, Unit> provider) {
            IDanmakuALog infoALog;
            Intrinsics.checkNotNullParameter(provider, "provider");
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
                provider.invoke(infoALog);
            }
        }

        public final void verbose(Function1<? super IDanmakuALog, Unit> provider) {
            IDanmakuALog verboseALog;
            Intrinsics.checkNotNullParameter(provider, "provider");
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 2 && (verboseALog = danmakuLogInstanceHolder.getVerboseALog()) != null) {
                provider.invoke(verboseALog);
            }
        }

        public final void warn(Function1<? super IDanmakuALog, Unit> provider) {
            IDanmakuALog warnALog;
            Intrinsics.checkNotNullParameter(provider, "provider");
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 5 && (warnALog = danmakuLogInstanceHolder.getWarnALog()) != null) {
                provider.invoke(warnALog);
            }
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void log$default(IDanmakuALog iDanmakuALog, String str, String str2, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    th = null;
                }
                iDanmakuALog.log(str, str2, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
    }
}
