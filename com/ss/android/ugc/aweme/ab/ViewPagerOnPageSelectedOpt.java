package com.ss.android.ugc.aweme.ab;

import X.C2244811Cmq;
import com.bytedance.ies.abmock.ABManager;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ViewPagerOnPageSelectedOpt {
    public static final ViewPagerOnPageSelectedOpt LIZ = new ViewPagerOnPageSelectedOpt();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final HashSet<String> LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                C2244811Cmq.LIZ.getClass();
                boolean z = true;
                if (C2244811Cmq.LIZ().LIZIZ() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optScrollerType$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "vp_on_page_scroll_loose", 31744, 0));
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2AdEnable$2
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                /*
                    r2 = this;
                    X.1Cmq r0 = X.C2244811Cmq.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config r0 = X.C2244811Cmq.LIZ()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2AdConfig r0 = r0.LIZ()
                    if (r0 == 0) goto L1b
                    int r1 = r0.LIZ()
                    r0 = 1
                    if (r1 != r0) goto L1b
                L16:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L1b:
                    r0 = 0
                    goto L16
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2AdEnable$2.invoke():java.lang.Object");
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2LiveEnable$2
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                /*
                    r2 = this;
                    X.1Cmq r0 = X.C2244811Cmq.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config r0 = X.C2244811Cmq.LIZ()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2LiveConfig r0 = r0.LIZLLL()
                    if (r0 == 0) goto L1b
                    int r1 = r0.LIZ()
                    r0 = 1
                    if (r1 != r0) goto L1b
                L16:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L1b:
                    r0 = 0
                    goto L16
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2LiveEnable$2.invoke():java.lang.Object");
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2FamiliarEnable$2
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                /*
                    r2 = this;
                    X.1Cmq r0 = X.C2244811Cmq.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config r0 = X.C2244811Cmq.LIZ()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2FamiliarConfig r0 = r0.LIZJ()
                    if (r0 == 0) goto L1b
                    int r1 = r0.LIZ()
                    r0 = 1
                    if (r1 != r0) goto L1b
                L16:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L1b:
                    r0 = 0
                    goto L16
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optOnPageChange2FamiliarEnable$2.invoke():java.lang.Object");
            }
        });
        LJI = new HashSet<>();
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optEnablePlayerEventDelay$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                ViewPagerOnPageSelectedOpt.LIZ.getClass();
                boolean z = false;
                if (ViewPagerOnPageSelectedOpt.LIZ()) {
                    C2244811Cmq.LIZ.getClass();
                    ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
                    if (viewPagerOnPageChange2PlayerEventConfigLJ != null && viewPagerOnPageChange2PlayerEventConfigLJ.LIZIZ() == 1) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventDelayFactor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                C2244811Cmq.LIZ.getClass();
                ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
                if (viewPagerOnPageChange2PlayerEventConfigLJ != null) {
                    return Float.valueOf(viewPagerOnPageChange2PlayerEventConfigLJ.LIZJ());
                }
                return null;
            }
        });
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventDelayFactor2$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                C2244811Cmq.LIZ.getClass();
                ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
                if (viewPagerOnPageChange2PlayerEventConfigLJ != null) {
                    return Float.valueOf(viewPagerOnPageChange2PlayerEventConfigLJ.LIZLLL());
                }
                return null;
            }
        });
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventPlayStatusHook$2
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                /*
                    r2 = this;
                    X.1Cmq r0 = X.C2244811Cmq.LIZ
                    r0.getClass()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config r0 = X.C2244811Cmq.LIZ()
                    com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2PlayerEventConfig r0 = r0.LJ()
                    if (r0 == 0) goto L1b
                    int r1 = r0.LJFF()
                    r0 = 1
                    if (r1 != r0) goto L1b
                L16:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L1b:
                    r0 = 0
                    goto L16
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventPlayStatusHook$2.invoke():java.lang.Object");
            }
        });
        LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventShortEventThreshold$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                C2244811Cmq.LIZ.getClass();
                ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
                if (viewPagerOnPageChange2PlayerEventConfigLJ != null) {
                    return Long.valueOf(viewPagerOnPageChange2PlayerEventConfigLJ.LJII());
                }
                return null;
            }
        });
        LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventClearEvent$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                ViewPagerOnPageSelectedOpt.LIZ.getClass();
                boolean z = false;
                if (((Boolean) ViewPagerOnPageSelectedOpt.LJII.getValue()).booleanValue()) {
                    C2244811Cmq.LIZ.getClass();
                    ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
                    if (viewPagerOnPageChange2PlayerEventConfigLJ != null && viewPagerOnPageChange2PlayerEventConfigLJ.LIZ() == 1) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
        LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt$optPlayerEventStopDaemonDelay$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                C2244811Cmq.LIZ.getClass();
                ViewPagerOnPageChange2PlayerEventConfig viewPagerOnPageChange2PlayerEventConfigLJ = C2244811Cmq.LIZ().LJ();
                if (viewPagerOnPageChange2PlayerEventConfigLJ != null) {
                    return Integer.valueOf(viewPagerOnPageChange2PlayerEventConfigLJ.LJIIIIZZ());
                }
                return null;
            }
        });
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS346S0000000_48.get$arr$(34));
    }

    public static boolean LIZJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return LJI.contains(aid);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[PHI: r1
      0x003a: PHI (r1v1 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:7:0x0018, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6, boolean r7) {
        /*
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4 = 0
            if (r5 == 0) goto L5d
            java.lang.String r0 = r5.getAid()
            if (r0 == 0) goto L5d
            java.util.HashSet<java.lang.String> r2 = com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LJI
            java.lang.String r0 = r5.getAid()
            boolean r1 = kotlin.collections.CollectionsKt.contains(r2, r0)
            if (r1 != 0) goto L3a
            if (r7 == 0) goto L5d
            boolean r0 = LIZ()
            r1 = 1
            if (r0 != 0) goto L8e
            r3 = 0
        L24:
            boolean r0 = r5.isAd()
            if (r0 == 0) goto L5e
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L36:
            if (r3 == 0) goto L5d
            if (r0 == 0) goto L5d
        L3a:
            r4 = r1
            int r1 = r2.size()
            r0 = 10
            if (r1 <= r0) goto L46
            r2.clear()
        L46:
            java.lang.String r0 = r5.getAid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L5d
            java.lang.String r0 = r5.getAid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.add(r0)
        L5d:
            return r4
        L5e:
            boolean r0 = r5.isLive()
            if (r0 == 0) goto L71
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L36
        L71:
            boolean r0 = r5.isFamiliar()
            if (r0 == 0) goto L84
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LJFF
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L36
        L84:
            int r0 = r5.getAwemeType()
            if (r0 != 0) goto L8c
            r0 = 1
            goto L36
        L8c:
            r0 = 0
            goto L36
        L8e:
            X.1Cmq r0 = X.C2244811Cmq.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config r0 = X.C2244811Cmq.LIZ()
            com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2SceneConfig r0 = r0.LJFF()
            if (r0 == 0) goto Lbd
            int r0 = r0.LIZ()
            if (r0 != r1) goto Lbd
            com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config r0 = X.C2244811Cmq.LIZ()
            com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2SceneConfig r0 = r0.LJFF()
            if (r0 == 0) goto Lbb
            java.util.ArrayList r0 = r0.LIZIZ()
        Lb1:
            java.util.List r0 = X.C0G0D.LIZ(r0)
            boolean r3 = r0.contains(r6)
            goto L24
        Lbb:
            r0 = 0
            goto Lb1
        Lbd:
            r3 = 1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):boolean");
    }
}
