package com.bytedance.bdp.app.interactgame.biz.debug;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugLocalDataHelper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.util.ChannelUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractDebugLocalDataHelper {
    public static volatile boolean LIZIZ;
    public static boolean LIZLLL;
    public static final InteractDebugLocalDataHelper INSTANCE = new InteractDebugLocalDataHelper();
    public static final boolean LIZ = ChannelUtil.isLocalTest();
    public static final Object LIZJ = new Object();
    public static final HashMap<String, String> LJ = new HashMap<>();
    public static final HashMap<String, String> LJFF = new HashMap<>();

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZIZ && LIZ) {
            LIZIZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start initialize, process=");
            sb.append(ProcessUtil.getCurProcessName(context));
            BdpLogger.i("InteractDebugLocalDataHelper", StringBuilderCache.release(sb));
            final File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0JA0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    BdpLogger.i("InteractDebugLocalDataHelper", "start load");
                    InteractDebugLocalDataHelper interactDebugLocalDataHelper = InteractDebugLocalDataHelper.INSTANCE;
                    File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "local_test_config.txt");
                    interactDebugLocalDataHelper.getClass();
                    Map<? extends String, ? extends String> mapLIZJ = InteractDebugLocalDataHelper.LIZJ(file);
                    Map<? extends String, ? extends String> mapLIZJ2 = InteractDebugLocalDataHelper.LIZJ(new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "local_test_data.txt"));
                    Object obj = InteractDebugLocalDataHelper.LIZJ;
                    synchronized (obj) {
                        InteractDebugLocalDataHelper.LIZLLL = true;
                        BdpLogger.i("InteractDebugLocalDataHelper", "finish load");
                        try {
                            InteractDebugLocalDataHelper.LJ.putAll(mapLIZJ);
                            InteractDebugLocalDataHelper.LJFF.putAll(mapLIZJ2);
                            obj.notifyAll();
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.deb.InteractDebugLocalDataHelper$init$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            } finally {
                                InteractDebugLocalDataHelper.LIZJ.notifyAll();
                            }
                        }
                    }
                }
            }, "InteractDebugLocalDataHelper-load"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ(java.io.File r12) throws java.lang.Throwable {
        /*
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r6 = 0
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L68 java.lang.Throwable -> L78
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.lang.Exception -> L68 java.lang.Throwable -> L78
            r0.<init>(r12)     // Catch: java.lang.Exception -> L68 java.lang.Throwable -> L78
            r3.<init>(r0)     // Catch: java.lang.Exception -> L68 java.lang.Throwable -> L78
            java.lang.String r7 = r3.readLine()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
        L14:
            r9 = 0
            r6 = 1
            if (r7 == 0) goto L20
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            if (r0 == 0) goto L20
            r0 = 0
            goto L21
        L20:
            r0 = 1
        L21:
            if (r0 != 0) goto L5f
            java.lang.String r0 = ":::"
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r11 = 6
            r12 = 0
            r10 = r9
            java.util.List r4 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            int r1 = r4.size()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            r0 = 2
            if (r1 != r0) goto L14
            java.lang.Object r2 = r4.get(r9)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.Object r1 = r4.get(r6)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            if (r0 != 0) goto L4b
            r0 = 1
            goto L4c
        L4b:
            r0 = 0
        L4c:
            if (r0 != 0) goto L14
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            if (r0 != 0) goto L55
            r9 = 1
        L55:
            if (r9 != 0) goto L14
            r5.put(r2, r1)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            java.lang.String r7 = r3.readLine()     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L65
            goto L14
        L5f:
            com.bytedance.bdp.bdpbase.util.IOUtils.close(r3)
            return r5
        L63:
            r0 = move-exception
            goto L7a
        L65:
            r4 = move-exception
            r6 = r3
            goto L69
        L68:
            r4 = move-exception
        L69:
            java.lang.String r3 = "c.b.bd.ap.int4.biz.deb.int49"
            java.lang.String r2 = "loffi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L78
            com.bytedance.bdp.bdpbase.util.IOUtils.close(r6)
            return r5
        L78:
            r0 = move-exception
            r3 = r6
        L7a:
            com.bytedance.bdp.bdpbase.util.IOUtils.close(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.debug.InteractDebugLocalDataHelper.LIZJ(java.io.File):java.util.Map");
    }

    public static String LIZ(InteractDebugLocalDataHelper interactDebugLocalDataHelper, String key) {
        boolean z;
        String str = "";
        interactDebugLocalDataHelper.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZ) {
            if (key.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                synchronized (LIZJ) {
                    INSTANCE.getClass();
                    while (!LIZLLL) {
                        try {
                            LIZJ.wait();
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.deb.int49", "awa1lo", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    }
                    String str2 = LJ.get(key);
                    if (str2 != null) {
                        str = str2;
                    }
                }
                return str;
            }
            return "";
        }
        return "";
    }

    public static String getData$default(InteractDebugLocalDataHelper interactDebugLocalDataHelper, String key, String str, int i, Object obj) {
        boolean z;
        if ((i & 2) != 0) {
            str = "";
        }
        interactDebugLocalDataHelper.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        if (LIZ) {
            if (key.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                synchronized (LIZJ) {
                    INSTANCE.getClass();
                    while (!LIZLLL) {
                        try {
                            LIZJ.wait();
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.deb.int49", "awa1lo", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    }
                    String str2 = LJFF.get(key);
                    if (str2 != null) {
                        str = str2;
                    }
                }
                return str;
            }
            return "";
        }
        return "";
    }
}
