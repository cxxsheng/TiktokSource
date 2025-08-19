package com.ss.android.ugc.aweme.lancet;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ProcessLancet {

    public static class KillProcessException extends Exception {
        public KillProcessException() {
        }

        public KillProcessException(String str) {
            super(str);
        }

        public KillProcessException(Throwable th) {
            super(th);
        }

        public KillProcessException(String str, Throwable th) {
            super(str, th);
        }
    }

    public static void exit(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("System exit killed, status is ");
        sb.append(i);
        CrashlyticsWrapper.logException(new KillProcessException(StringBuilderCache.release(sb)));
        Origin.callVoid();
    }

    public static final void killProcess(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Process killProcess, pid is ");
        sb.append(i);
        CrashlyticsWrapper.logException(new KillProcessException(StringBuilderCache.release(sb)));
        Origin.callVoid();
    }

    public void runtimeExit(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Runtime runtimeExit killed, status is ");
        sb.append(i);
        CrashlyticsWrapper.logException(new KillProcessException(StringBuilderCache.release(sb)));
        Origin.callVoid();
    }
}
