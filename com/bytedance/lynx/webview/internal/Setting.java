package com.bytedance.lynx.webview.internal;

import X.C21701319pg;
import X.C21701419ph;
import X.C21701619pj;
import X.C21701819pl;
import X.C21702019pn;
import X.C21702119po;
import X.C21704019q7;
import X.C21704119q8;
import X.C21705219qJ;
import X.C21705319qK;
import X.C21705519qM;
import X.C21708319qo;
import X.InterfaceC21699519pO;
import X.InterfaceC21706719qY;
import X.RunnableC21700819pb;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.adblock.TTAdblockClient;
import com.bytedance.lynx.webview.bean.PrepareInfo;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTAdblockContext;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.preparation.PrepareInfoNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class Setting {
    public static boolean LJIIIZ;
    public static final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public static boolean LJIIJJI = false;
    public static Setting LJIIL = null;
    public static final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public static final AtomicBoolean LJIILJJIL = new AtomicBoolean(false);
    public static final SdkSharedPrefs LJIILL = TTWebContext.getInstance().getSdkSharedPrefs();
    public static boolean LJIILLIIL = false;
    public static boolean LJIIZILJ = true;
    public static boolean LJIJ = false;
    public static boolean LJIJI = false;
    public static final long LJIJJ;
    public volatile ConcurrentHashMap<String, Object> LIZIZ;
    public C21705519qM LIZJ;
    public final Set<Runnable> LIZLLL;
    public PrepareInfo LJII;
    public final ReadWriteLock LJ = new ReentrantReadWriteLock();
    public final CountDownLatch LJFF = new CountDownLatch(1);
    public String LJI = "";
    public final AtomicReference<RequestSource> LJIIIIZZ = new AtomicReference<>(RequestSource.LAUNCH);
    public final C21701319pg LIZ = new C21701319pg();

    public enum RequestSource {
        PUSH_ASYNC("push:async"),
        PUSH_SYNC("push:sync"),
        RETRY("retry"),
        LAUNCH_NO_CONFIG("launch:no_config"),
        LAUNCH_RETRY("launch:retry"),
        LAUNCH_LONG_TIME("launch:long_time"),
        LAUNCH_CRASH("launch:for_crash"),
        LAUNCH("launch"),
        LOOP("loop");

        public final String value;

        public String getValue() {
            return this.value;
        }

        RequestSource(String str) {
            this.value = str;
        }
    }

    public static void LIZIZ() {
        C21701619pj c21701619pjLJ = C21701619pj.LJ();
        synchronized (c21701619pjLJ) {
            c21701619pjLJ.LIZIZ();
        }
    }

    public static Setting LIZLLL() {
        if (LJIIL == null) {
            synchronized (Setting.class) {
                if (LJIIL == null) {
                    LJIIL = new Setting(TTWebContext.getInstance().LIZ);
                }
            }
        }
        return LJIIL;
    }

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        timeUnit.toMillis(7L);
        LJIJJ = timeUnit.toMillis(1L);
    }

    public final void LJIIIZ() {
        int i = TTWebContext.LJIL;
        if (5000 >= i) {
            i = 5000;
        }
        if (TTWebContext.LJJ) {
            i = 10;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Settings] initSettings when App launch. delayTime: ");
        sb.append(i);
        sb.append("ms");
        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
        TTWebContext.LJIL(i, new Runnable() { // from class: X.19qR
            @Override // java.lang.Runnable
            public final void run() {
                Setting setting = this.a;
                setting.getClass();
                C21704019q7.LIZLLL("[Settings] initSettings via initSettingDelay().");
                setting.LJIIJ();
            }
        });
    }

    public final boolean LJIIJJI() {
        InterfaceC21699519pO interfaceC21699519pOLJ;
        if (TextUtils.isEmpty(this.LJI) && (interfaceC21699519pOLJ = TTWebContext.LJ()) != null) {
            this.LJI = ((C21708319qo) interfaceC21699519pOLJ).LIZ().getAppId();
        }
        return LIZJ("sdk_enable_web_provider_proxy", !Arrays.asList("1161", "2916", "2600", "8641").contains(this.LJI));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (android.text.TextUtils.isEmpty(r2) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.Setting.LJIIJ():void");
    }

    public final String LJII(String str) {
        return LJIIIIZZ(str, "");
    }

    public final void LJIILJJIL(RequestSource requestSource) {
        this.LJIIIIZZ.set(requestSource);
    }

    public final void LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectLJFF = C21701619pj.LJ().LJFF();
        if (jSONObjectLJFF != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectLJFF.put(next, jSONObject.get(next));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.Setting", "app1con", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        LJIILLIIL(jSONObjectLJFF);
        C21701619pj.LJ().LIZJ(jSONObjectLJFF);
    }

    public final Object LJFF(String str) {
        this.LJ.readLock().lock();
        try {
            return this.LIZIZ.get(str);
        } finally {
            this.LJ.readLock().unlock();
        }
    }

    public final void LJIILL(C21702019pn c21702019pn) {
        C21701619pj c21701619pjLJ = C21701619pj.LJ();
        if (c21702019pn != null) {
            c21701619pjLJ.LJ = c21702019pn;
            C21701819pl c21701819pl = c21701619pjLJ.LIZIZ;
            if (c21701819pl != null) {
                synchronized (c21701819pl.LIZ) {
                    ((HashSet) c21701819pl.LIZ).clear();
                }
            }
        }
        C21704119q8.LIZLLL("Settings setSettingListener ");
        c21701619pjLJ.LIZ(new InterfaceC21706719qY() { // from class: X.19pm
            @Override // X.InterfaceC21706719qY
            public final void LIZ(JSONObject jSONObject) {
                C21705519qM c21705519qM = this.LIZ.LIZJ;
                if (c21705519qM != null) {
                    c21705519qM.LIZ();
                    this.LIZ.LIZJ = null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00b4 A[Catch: all -> 0x0229, TryCatch #2 {all -> 0x0229, blocks: (B:3:0x000f, B:5:0x002f, B:6:0x0033, B:7:0x0038, B:8:0x003e, B:9:0x0044, B:17:0x0064, B:19:0x0068, B:23:0x0073, B:26:0x007c, B:27:0x007e, B:29:0x00b4, B:30:0x00c0, B:34:0x00cb, B:37:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0104, B:46:0x0116, B:47:0x0121, B:51:0x0129, B:55:0x0132, B:57:0x0173, B:59:0x0181, B:60:0x0188, B:61:0x0190, B:63:0x0196, B:65:0x019c, B:67:0x01a8, B:69:0x01c4, B:71:0x01cc, B:75:0x01e0, B:77:0x01e6, B:79:0x01ec, B:80:0x01f5, B:82:0x01fb, B:84:0x0204, B:88:0x0215, B:90:0x0219, B:73:0x01d8, B:92:0x021f, B:52:0x012c, B:54:0x0130, B:85:0x020f, B:25:0x0077, B:16:0x0050), top: B:101:0x000f, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00f2 A[Catch: all -> 0x0229, TRY_ENTER, TryCatch #2 {all -> 0x0229, blocks: (B:3:0x000f, B:5:0x002f, B:6:0x0033, B:7:0x0038, B:8:0x003e, B:9:0x0044, B:17:0x0064, B:19:0x0068, B:23:0x0073, B:26:0x007c, B:27:0x007e, B:29:0x00b4, B:30:0x00c0, B:34:0x00cb, B:37:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0104, B:46:0x0116, B:47:0x0121, B:51:0x0129, B:55:0x0132, B:57:0x0173, B:59:0x0181, B:60:0x0188, B:61:0x0190, B:63:0x0196, B:65:0x019c, B:67:0x01a8, B:69:0x01c4, B:71:0x01cc, B:75:0x01e0, B:77:0x01e6, B:79:0x01ec, B:80:0x01f5, B:82:0x01fb, B:84:0x0204, B:88:0x0215, B:90:0x0219, B:73:0x01d8, B:92:0x021f, B:52:0x012c, B:54:0x0130, B:85:0x020f, B:25:0x0077, B:16:0x0050), top: B:101:0x000f, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0129 A[Catch: all -> 0x0229, TryCatch #2 {all -> 0x0229, blocks: (B:3:0x000f, B:5:0x002f, B:6:0x0033, B:7:0x0038, B:8:0x003e, B:9:0x0044, B:17:0x0064, B:19:0x0068, B:23:0x0073, B:26:0x007c, B:27:0x007e, B:29:0x00b4, B:30:0x00c0, B:34:0x00cb, B:37:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0104, B:46:0x0116, B:47:0x0121, B:51:0x0129, B:55:0x0132, B:57:0x0173, B:59:0x0181, B:60:0x0188, B:61:0x0190, B:63:0x0196, B:65:0x019c, B:67:0x01a8, B:69:0x01c4, B:71:0x01cc, B:75:0x01e0, B:77:0x01e6, B:79:0x01ec, B:80:0x01f5, B:82:0x01fb, B:84:0x0204, B:88:0x0215, B:90:0x0219, B:73:0x01d8, B:92:0x021f, B:52:0x012c, B:54:0x0130, B:85:0x020f, B:25:0x0077, B:16:0x0050), top: B:101:0x000f, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:52:0x012c A[Catch: all -> 0x0229, TryCatch #2 {all -> 0x0229, blocks: (B:3:0x000f, B:5:0x002f, B:6:0x0033, B:7:0x0038, B:8:0x003e, B:9:0x0044, B:17:0x0064, B:19:0x0068, B:23:0x0073, B:26:0x007c, B:27:0x007e, B:29:0x00b4, B:30:0x00c0, B:34:0x00cb, B:37:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0104, B:46:0x0116, B:47:0x0121, B:51:0x0129, B:55:0x0132, B:57:0x0173, B:59:0x0181, B:60:0x0188, B:61:0x0190, B:63:0x0196, B:65:0x019c, B:67:0x01a8, B:69:0x01c4, B:71:0x01cc, B:75:0x01e0, B:77:0x01e6, B:79:0x01ec, B:80:0x01f5, B:82:0x01fb, B:84:0x0204, B:88:0x0215, B:90:0x0219, B:73:0x01d8, B:92:0x021f, B:52:0x012c, B:54:0x0130, B:85:0x020f, B:25:0x0077, B:16:0x0050), top: B:101:0x000f, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0173 A[Catch: all -> 0x0229, TryCatch #2 {all -> 0x0229, blocks: (B:3:0x000f, B:5:0x002f, B:6:0x0033, B:7:0x0038, B:8:0x003e, B:9:0x0044, B:17:0x0064, B:19:0x0068, B:23:0x0073, B:26:0x007c, B:27:0x007e, B:29:0x00b4, B:30:0x00c0, B:34:0x00cb, B:37:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0104, B:46:0x0116, B:47:0x0121, B:51:0x0129, B:55:0x0132, B:57:0x0173, B:59:0x0181, B:60:0x0188, B:61:0x0190, B:63:0x0196, B:65:0x019c, B:67:0x01a8, B:69:0x01c4, B:71:0x01cc, B:75:0x01e0, B:77:0x01e6, B:79:0x01ec, B:80:0x01f5, B:82:0x01fb, B:84:0x0204, B:88:0x0215, B:90:0x0219, B:73:0x01d8, B:92:0x021f, B:52:0x012c, B:54:0x0130, B:85:0x020f, B:25:0x0077, B:16:0x0050), top: B:101:0x000f, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0196 A[Catch: all -> 0x0229, TryCatch #2 {all -> 0x0229, blocks: (B:3:0x000f, B:5:0x002f, B:6:0x0033, B:7:0x0038, B:8:0x003e, B:9:0x0044, B:17:0x0064, B:19:0x0068, B:23:0x0073, B:26:0x007c, B:27:0x007e, B:29:0x00b4, B:30:0x00c0, B:34:0x00cb, B:37:0x00ec, B:40:0x00f2, B:42:0x00f8, B:44:0x0104, B:46:0x0116, B:47:0x0121, B:51:0x0129, B:55:0x0132, B:57:0x0173, B:59:0x0181, B:60:0x0188, B:61:0x0190, B:63:0x0196, B:65:0x019c, B:67:0x01a8, B:69:0x01c4, B:71:0x01cc, B:75:0x01e0, B:77:0x01e6, B:79:0x01ec, B:80:0x01f5, B:82:0x01fb, B:84:0x0204, B:88:0x0215, B:90:0x0219, B:73:0x01d8, B:92:0x021f, B:52:0x012c, B:54:0x0130, B:85:0x020f, B:25:0x0077, B:16:0x0050), top: B:101:0x000f, inners: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v0 */
            /* JADX WARN: Type inference failed for: r12v1 */
            /* JADX WARN: Type inference failed for: r12v10 */
            /* JADX WARN: Type inference failed for: r12v11, types: [boolean] */
            /* JADX WARN: Type inference failed for: r12v12 */
            @Override // X.InterfaceC21706719qY
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(org.json.JSONObject r23, boolean r24) {
                /*
                    Method dump skipped, instructions count: 574
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21701919pm.LIZIZ(org.json.JSONObject, boolean):void");
            }
        });
    }

    public final void LJIILLIIL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                concurrentHashMap.put(next, jSONObject.get(next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.Setting", "updateConcurrentHashMap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LJ.writeLock().lock();
        try {
            this.LIZIZ = concurrentHashMap;
        } finally {
            this.LJ.writeLock().unlock();
        }
    }

    public Setting(Context context) {
        this.LJII = null;
        C21701619pj c21701619pjLJ = C21701619pj.LJ();
        c21701619pjLJ.getClass();
        c21701619pjLJ.LIZ = KevaSpAopHook.getSharedPreferences(context, "TTWebView_Json_Config_Manager", 0);
        c21701619pjLJ.LIZIZ = new C21701819pl();
        c21701619pjLJ.LJFF();
        LJIILLIIL(C21701619pj.LJ().LJFF());
        HashSet hashSet = new HashSet();
        this.LIZLLL = hashSet;
        final C21705319qK c21705319qK = TTWebContext.getInstance().LJFF;
        if (c21705319qK != null) {
            hashSet.add(new Runnable() { // from class: X.19qT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c21705319qK.LJ();
                }
            });
        }
        this.LJII = new PrepareInfo(LJII("sdk_upto_so_versioncode"), LJII("sdk_upto_so_md5"), PrepareInfo.Source.SETTING, LJII("sdk_download_url"), LJII("sdk_signdata"), LJII("sdk_hostabi"), 0L);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.19p8] */
    public final void LJIILIIL(final long j) {
        boolean z;
        if (LIZJ("sdk_disallow_download", false)) {
            C21704019q7.LIZLLL("[Prepare] Disallow prepare by settings.");
            C21702119po.LJ(this.LJII, EventType.PREPARE_DISALLOW_PREPARE);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SdkSharedPrefs sdkSharedPrefs = LJIILL;
        long jCurrentTimeMillis2 = sdkSharedPrefs.LIZIZ.getLong("webview_last_used_time", 0L);
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            sdkSharedPrefs.LIZIZ.edit().putLong("webview_last_used_time", jCurrentTimeMillis2).apply();
        }
        if (jCurrentTimeMillis - jCurrentTimeMillis2 > LJIJJ) {
            z = true;
        } else {
            z = false;
        }
        if (!LJIIZILJ && z) {
            C21704019q7.LIZLLL("[Prepare] Not appropriate time to prepare.");
            C21702119po.LJ(this.LJII, EventType.PREPARE_NOT_ALLOW_PREPARE);
            if (LIZJ("sdk_pre_download", false)) {
                AtomicBoolean atomicBoolean = C21701419ph.LIZJ;
                if (C21705219qJ.LIZ().LIZ.getBoolean("download_task_incomplete", false)) {
                    C21701419ph c21701419ph = new C21701419ph();
                    C21705219qJ.LIZ().LIZ.edit().putBoolean("download_task_incomplete", true).apply();
                    c21701419ph.LJ(10L, false, PrepareInfoNG.PreparePhase.DOWNLOADED);
                }
            }
            LJIJ = true;
            return;
        }
        final ?? r1 = new Runnable() { // from class: X.19p8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!C439990H7a.LIZIZ(TTWebContext.getInstance().LIZ)) {
                        return;
                    }
                    final Setting setting = this.b;
                    long j2 = j;
                    setting.getClass();
                    Runnable runnable = new Runnable() { // from class: X.19p6
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r14v0, types: [X.19p5] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (setting.LIZ.LIZ.compareAndSet(false, true)) {
                                try {
                                    TTWebContext.getInstance().LJI.getClass();
                                    if (!TTAdblockContext.LIZLLL()) {
                                        TTAdblockClient tTAdblockClient = C21697819p7.LIZ;
                                        tTAdblockClient.getClass();
                                        if (TTAdblockClient.LIZ(false)) {
                                            EventStatistics.LJ(EventType.ADBLOCK_ENGINE_CALC, Boolean.TRUE);
                                            String strLJIIIIZZ = Setting.LIZLLL().LJIIIIZZ("adblock_engine_download_url", "");
                                            String strLJIIIIZZ2 = Setting.LIZLLL().LJIIIIZZ("adblock_engine_md5", "");
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(C21702719pu.LJIIIIZZ("AdblockEngine", strLJIIIIZZ2));
                                            sb.append("download.so");
                                            String strRelease = StringBuilderCache.release(sb);
                                            String strLJIIIIZZ3 = Setting.LIZLLL().LJIIIIZZ("adblock_engine_version", "");
                                            String strLJIIIIZZ4 = Setting.LIZLLL().LJIIIIZZ("adblock_engine_abi", "");
                                            if (!strLJIIIIZZ.isEmpty() && !strLJIIIIZZ2.isEmpty() && strLJIIIIZZ4.equals(TTWebContext.LJII())) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("adblock engine download start. url: ");
                                                sb2.append(strLJIIIIZZ);
                                                sb2.append(" md5: ");
                                                sb2.append(strLJIIIIZZ2);
                                                sb2.append(" downloadDest: ");
                                                sb2.append(strRelease);
                                                sb2.append(" version: ");
                                                sb2.append(strLJIIIIZZ3);
                                                sb2.append(" abi: ");
                                                sb2.append(strLJIIIIZZ4);
                                                C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
                                                C21697419p3 c21697419p3LIZLLL = C21697419p3.LIZLLL();
                                                TTAdblockClient.LJII();
                                                boolean zLIZIZ = c21697419p3LIZLLL.LIZIZ(strLJIIIIZZ, strLJIIIIZZ2, strRelease, strLJIIIIZZ3, strLJIIIIZZ4, new Object() { // from class: X.19p5
                                                });
                                                tTAdblockClient.LJI(zLIZIZ);
                                                if (zLIZIZ) {
                                                    C21704119q8.LIZLLL("adblock engine download success.");
                                                    if (tTAdblockClient.LIZLLL.compareAndSet(false, true)) {
                                                        C21704119q8.LIZLLL("initWhenDownloadDone");
                                                        tTAdblockClient.LIZJ();
                                                    }
                                                    c21697419p3LIZLLL.LIZ();
                                                } else {
                                                    C21704119q8.LIZLLL("adblock engine download fail.");
                                                }
                                            } else {
                                                C21704119q8.LIZLLL("adblock engine download url/md5/abi isn't correct.");
                                            }
                                        }
                                    }
                                } finally {
                                    try {
                                    } finally {
                                    }
                                }
                            }
                        }
                    };
                    if (setting.LIZJ("sdk_preinit_download_adblock_engine", false)) {
                        TTWebContext.LJJI(runnable);
                    } else {
                        TTWebContext.LJIJJLI(j2, runnable);
                    }
                    setting.LJIIL(j2, false);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.we.in.Setting$7", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C21704119q8.LIZIZ("PrepareAsync ", th.toString());
                }
            }
        };
        TTWebContext.LJIJJ(new Runnable() { // from class: X.19p9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTWebContext.LJJII(r1);
            }
        }, 0L);
    }

    public final boolean LIZJ(String str, boolean z) {
        if (this.LIZIZ == null) {
            return z;
        }
        try {
            Object objLJFF = LJFF(str);
            if (objLJFF == null) {
                return z;
            }
            return ((Boolean) objLJFF).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.Setting", "getBooleanByKey", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBooleanByKey error:");
            sb.append(e.toString());
            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
            return z;
        }
    }

    public final int LJ(int i, String str) {
        if (this.LIZIZ == null) {
            return i;
        }
        try {
            Object objLJFF = LJFF(str);
            if (objLJFF == null) {
                return i;
            }
            return Integer.parseInt(objLJFF.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.Setting", "getIntByKey", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBooleanByKey error : ");
            sb.append(e.toString());
            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
            return i;
        }
    }

    public final String LJIIIIZZ(String str, String str2) {
        if (this.LIZIZ == null) {
            return str2;
        }
        try {
            Object objLJFF = LJFF(str);
            if (objLJFF == null) {
                return str2;
            }
            return objLJFF.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.Setting", "getStringByKey", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBooleanByKey error : ");
            sb.append(e.toString());
            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
            return str2;
        }
    }

    public final void LJIIL(long j, boolean z) {
        if (LIZJ("sdk_use_preparer_ng", false)) {
            C21704019q7.LIZLLL("Prepare TTWebView so with LibraryPreparerNG.");
            new C21701419ph().LJ(j, z, PrepareInfoNG.PreparePhase.COMPILED);
            return;
        }
        if (this.LJII.LIZIZ()) {
            LJIILL.LJIILJJIL(this.LJII);
            TTWebContext.LJIIIZ().LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Download] No need to download. Because upto md5 ");
            sb.append(this.LJII.b);
            sb.append(" has dexCompile finished.");
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            return;
        }
        if ((LIZJ("sdk_is_builtin", false) || !TextUtils.isEmpty(this.LJII.c)) && !TextUtils.isEmpty(this.LJII.b)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Download] prepare to download. url :");
            sb2.append(this.LJII.c);
            sb2.append(" delayMillis ");
            sb2.append(j);
            sb2.append(" withoutPost ");
            sb2.append(z);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb2));
            if (j == 0) {
                C21704119q8.LIZLLL("Prepare synchronously");
                this.LIZ.LJ(this.LJII);
                if (TTWebContext.LJIIZILJ() && LIZJ("sdk_is_builtin", false)) {
                    LibraryLoader.LJIJI();
                }
                if (this.LJII.LIZIZ()) {
                    TTWebContext.LJJII(new Runnable() { // from class: X.19or
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Setting.LJIILL.LIZIZ.edit().commit();
                            synchronized (this) {
                                ((HashSet) this.a.LIZLLL).remove(null);
                                Iterator it = ((HashSet) this.a.LIZLLL).iterator();
                                while (it.hasNext()) {
                                    Runnable runnable = (Runnable) it.next();
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                }
                            }
                        }
                    });
                    return;
                }
                return;
            }
            RunnableC21700819pb runnableC21700819pb = new RunnableC21700819pb(this, j);
            if (z) {
                ThreadMethodProxy.start(new TransmitThread(runnableC21700819pb));
                return;
            } else {
                C21704019q7.LIZLLL("[Download] Post download Task to App");
                TTWebContext.LJIJJLI(j, runnableC21700819pb);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[Download] No need to download. Because url no updated:");
        sb3.append(this.LJII.c);
        C21704019q7.LIZLLL(StringBuilderCache.release(sb3));
        C21702119po.LJ(this.LJII, EventType.PREPARE_SETTING_NO_NEED);
    }

    public static boolean LJI(String str, int i, boolean z) {
        C21701619pj c21701619pjLJ = C21701619pj.LJ();
        synchronized (c21701619pjLJ) {
            if (c21701619pjLJ.LJFF == null) {
                c21701619pjLJ.LJIIJ();
            }
        }
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d+$").matcher(str);
            if (matcher.find() && str.contains(Constants.COLON_SEPARATOR)) {
                str = matcher.replaceAll("x");
            }
            Integer num = (Integer) ((ConcurrentHashMap) c21701619pjLJ.LJFF).get(str);
            if (num != null) {
                if ((num.intValue() & (1 << (i - 1))) != 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (i == 1 && c21701619pjLJ.LIZLLL != -1) {
                if (c21701619pjLJ.LIZLLL != 1) {
                    return false;
                }
                return true;
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.JsonConfigManager", "getProcessFeature", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getProcessFeature error:");
            sb.append(e.toString());
            C21704119q8.LIZIZ("TT_WEBVIEW", StringBuilderCache.release(sb));
            return z;
        }
    }
}
