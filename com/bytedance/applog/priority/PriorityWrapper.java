package com.bytedance.applog.priority;

import X.C0H2N;
import X.C21661219jD;
import X.C21668519kO;
import X.C21679419m9;
import X.InterfaceC21668419kN;
import X.InterfaceC21679819mD;
import X.InterfaceC21680119mG;
import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.applog.log.NativeLogWrapper;
import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.PriorityHttpResponse;
import com.bytedance.applog.priority.PriorityWrapper;
import com.bytedance.applog.priority.original.Engine;
import com.bytedance.applog.priority.original.Worker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class PriorityWrapper {
    public static final List<String> LJIIJ = Collections.singletonList("Priority3");
    public static volatile boolean LJIIJJI = true;
    public static final int LJIIL = 3;
    public static final C21661219jD LJIILIIL = new C0H2N<Boolean>() { // from class: X.19jD
        @Override // X.C0H2N
        public final Boolean LIZ(Object[] objArr) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("applog_rust");
            return Boolean.TRUE;
        }
    };
    public final String LIZIZ;
    public volatile String LIZJ;
    public final boolean LIZLLL;
    public final PriorityCallback LJ;
    public final Engine LJFF;
    public final InterfaceC21679819mD LJI;
    public String LJII;
    public String LJIIIIZZ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public volatile boolean LJIIIZ = false;

    public static native int flush(String str);

    public static native String getVersionConfig(String str);

    public static native int init(String str, String str2, String str3, String str4, PriorityCallback priorityCallback);

    public static native int initHooks();

    public static native boolean isEmpty(String str);

    public static native boolean isMatchEventType(String str, int i);

    public static native int onEvent(String str, int i, String str2, NativeLazyString nativeLazyString);

    public static native void onHttpPostResponse(long j, PriorityHttpResponse priorityHttpResponse);

    public static native int setConfig(String str, String str2);

    public static native void setDefaultThreadNum(int i);

    public static native void setThreadType(int i);

    public final void LIZJ() {
        C21668519kO.LJIJJ().LJIIIZ(LJIIJ, "start flush priority {}...", this.LIZIZ);
        if (!LJIIJJI) {
            Engine engine = this.LJFF;
            if (engine != null) {
                for (Worker worker : engine.LIZIZ().values()) {
                    worker.b.LIZJ.LIZIZ("{} start flush to run...", worker);
                    Iterator<T> it = worker.f.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC21680119mG) it.next()).flush();
                    }
                    worker.e.LIZ();
                }
                return;
            }
            return;
        }
        flush(this.LIZIZ);
    }

    public final synchronized void LIZLLL() {
        JSONObject jSONObjectLIZ;
        C21668519kO.LJIJJ().LJIIIZ(LJIIJ, "start to init priority...", new Object[0]);
        if (this.LIZ.get()) {
            return;
        }
        try {
            if (!LJIIJJI) {
                Engine engine = this.LJFF;
                if (engine != null && (jSONObjectLIZ = engine.LJII.LIZ()) != null && jSONObjectLIZ.length() != 0) {
                    engine.LIZJ(jSONObjectLIZ);
                }
                this.LIZ.set(true);
            } else {
                LJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.pri7.PriorityWrapper", "initPriority", "java/lang/Throwable", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJIILLIIL(LJIIJ, "init priority error!", th, new Object[0]);
        }
    }

    public final void LJ() {
        InterfaceC21668419kN interfaceC21668419kNLJIJJ = C21668519kO.LJIJJ();
        List<String> list = LJIIJ;
        interfaceC21668419kNLJIJJ.LJIIIZ(list, "start init native priority {}...", this.LIZIZ);
        if (this.LIZLLL) {
            NativeLogWrapper.LIZ();
        }
        setDefaultThreadNum(0);
        setThreadType(0);
        int iInit = init(this.LIZIZ, this.LIZJ, this.LJII, this.LJIIIIZZ, new NativePriorityCallbackImpl(this.LJ, this.LJI, new ValueCallback() { // from class: X.19m5
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                Pair pair = (Pair) obj;
                PriorityWrapper.onHttpPostResponse(((Long) pair.getFirst()).longValue(), (PriorityHttpResponse) pair.getSecond());
            }
        }));
        if (iInit == 0) {
            this.LIZ.set(true);
            this.LJIIIZ = isEmpty(this.LIZIZ);
        }
        C21668519kO.LJIJJ().LJIIIZ(list, "init native priority completed: {}.", Integer.valueOf(iInit));
    }

    public final void LJI(JSONObject jSONObject) {
        if (this.LIZ.get()) {
            Iterator<String> it = C21679419m9.LIZIZ.iterator();
            while (it.hasNext()) {
                if (jSONObject.has(it.next())) {
                    C21668519kO.LJIJJ().LJIIIZ(LJIIJ, "start update priority config by default response: {}...", jSONObject);
                    if (!LJIIJJI) {
                        Engine engine = this.LJFF;
                        if (engine != null) {
                            engine.LJ(jSONObject);
                            return;
                        }
                        return;
                    }
                    if (setConfig(this.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != 0) {
                        return;
                    }
                    this.LJIIIZ = isEmpty(this.LIZIZ);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x0010, B:11:0x0016, B:12:0x001b, B:14:0x0021, B:15:0x0029, B:17:0x002f, B:19:0x003b, B:25:0x004a, B:26:0x005c, B:28:0x0062, B:20:0x003f, B:22:0x0043), top: B:34:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(org.json.JSONObject r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L3
            return
        L3:
            r5 = 0
            boolean r0 = com.bytedance.applog.priority.PriorityWrapper.LJIIJJI     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L3f
            java.lang.String r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = getVersionConfig(r0)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L4a
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L4a
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6c
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L6c
        L1b:
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L6c
            if (r0 <= 0) goto L4a
            java.util.List<java.lang.String> r0 = X.C21679419m9.LIZ     // Catch: java.lang.Throwable -> L6c
            java.util.List<java.lang.String> r0 = X.C21679419m9.LIZ     // Catch: java.lang.Throwable -> L6c
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L6c
        L29:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L98
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L6c
            org.json.JSONObject r0 = r3.optJSONObject(r1)     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L29
            r7.put(r1, r0)     // Catch: java.lang.Throwable -> L6c
            goto L29
        L3f:
            com.bytedance.applog.priority.original.Engine r0 = r6.LJFF     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L4a
            org.json.JSONObject r3 = r0.LIZ()     // Catch: java.lang.Throwable -> L6c
            if (r3 == 0) goto L4a
            goto L1b
        L4a:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6c
            r2.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = "version"
            r2.put(r0, r5)     // Catch: java.lang.Throwable -> L6c
            java.util.List<java.lang.String> r0 = X.C21679419m9.LIZ     // Catch: java.lang.Throwable -> L6c
            java.util.List<java.lang.String> r0 = X.C21679419m9.LIZ     // Catch: java.lang.Throwable -> L6c
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L6c
        L5c:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L98
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L6c
            r7.put(r0, r2)     // Catch: java.lang.Throwable -> L6c
            goto L5c
        L6c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.app1.pri7.PriorityWrapper"
            java.lang.String r0 = "addDefaultPriorityOptions"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.19kN r3 = X.C21668519kO.LJIJJ()
            java.util.List<java.lang.String> r2 = com.bytedance.applog.priority.PriorityWrapper.LJIIJ
            java.lang.String r1 = "addDefaultPriorityOptions for version config error!"
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r3.LJIILLIIL(r2, r1, r4, r0)
            com.bytedance.applog.priority.PriorityCallback r0 = r6.LJ
            boolean r0 = r0.isMonitorEnabled()
            if (r0 == 0) goto L98
            com.bytedance.applog.priority.PriorityCallback r2 = r6.LJ
            java.lang.String r1 = "priority addDefaultPriorityOptions error"
            java.lang.String r0 = r4.toString()
            r2.monitorError(r1, r0)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.priority.PriorityWrapper.LIZIZ(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(int r7, java.lang.String r8, X.InterfaceC21678919m4<org.json.JSONObject> r9) {
        /*
            r6 = this;
            boolean r0 = com.bytedance.applog.priority.PriorityWrapper.LJIIJJI
            r5 = 1
            r4 = 0
            if (r0 != 0) goto L21
            com.bytedance.applog.priority.original.Engine r0 = r6.LJFF
            if (r0 == 0) goto L52
            X.19mR r0 = r0.LJI
            java.util.concurrent.CopyOnWriteArrayList<X.19mO> r0 = r0.LIZ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            return r4
        L15:
            X.19m8 r1 = new X.19m8
            r1.<init>(r9)
            com.bytedance.applog.priority.original.Engine r0 = r6.LJFF
            boolean r3 = r0.LIZLLL(r8, r7, r1)
            goto L3f
        L21:
            boolean r0 = r6.LJIIIZ
            if (r0 == 0) goto L26
            return r4
        L26:
            java.lang.String r0 = r6.LIZIZ
            boolean r0 = isMatchEventType(r0, r7)
            if (r0 != 0) goto L2f
            return r4
        L2f:
            java.lang.String r1 = r6.LIZIZ
            com.bytedance.applog.priority.NativeLazyString r0 = new com.bytedance.applog.priority.NativeLazyString
            r0.<init>(r9)
            int r1 = onEvent(r1, r7, r8, r0)
            int r0 = com.bytedance.applog.priority.PriorityWrapper.LJIIL
            if (r1 != r0) goto L52
            r3 = 1
        L3f:
            X.19mD r2 = r6.LJI
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1[r4] = r0
            r1[r5] = r8
            java.lang.String r0 = "onPriorityEvent -> match: {} , event: {}"
            r2.LIZIZ(r0, r1)
            return r3
        L52:
            r3 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.applog.priority.PriorityWrapper.LJFF(int, java.lang.String, X.19m4):boolean");
    }

    public PriorityWrapper(Context ctx, String appId, String str, boolean z, final PriorityCallback callback) {
        InterfaceC21679819mD interfaceC21679819mD;
        this.LJFF = null;
        this.LJII = "";
        this.LJIIIIZZ = "/service/2/app_log/";
        C21668519kO.LJIJJ().LJIIIZ(LJIIJ, "create priority wrapper with native: {}...", Boolean.valueOf(LJIIJJI));
        this.LIZIZ = appId;
        this.LIZLLL = z;
        if (z) {
            interfaceC21679819mD = new InterfaceC21679819mD(callback) { // from class: X.19m7
                public final PriorityCallback LIZ;

                {
                    Intrinsics.checkNotNullParameter(callback, "priorityCallback");
                    this.LIZ = callback;
                }

                @Override // X.InterfaceC21679819mD
                public final void LIZ(String formater, Object... args) {
                    Intrinsics.checkNotNullParameter(formater, "formater");
                    Intrinsics.checkNotNullParameter(args, "args");
                    LIZJ(4, formater, Arrays.copyOf(args, args.length));
                }

                @Override // X.InterfaceC21679819mD
                public final void LIZIZ(String formater, Object... args) {
                    Intrinsics.checkNotNullParameter(formater, "formater");
                    Intrinsics.checkNotNullParameter(args, "args");
                    LIZJ(2, formater, Arrays.copyOf(args, args.length));
                }

                public final void LIZJ(int i, String formater, Object... args) {
                    Intrinsics.checkNotNullParameter(formater, "formater");
                    Intrinsics.checkNotNullParameter(args, "args");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) formater, new String[]{"{}"}, false, 0, 6, (Object) null);
                    List list = ArraysKt___ArraysKt.toList(args);
                    int size = list.size();
                    int size2 = listSplit$default.size();
                    String strRelease = "";
                    for (int i2 = 0; i2 < size2; i2++) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append((String) listSplit$default.get(i2));
                        strRelease = StringBuilderCache.release(sb);
                        if (size > i2) {
                            Object obj = list.get(i2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(obj);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                    }
                    this.LIZ.printLog(i, strRelease);
                }
            };
        } else {
            interfaceC21679819mD = new InterfaceC21679819mD() { // from class: X.19m6
                @Override // X.InterfaceC21679819mD
                public final void LIZ(String formater, Object... args) {
                    Intrinsics.checkNotNullParameter(formater, "formater");
                    Intrinsics.checkNotNullParameter(args, "args");
                }

                @Override // X.InterfaceC21679819mD
                public final void LIZIZ(String formater, Object... args) {
                    Intrinsics.checkNotNullParameter(formater, "formater");
                    Intrinsics.checkNotNullParameter(args, "args");
                }
            };
        }
        this.LJI = interfaceC21679819mD;
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ctx).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/applog_priority_db");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        this.LIZJ = file.getAbsolutePath();
        this.LJ = callback;
        if (str != null && !str.isEmpty()) {
            try {
                Uri uri = Uri.parse(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uri.getScheme());
                sb2.append("://");
                sb2.append(uri.getHost());
                this.LJII = StringBuilderCache.release(sb2);
                this.LJIIIIZZ = uri.getPath();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.pri7.PriorityWrapper", "parseDefaultReportUrl", "java/lang/Throwable", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJIILLIIL(LJIIJ, "parseDefaultReportUrl error: ", th, new Object[0]);
            }
        }
        if (!LJIIJJI) {
            InterfaceC21679819mD logger = this.LJI;
            String defaultReportHost = this.LJII;
            String defaultReportPath = this.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(logger, "logger");
            Intrinsics.checkNotNullParameter(defaultReportHost, "defaultReportHost");
            Intrinsics.checkNotNullParameter(defaultReportPath, "defaultReportPath");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("priority engine create with app id: ");
            sb3.append(appId);
            sb3.append("...");
            logger.LIZIZ(StringBuilderCache.release(sb3), new Object[0]);
            this.LJFF = new Engine(ctx, appId, callback, logger, defaultReportHost, defaultReportPath);
            return;
        }
        LJIILIIL.LIZIZ(new Object[0]);
        if (!z) {
            return;
        }
        NativeLogWrapper.LIZ();
    }
}
