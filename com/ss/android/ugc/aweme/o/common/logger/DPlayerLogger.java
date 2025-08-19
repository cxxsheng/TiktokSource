package com.ss.android.ugc.aweme.o.common.logger;

import X.C543101xK;
import X.InterfaceC1689870ty2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS2S5100000_33;
import kotlin.jvm.internal.ALambdaS3S4200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DPlayerLogger {
    public static final DPlayerLogger LIZ = new DPlayerLogger();
    public static final boolean LIZIZ = ((Boolean) DPlayerGrayALogExperiment.LIZ.getValue()).booleanValue();
    public static final boolean LIZJ = ((Boolean) DPlayerOnLineLoggerExperiment.LIZ.getValue()).booleanValue();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1323));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1324));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DPlayerLogLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DPlayerLogLevel[] $VALUES;
        public static final DPlayerLogLevel DEBUG;
        public static final DPlayerLogLevel GRAY;
        public static final DPlayerLogLevel ONLINE;

        public static EnumEntries<DPlayerLogLevel> getEntries() {
            return $ENTRIES;
        }

        public static DPlayerLogLevel[] values() {
            return (DPlayerLogLevel[]) $VALUES.clone();
        }

        static {
            DPlayerLogLevel dPlayerLogLevel = new DPlayerLogLevel("ONLINE", 0);
            ONLINE = dPlayerLogLevel;
            DPlayerLogLevel dPlayerLogLevel2 = new DPlayerLogLevel("GRAY", 1);
            GRAY = dPlayerLogLevel2;
            DPlayerLogLevel dPlayerLogLevel3 = new DPlayerLogLevel("DEBUG", 2);
            DEBUG = dPlayerLogLevel3;
            DPlayerLogLevel[] dPlayerLogLevelArr = {dPlayerLogLevel, dPlayerLogLevel2, dPlayerLogLevel3};
            $VALUES = dPlayerLogLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dPlayerLogLevelArr);
        }

        public static DPlayerLogLevel valueOf(String str) {
            return (DPlayerLogLevel) Enum.valueOf(DPlayerLogLevel.class, str);
        }

        public DPlayerLogLevel(String str, int i) {
        }
    }

    public static InterfaceC1689870ty2 LJ() {
        return (InterfaceC1689870ty2) LIZLLL.getValue();
    }

    public static boolean LJFF(DPlayerLogLevel dPlayerLogLevel) {
        if (dPlayerLogLevel == DPlayerLogLevel.DEBUG) {
            return false;
        }
        if (!LIZIZ && !LIZJ) {
            return false;
        }
        if (LIZJ && dPlayerLogLevel == DPlayerLogLevel.GRAY) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJFF(DPlayerLogLevel.ONLINE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DFeed-Err : ");
            sb.append(msg);
            sb.append(' ');
            LJ().LIZJ(StringBuilderCache.release(sb), null, null);
        }
    }

    public static void LJI(DPlayerLogLevel dPlayerLogLevel, InterfaceC1689870ty2 interfaceC1689870ty2, Function0 function0) {
        String str;
        String str2;
        if (LIZIZ) {
            if ((dPlayerLogLevel == DPlayerLogLevel.ONLINE || dPlayerLogLevel == DPlayerLogLevel.GRAY) && (str2 = (String) function0.invoke()) != null) {
                interfaceC1689870ty2.LIZ(str2);
                return;
            }
            return;
        }
        if (LIZJ && dPlayerLogLevel == DPlayerLogLevel.ONLINE && (str = (String) function0.invoke()) != null) {
            interfaceC1689870ty2.LIZ(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZ(com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r9, java.lang.String r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11) {
        /*
            r8 = this;
            r5 = 0
            if (r11 == 0) goto Lb
            boolean r0 = r11.isEmpty()     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto L14
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L85
            r2.<init>()     // Catch: java.lang.Throwable -> L85
            goto L19
        L14:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L85
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L85
        L19:
            if (r9 == 0) goto L1c
            goto L1e
        L1c:
            r0 = r5
            goto L24
        L1e:
            X.0tmc r0 = r9.LJIIJ     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L85
        L24:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L3a
            java.lang.String r1 = "event_type"
            if (r9 == 0) goto L38
            X.0tmc r0 = r9.LJIIJ     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L38
            java.lang.String r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L85
        L34:
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L85
            goto L3a
        L38:
            r0 = r5
            goto L34
        L3a:
            if (r9 == 0) goto L3d
            goto L3f
        L3d:
            r0 = r5
            goto L41
        L3f:
            java.lang.String r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L85
        L41:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L50
            java.lang.String r1 = "client_id"
            if (r9 == 0) goto L57
            java.lang.String r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L85
        L4d:
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L85
        L50:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r10)     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L61
            goto L59
        L57:
            r0 = r5
            goto L4d
        L59:
            if (r9 == 0) goto L6d
            X.0tmc r0 = r9.LJIIJ     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L6d
            java.lang.String r10 = r0.LJII     // Catch: java.lang.Throwable -> L85
        L61:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r10)     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L6f
            java.lang.String r0 = "aid"
            r2.put(r0, r10)     // Catch: java.lang.Throwable -> L85
            goto L6f
        L6d:
            r10 = r5
            goto L61
        L6f:
            if (r9 == 0) goto L84
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r9.LIZ()     // Catch: java.lang.Throwable -> L85
            if (r0 == 0) goto L84
            java.lang.String r1 = "simplayer_id"
            int r0 = r0.hashCode()     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = java.lang.Integer.toHexString(r0)     // Catch: java.lang.Throwable -> L85
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L85
        L84:
            return r2
        L85:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.o.com.log3.dpl"
            java.lang.String r2 = "buex"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r3 = "buildExtra error"
            r6 = 0
            r7 = 12
            r2 = r8
            LIZJ(r2, r3, r4, r5, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ(com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig, java.lang.String, java.util.Map):org.json.JSONObject");
    }

    public static void LJIIIZ(final String className, final String method, final String str, final String str2, final String str3, final Map map) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!LJFF(DPlayerLogLevel.ONLINE)) {
            return;
        }
        SimRadar.exec(new Runnable() { // from class: com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger$logO$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJI(DPlayerLogger.DPlayerLogLevel.ONLINE, (InterfaceC1689870ty2) DPlayerLogger.LJ.getValue(), new ALambdaS2S5100000_33(className, method, str, str2, str3, map, 1));
            }
        });
    }

    public static void LJII(final DClientConfig config, final String className, final String method, String str, String str2, int i) {
        final String str3 = str2;
        final String str4 = str;
        final Map map = null;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(method, "method");
        if (LJFF(DPlayerLogLevel.DEBUG)) {
            SimRadar.exec(new Runnable() { // from class: com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger$logD$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                    DPlayerLogger.LJI(DPlayerLogger.DPlayerLogLevel.DEBUG, DPlayerLogger.LJ(), new ALambdaS3S4200000_33(className, method, str4, str3, config, map, 0));
                }
            });
        }
    }

    public static void LJIIIIZZ(final DClientConfig config, final String className, final String method, String str, String str2, int i) {
        final String str3 = str2;
        final String str4 = str;
        final Map map = null;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(method, "method");
        if (LJFF(DPlayerLogLevel.GRAY)) {
            SimRadar.exec(new Runnable() { // from class: com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger$logG$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                    DPlayerLogger.LJI(DPlayerLogger.DPlayerLogLevel.GRAY, DPlayerLogger.LJ(), new ALambdaS3S4200000_33(className, method, str4, str3, config, map, 1));
                }
            });
        }
    }

    public static void LJIIJ(final DClientConfig config, final String className, final String method, String str, String str2, int i) {
        final String str3 = str2;
        final String str4 = str;
        final Map map = null;
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(method, "method");
        if (LJFF(DPlayerLogLevel.ONLINE)) {
            SimRadar.exec(new Runnable() { // from class: com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger$logO$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                    DPlayerLogger.LJI(DPlayerLogger.DPlayerLogLevel.ONLINE, DPlayerLogger.LJ(), new ALambdaS3S4200000_33(className, method, str4, str3, config, map, 2));
                }
            });
        }
    }

    public static void LIZJ(DPlayerLogger dPlayerLogger, String msg, final Throwable th, Map map, boolean z, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        dPlayerLogger.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJFF(DPlayerLogLevel.ONLINE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DPlayer-Err : ");
            sb.append(msg);
            sb.append(' ');
            final String strRelease = StringBuilderCache.release(sb);
            LJ().LIZJ(strRelease, map, th);
            if (z) {
                SimRadar.exec(new Runnable() { // from class: X.0ty1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
                        DPlayerLogger.LJ().LIZIZ(strRelease, th);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ(String str, String str2, String str3, String str4, String str5, DClientConfig dClientConfig, Map map, int i) {
        DPlayerScene dPlayerScene;
        String value;
        DPlayerLogger dPlayerLogger = LIZ;
        String strLIZJ = null;
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            dClientConfig = null;
        }
        if ((i & 64) != 0) {
            map = null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('#');
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            if (dClientConfig != null && (dPlayerScene = dClientConfig.LIZ) != null && (value = dPlayerScene.getValue()) != null) {
                str5 = value;
            }
            strLIZJ = C543101xK.LIZJ(strRelease, str3, str5, dPlayerLogger.LIZ(dClientConfig, str4, map));
            return strLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.com.log3.dpl", "bume", "java/lang/Throwable", ProfileManager.VERSION);
            LIZJ(dPlayerLogger, "HunterLoggerUtil.format error", th, null, false, 12);
            return strLIZJ;
        }
    }
}
