package com.bytedance.apm.agent.tracing;

import X.C0CY5;
import X.C1286370jTE;
import X.C1286380jTF;
import android.text.TextUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.agent.tracing.AutoPageTraceHelper;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class AutoPageTraceHelper {
    public static boolean LIZ;
    public static final HashSet<String> LIZIZ = new HashSet<>(32);
    public static final ConcurrentLinkedQueue<C1286380jTF> LIZJ = new ConcurrentLinkedQueue<>();
    public static long LIZLLL = 20000;

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f2 A[Catch: Exception -> 0x013a, TryCatch #0 {Exception -> 0x013a, blocks: (B:3:0x0006, B:6:0x0012, B:8:0x001c, B:10:0x0024, B:13:0x002c, B:15:0x0039, B:17:0x003f, B:19:0x0045, B:21:0x004b, B:23:0x0096, B:24:0x00a8, B:26:0x00c4, B:4:0x000e, B:28:0x00d1, B:36:0x00f2, B:40:0x0104, B:42:0x0128, B:43:0x0131, B:31:0x00da, B:33:0x00e9), top: B:50:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm.agent.tracing.AutoPageTraceHelper.LIZ():void");
    }

    public static void onTrace(String str, String str2, boolean z) {
        boolean z2;
        boolean z3 = false;
        if (TextUtils.equals("onCreate", str2)) {
            if (z) {
                if (!LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" onCreateStart ");
                    sb.append(C1286370jTE.LJI);
                    sb.append(" ");
                    if (C1286370jTE.LJI - C1286370jTE.LJFF < 800) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(z2);
                    StringBuilderCache.release(sb);
                    ApmContext.isDebugMode();
                    if (C1286370jTE.LJI == 0) {
                        C1286370jTE.LJI = System.currentTimeMillis();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" onCreateStart ");
                        sb2.append(C1286370jTE.LJI);
                        sb2.append("  ");
                        sb2.append(C1286370jTE.LJFF);
                        sb2.append(" ");
                        if (C1286370jTE.LJI - C1286370jTE.LJFF < 800) {
                            z3 = true;
                        }
                        sb2.append(z3);
                        StringBuilderCache.release(sb2);
                        ApmContext.isDebugMode();
                        if (C1286370jTE.LJI - C1286370jTE.LJFF < 800) {
                            C1286370jTE.LJIILIIL = true;
                            C1286370jTE.LJIILJJIL = str;
                        }
                    }
                }
                ConcurrentLinkedQueue<C1286380jTF> concurrentLinkedQueue = LIZJ;
                if (concurrentLinkedQueue.size() > 50) {
                    concurrentLinkedQueue.poll();
                }
                concurrentLinkedQueue.add(new C1286380jTF(str, System.currentTimeMillis()));
                return;
            }
            if (!LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onCreateEnd ");
                sb3.append(C1286370jTE.LJI);
                sb3.append(" ");
                sb3.append(C1286370jTE.LJII);
                StringBuilderCache.release(sb3);
                ApmContext.isDebugMode();
                if (C1286370jTE.LJII == 0 && C1286370jTE.LJIILIIL) {
                    C1286370jTE.LJII = System.currentTimeMillis();
                }
            }
            C1286380jTF c1286380jTFPeek = LIZJ.peek();
            if (c1286380jTFPeek == null) {
                return;
            }
            c1286380jTFPeek.LIZJ = System.currentTimeMillis();
            return;
        }
        if (TextUtils.equals("onResume", str2)) {
            if (z) {
                if (!LIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append(" onResume ");
                    sb4.append(C1286370jTE.LJIIJ);
                    StringBuilderCache.release(sb4);
                    ApmContext.isDebugMode();
                    if (C1286370jTE.LJIIJ == 0 && C1286370jTE.LJIILIIL) {
                        C1286370jTE.LJIIJ = System.currentTimeMillis();
                    }
                }
                C1286380jTF c1286380jTFPeek2 = LIZJ.peek();
                if (c1286380jTFPeek2 == null) {
                    return;
                }
                c1286380jTFPeek2.LIZLLL = System.currentTimeMillis();
                return;
            }
            if (!LIZ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onResumeEnd ");
                sb5.append(C1286370jTE.LJIIJ);
                sb5.append(" ");
                sb5.append(C1286370jTE.LJIIJJI);
                StringBuilderCache.release(sb5);
                ApmContext.isDebugMode();
                if (C1286370jTE.LJIIJJI == 0 && C1286370jTE.LJIILIIL) {
                    C1286370jTE.LJIIJJI = System.currentTimeMillis();
                }
            }
            C1286380jTF c1286380jTFPeek3 = LIZJ.peek();
            if (c1286380jTFPeek3 == null) {
                return;
            }
            c1286380jTFPeek3.LJ = System.currentTimeMillis();
            return;
        }
        if (TextUtils.equals("onWindowFocusChanged", str2)) {
            if (!z) {
                return;
            }
            if (!LIZ) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("OnWindowFocusChanged ");
                sb6.append(str);
                sb6.append(" ");
                sb6.append(C1286370jTE.LJIIL);
                sb6.append(" ");
                sb6.append(C1286370jTE.LJ);
                sb6.append(" ");
                sb6.append(C1286370jTE.LJIILIIL);
                StringBuilderCache.release(sb6);
                ApmContext.isDebugMode();
                if (C1286370jTE.LJIIL == 0 && C1286370jTE.LJ > 0 && C1286370jTE.LJIILIIL) {
                    C1286370jTE.LJIIL = System.currentTimeMillis();
                    C1286370jTE.LJIILJJIL = str;
                    C1286370jTE.LJIILIIL = false;
                }
                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1286370jTE.LIZIZ();
                    }
                });
                LIZ = true;
            }
            C1286380jTF c1286380jTFPeek4 = LIZJ.peek();
            if (c1286380jTFPeek4 == null || c1286380jTFPeek4.LJFF != 0) {
                return;
            }
            c1286380jTFPeek4.LJFF = System.currentTimeMillis();
            if (C0CY5.LIZ(str) != null) {
                return;
            }
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    AutoPageTraceHelper.LIZ();
                }
            });
            return;
        }
        if (!TextUtils.equals("onStart", str2)) {
            return;
        }
        if (z) {
            if (LIZ) {
                return;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append(" onStart ");
            sb7.append(C1286370jTE.LJIIIIZZ);
            StringBuilderCache.release(sb7);
            ApmContext.isDebugMode();
            if (C1286370jTE.LJIIIIZZ != 0 || !C1286370jTE.LJIILIIL) {
                return;
            }
            C1286370jTE.LJIIIIZZ = System.currentTimeMillis();
            return;
        }
        if (LIZ) {
            return;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("onStartEnd ");
        sb8.append(C1286370jTE.LJIIIIZZ);
        sb8.append(" ");
        sb8.append(C1286370jTE.LJIIIZ);
        StringBuilderCache.release(sb8);
        ApmContext.isDebugMode();
        if (C1286370jTE.LJIIIZ != 0 || !C1286370jTE.LJIILIIL) {
            return;
        }
        C1286370jTE.LJIIIZ = System.currentTimeMillis();
    }
}
