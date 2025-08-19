package com.bytedance.apm.perf.traffic;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public class JniDelegate {
    public static void appendTrafficData(final String str, final long j) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String str2 = str;
                    if (str2.contains("!")) {
                        str2 = str2.split("!")[1];
                    }
                    String strReplaceAll = str2.replaceAll("\\(.*\\)", "").replaceAll(" ", "");
                    if (strReplaceAll.length() == 0 && ApmContext.isDebugMode()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("traceId is empty, bytes=");
                        sb.append(j);
                        C1284320jPv.LIZLLL("JniDelegate", StringBuilderCache.release(sb));
                    }
                    C1286750jTq c1286750jTq = C1287080jUN.LIZ;
                    long j2 = j;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sk__");
                    sb2.append(strReplaceAll);
                    c1286750jTq.LIZIZ(j2, strReplaceAll, StringBuilderCache.release(sb2), null, null, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm.per1.tra6.JniDelegate$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}
