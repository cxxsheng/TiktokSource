package com.bytedance.android.livesdk.widget;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes46.dex */
public final class DrawScrollStrategy {
    public static Map<String, String> LIZ;
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static float LIZLLL;
    public static int LJ;
    public static float LJFF;
    public static float LJI;
    public static float LJII;
    public static int LJIIIIZZ;

    public static float LIZ() {
        Object objCreateFailure;
        String str;
        Object obj = null;
        try {
            Map<String, String> map = LIZ;
            if (map != null && (str = map.get("click_factor")) != null) {
                objCreateFailure = Float.valueOf(Float.parseFloat(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.dra15", "paclfac1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Float f = (Float) obj;
        if (f != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public static float LIZIZ() {
        Object objCreateFailure;
        String str;
        Object obj = null;
        try {
            Map<String, String> map = LIZ;
            if (map != null && (str = map.get("down_distance")) != null) {
                objCreateFailure = Float.valueOf(Float.parseFloat(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.dra15", "padow1dis5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Float f = (Float) obj;
        if (f != null) {
            return f.floatValue();
        }
        return 0.6f;
    }

    public static int LIZJ() {
        Object objCreateFailure;
        String str;
        Object obj = null;
        try {
            Map<String, String> map = LIZ;
            if (map != null && (str = map.get("fling_distance")) != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.dra15", "paflidis5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return 25;
    }

    public static int LIZLLL() {
        Object objCreateFailure;
        String str;
        Object obj = null;
        try {
            Map<String, String> map = LIZ;
            if (map != null && (str = map.get("fling_velocity")) != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.dra15", "paflivel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return 400;
    }

    public static float LJ() {
        Object objCreateFailure;
        String str;
        Object obj = null;
        try {
            Map<String, String> map = LIZ;
            if (map != null && (str = map.get("up_distance")) != null) {
                objCreateFailure = Float.valueOf(Float.parseFloat(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.dra15", "paupdis5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Float f = (Float) obj;
        if (f != null) {
            return f.floatValue();
        }
        return 0.4f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:3:0x0040, B:5:0x004b, B:7:0x005c, B:10:0x006a, B:15:0x0074, B:17:0x007e, B:18:0x0084, B:20:0x0088, B:21:0x009a, B:9:0x0064), top: B:28:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    static {
        /*
            com.bytedance.android.livesdk.widget.DrawScrollStrategy r0 = new com.bytedance.android.livesdk.widget.DrawScrollStrategy
            r0 = 46
            kotlin.jvm.internal.AFLambdaS347S0000000_49 r0 = kotlin.jvm.internal.AFLambdaS347S0000000_49.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS347S0000000_49 r0 = (kotlin.jvm.internal.AFLambdaS347S0000000_49) r0
            kotlin.Lazy r3 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZIZ = r3
            r0 = 1
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZJ = r0
            r0 = 1077936128(0x40400000, float:3.0)
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZLLL = r0
            int r0 = LIZLLL()
            float r1 = (float) r0
            float r0 = com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZLLL
            float r1 = r1 * r0
            int r0 = (int) r1
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LJ = r0
            float r0 = LIZIZ()
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LJFF = r0
            float r0 = LJ()
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LJI = r0
            float r0 = LIZ()
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LJII = r0
            int r0 = LIZJ()
            float r1 = (float) r0
            float r0 = com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZLLL
            float r1 = r1 * r0
            int r0 = (int) r1
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LJIIIIZZ = r0
            r8 = 0
            java.lang.Class<com.bytedance.android.live.strategy.api.IStrategyService> r0 = com.bytedance.android.live.strategy.api.IStrategyService.class
            com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Throwable -> L9e
            com.bytedance.android.live.strategy.api.IStrategyService r4 = (com.bytedance.android.live.strategy.api.IStrategyService) r4     // Catch: java.lang.Throwable -> L9e
            r10 = 0
            if (r4 == 0) goto L6d
            java.lang.String r5 = "draw_slide_params"
            java.lang.Object r6 = r3.getValue()     // Catch: java.lang.Throwable -> L9e
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Throwable -> L9e
            r7 = 1
            r9 = 8
            androidx.lifecycle.LiveData r2 = com.bytedance.android.live.strategy.api.IStrategyService.DefaultImpls.getFactor$default(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L64
            java.lang.Object r1 = r2.getValue()     // Catch: java.lang.Throwable -> L9e
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L9e
            if (r1 != 0) goto L6a
        L64:
            java.lang.Object r1 = r3.getValue()     // Catch: java.lang.Throwable -> L9e
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L9e
        L6a:
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZ = r1     // Catch: java.lang.Throwable -> L9e
            goto L6f
        L6d:
            r2 = r10
            goto L64
        L6f:
            if (r1 == 0) goto L72
            goto L74
        L72:
            r0 = 0
            goto L84
        L74:
            java.lang.String r0 = "enable"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L72
            java.lang.String r0 = "true"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L9e
        L84:
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZJ = r0     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L9a
            r0 = 22
            kotlin.jvm.internal.AFLambdaS408S0000000_49 r1 = kotlin.jvm.internal.AFLambdaS408S0000000_49.get$arr$(r0)     // Catch: java.lang.Throwable -> L9e
            kotlin.jvm.internal.AFLambdaS408S0000000_49 r1 = (kotlin.jvm.internal.AFLambdaS408S0000000_49) r1     // Catch: java.lang.Throwable -> L9e
            X.03KT r0 = new X.03KT     // Catch: java.lang.Throwable -> L9e
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L9e
            r2.observeForever(r0)     // Catch: java.lang.Throwable -> L9e
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9e
        L9a:
            kotlin.Result.m1866constructorimpl(r10)     // Catch: java.lang.Throwable -> L9e
            goto Lb1
        L9e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.w.dra15"
            java.lang.String r2 = "<clinit>"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r10)
        Lb1:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r10)
            if (r0 == 0) goto Lc3
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZJ = r8
            kotlin.Lazy r0 = com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            com.bytedance.android.livesdk.widget.DrawScrollStrategy.LIZ = r0
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.DrawScrollStrategy.<clinit>():void");
    }
}
