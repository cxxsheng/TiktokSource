package com.bytedance.lynx.webview;

import X.C21704419qB;
import com.bytedance.lynx.webview.internal.TTWebContext;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class TTWebDataCenter {
    public static Map<String, String> LIZ() {
        TTWebContext tTWebContext = TTWebContext.getInstance();
        tTWebContext.getClass();
        HashMap map = new HashMap();
        if (TTWebContext.LJIILL()) {
            map.put("webview_type", "TTWebView");
        } else {
            map.put("webview_type", "SystemWebView");
        }
        map.put("ttwebview_sdk_version", C21704419qB.LIZIZ);
        map.put("webview_load_so_version", TTWebContext.LJIIJJI(true));
        map.put("webview_local_so_version", tTWebContext.LJIIL(true));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void registerLogexCallback(android.content.Context r7, com.bytedance.lynx.webview.internal.LogExCallback r8) {
        /*
            if (r8 == 0) goto La1
            X.C21704019q7.LIZIZ = r8
            r4 = 1
            X.C21704019q7.LIZJ = r4
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[TT_WEB_"
            r5.append(r0)
            boolean r0 = X.C439990H7a.LIZIZ(r7)
            if (r0 == 0) goto L3c
            java.lang.String r6 = "main"
        L18:
            r5.append(r6)
            java.lang.String r0 = "]"
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            X.C21704019q7.LIZ = r0
        L26:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.String> r1 = X.C21704019q7.LIZLLL
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L78
            java.lang.Object r2 = r1.poll()
            java.lang.String r2 = (java.lang.String) r2
            com.bytedance.lynx.webview.internal.LogExCallback r1 = X.C21704019q7.LIZIZ
            java.lang.String r0 = X.C21704019q7.LIZ
            r1.onLogExe(r0, r2)
            goto L26
        L3c:
            java.lang.String r1 = X.C439990H7a.LIZ(r7)
            if (r1 == 0) goto L76
            java.lang.String r0 = ":"
            java.lang.String[] r2 = r1.split(r0)
            int r1 = r2.length
            r0 = 2
            if (r1 != r0) goto L76
            r6 = r2[r4]
        L4e:
            int r3 = r6.length()
            if (r3 <= 0) goto L18
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            int r1 = r6.length()
            r0 = 5
            int r1 = java.lang.Math.min(r1, r0)
            r0 = 0
            java.lang.String r0 = r6.substring(r0, r1)
            r2.append(r0)
            int r3 = r3 - r4
            char r0 = r6.charAt(r3)
            r2.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            goto L18
        L76:
            r6 = 0
            goto L4e
        L78:
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.LIZJ(r7)
            if (r0 == 0) goto La0
            java.lang.Class<X.19q9> r2 = X.C21704219q9.class
            monitor-enter(r2)
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C21704219q9.LJ     // Catch: java.lang.Throwable -> L9d
            boolean r0 = r0.get()     // Catch: java.lang.Throwable -> L9d
            if (r0 != 0) goto L8d
            X.C21704219q9.LIZIZ = r8     // Catch: java.lang.Throwable -> L9d
        L8b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9d
            goto L9c
        L8d:
            com.bytedance.lynx.webview.internal.Setting r1 = com.bytedance.lynx.webview.internal.Setting.LIZLLL()     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "sdk_enable_alog_write"
            boolean r0 = r1.LIZJ(r0, r4)     // Catch: java.lang.Throwable -> L9d
            if (r0 != 0) goto L8b
            X.C21704219q9.LIZIZ = r8     // Catch: java.lang.Throwable -> L9d
            goto L8b
        L9c:
            return
        L9d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9d
            throw r0
        La0:
            return
        La1:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "logCallback == null"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.TTWebDataCenter.registerLogexCallback(android.content.Context, com.bytedance.lynx.webview.internal.LogExCallback):void");
    }
}
