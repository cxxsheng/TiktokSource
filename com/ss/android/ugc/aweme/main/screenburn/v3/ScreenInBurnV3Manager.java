package com.ss.android.ugc.aweme.main.screenburn.v3;

import X.C1000403ot;
import X.C1252480iaZ;
import X.C1BWJ;
import X.C1FKE;
import X.InterfaceC1000603ov;
import Y.AActionS608S0100000_50;
import Y.AConsumerS128S0100000_41;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.main.experiment.StableDirectionShiftSetting;
import com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Manager;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes47.dex */
public final class ScreenInBurnV3Manager {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static Disposable LIZLLL;
    public static Disposable LJ;
    public static Disposable LJFF;
    public static final int LJI;
    public static final int LJII;
    public static final SparseArray<WeakReference<View>> LJIIIIZZ;
    public static final Map<Integer, Integer> LJIIIZ;
    public static final Pair<Integer, Integer>[] LJIIJ;

    public static void LIZLLL() {
        for (ScreenInBurnManageService.ShiftLayoutType shiftLayoutType : ScreenInBurnManageService.ShiftLayoutType.values()) {
            LJ(shiftLayoutType);
        }
    }

    static {
        int topShiftDistance;
        int actionShiftDistance;
        int bottomShiftDistance;
        if (C1BWJ.LIZ().getDeviceAllowed() && C1BWJ.LIZ().getCanShiftTop()) {
            topShiftDistance = C1BWJ.LIZ().getTopShiftDistance();
        } else {
            topShiftDistance = 0;
        }
        LIZ = topShiftDistance;
        if (C1BWJ.LIZ().getDeviceAllowed() && C1BWJ.LIZ().getCanShiftAction()) {
            actionShiftDistance = C1BWJ.LIZ().getActionShiftDistance();
        } else {
            actionShiftDistance = 0;
        }
        LIZIZ = actionShiftDistance;
        if (C1BWJ.LIZ().getDeviceAllowed() && C1BWJ.LIZ().getCanShiftBottom()) {
            bottomShiftDistance = C1BWJ.LIZ().getBottomShiftDistance();
        } else {
            bottomShiftDistance = 0;
        }
        LIZJ = bottomShiftDistance;
        LJI = C1BWJ.LIZ().getShiftDuration();
        LJII = C1BWJ.LIZ().getShiftIntervalPeriod();
        LJIIIIZZ = new SparseArray<>();
        LJIIIZ = new LinkedHashMap();
        LJIIJ = new Pair[]{new Pair<>(-1, -1), new Pair<>(0, 0), new Pair<>(-1, 1), new Pair<>(0, 0), new Pair<>(1, 1), new Pair<>(0, 0), new Pair<>(1, -1), new Pair<>(0, 0)};
        if (C1BWJ.LIZ().getDeviceAllowed()) {
            C1252480iaZ c1252480iaZ = C1252480iaZ.a;
            InterfaceC1000603ov interfaceC1000603ov = new InterfaceC1000603ov() { // from class: X.1FKC
                @Override // X.InterfaceC1000603ov
                public final void LIZIZ() {
                    ScreenInBurnV3Manager.LIZLLL();
                }

                @Override // X.InterfaceC1000603ov
                public final void onPause() {
                    ScreenInBurnV3Manager.LIZLLL();
                }

                @Override // X.InterfaceC1000603ov
                public final void onDestroy() {
                    ScreenInBurnV3Manager.LIZLLL();
                    ScreenInBurnV3Manager.LJIIIIZZ.clear();
                }

                @Override // X.InterfaceC1000603ov
                public final void LIZ() {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ScreenInBurnV3Manager$registerObserver$1_onEnterPageFeed");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.1FKF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = ScreenInBurnV3Manager.LIZ;
                            for (ScreenInBurnManageService.ShiftLayoutType shiftLayoutType : ScreenInBurnManageService.ShiftLayoutType.values()) {
                                ScreenInBurnV3Manager.LIZIZ(shiftLayoutType);
                            }
                        }
                    }, 5000L);
                }

                @Override // X.InterfaceC1000603ov
                public final void onResume() {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ScreenInBurnV3Manager$registerObserver$1_onResume");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.1FKG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = ScreenInBurnV3Manager.LIZ;
                            for (ScreenInBurnManageService.ShiftLayoutType shiftLayoutType : ScreenInBurnManageService.ShiftLayoutType.values()) {
                                ScreenInBurnV3Manager.LIZIZ(shiftLayoutType);
                            }
                        }
                    }, 5000L);
                }

                @Override // X.InterfaceC1000603ov
                public final void LIZJ(String str) {
                    if (Intrinsics.areEqual(str, "HOME")) {
                        int i = ScreenInBurnV3Manager.LIZ;
                        ScreenInBurnV3Manager.LJ(ScreenInBurnManageService.ShiftLayoutType.TOP);
                        ScreenInBurnV3Manager.LJ(ScreenInBurnManageService.ShiftLayoutType.ACTION);
                    } else {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "ScreenInBurnV3Manager$registerObserver$1_onTabChange");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.1FKH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = ScreenInBurnV3Manager.LIZ;
                                ScreenInBurnV3Manager.LIZIZ(ScreenInBurnManageService.ShiftLayoutType.TOP);
                                ScreenInBurnV3Manager.LIZIZ(ScreenInBurnManageService.ShiftLayoutType.ACTION);
                            }
                        }, 5000L);
                    }
                }
            };
            c1252480iaZ.getClass();
            C1252480iaZ.LIZ(interfaceC1000603ov);
        }
    }

    public static void LIZIZ(ScreenInBurnManageService.ShiftLayoutType shiftLayoutType) {
        View view;
        WeakReference<View> weakReference = LJIIIIZZ.get(shiftLayoutType.getValue());
        if (weakReference != null && (view = weakReference.get()) != null) {
            LIZJ(view, shiftLayoutType);
        }
    }

    public static void LJ(ScreenInBurnManageService.ShiftLayoutType shiftLayoutType) {
        WeakReference<View> weakReference = LJIIIIZZ.get(shiftLayoutType.getValue());
        if (weakReference != null && weakReference.get() != null) {
            LJFF(shiftLayoutType, false);
        }
    }

    public static int LIZ(ScreenInBurnManageService.ShiftLayoutType shiftLayoutType) {
        int i;
        int i2 = C1FKE.LIZ[shiftLayoutType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    i = LIZIZ;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = LIZJ;
            }
        } else {
            i = LIZ;
        }
        return UnitUtils.dp2px(i);
    }

    public static void LJFF(ScreenInBurnManageService.ShiftLayoutType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1FKE.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Disposable disposable = LJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    LJ = null;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Disposable disposable2 = LJFF;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                LJFF = null;
            }
        } else {
            Disposable disposable3 = LIZLLL;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            LIZLLL = null;
        }
        if (z) {
            LJIIIIZZ.put(type.getValue(), null);
        }
    }

    public static void LIZJ(final View view, final ScreenInBurnManageService.ShiftLayoutType type) {
        boolean z;
        float fNextDouble;
        float fNextDouble2;
        Pair pair;
        C1000403ot c1000403ot;
        Intrinsics.checkNotNullParameter(type, "type");
        int iIntValue = 0;
        if (type == ScreenInBurnManageService.ShiftLayoutType.ACTION) {
            z = true;
        } else {
            z = false;
        }
        LJFF(type, z);
        if (!C1BWJ.LIZ().getDeviceAllowed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startShift ");
            sb.append(type);
            sb.append(">>> strategy disabled.");
            ALog.e("ScreenInBurnV3", StringBuilderCache.release(sb));
            return;
        }
        if (view == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startShift ");
            sb2.append(type);
            sb2.append(">>> layout is null");
            ALog.e("ScreenInBurnV3", StringBuilderCache.release(sb2));
            return;
        }
        if (view.getVisibility() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startShift ");
            sb3.append(type);
            sb3.append(">>> layout is not visible");
            ALog.e("ScreenInBurnV3", StringBuilderCache.release(sb3));
            return;
        }
        if (view.isShown() && view.getWidth() > 0 && view.getHeight() > 0) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (rect.intersect(new Rect(0, 0, ScreenUtils.getScreenWidth(appContextManager.getApplicationContext()), ScreenUtils.getScreenHeight(appContextManager.getApplicationContext())))) {
                if (ScreenInBurnStrategyV6Experiment.LIZ() && (c1000403ot = (C1000403ot) StableDirectionShiftSetting.LIZIZ.getValue()) != null && c1000403ot.LIZ()) {
                    int iLIZ = LIZ(type);
                    Integer num = (Integer) ((LinkedHashMap) LJIIIZ).get(Integer.valueOf(type.getValue()));
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    Pair<Integer, Integer>[] pairArr = LJIIJ;
                    Pair<Integer, Integer> pair2 = pairArr[iIntValue % pairArr.length];
                    pair = new Pair(Float.valueOf((pair2.getFirst().intValue() * iLIZ) - view.getTranslationX()), Float.valueOf((pair2.getSecond().intValue() * iLIZ) - view.getTranslationY()));
                } else {
                    int iLIZ2 = LIZ(type);
                    if (Math.abs(view.getTranslationX()) <= 1.0f && Math.abs(view.getTranslationY()) <= 1.0f) {
                        double dSqrt = iLIZ2 / ((float) Math.sqrt(2.0f));
                        Random.Default r13 = Random.Default;
                        double d = -dSqrt;
                        fNextDouble = (float) r13.nextDouble(d, dSqrt);
                        fNextDouble2 = (float) r13.nextDouble(d, dSqrt);
                        if (Math.abs(fNextDouble) > dSqrt || Math.abs(fNextDouble2) > dSqrt) {
                            fNextDouble = (float) (dSqrt / 2);
                            fNextDouble2 = fNextDouble;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("generateRandomOffset ");
                        sb4.append(type);
                        sb4.append(" random >>> targetOffsetX:");
                        sb4.append(fNextDouble);
                        sb4.append(", targetOffsetY:");
                        sb4.append(fNextDouble2);
                        StringBuilderCache.release(sb4);
                    } else {
                        fNextDouble = -view.getTranslationX();
                        fNextDouble2 = -view.getTranslationY();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("generateRandomOffset ");
                        sb5.append(type);
                        sb5.append(" revert >>> ");
                        sb5.append(type);
                        sb5.append("  targetOffsetX:");
                        sb5.append(view.getTranslationX());
                        sb5.append(", targetOffsetY:");
                        sb5.append(view.getTranslationY());
                        StringBuilderCache.release(sb5);
                    }
                    pair = new Pair(Float.valueOf(fNextDouble), Float.valueOf(fNextDouble2));
                }
                float fFloatValue = ((Number) pair.getFirst()).floatValue();
                float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
                int i = LJI;
                int i2 = LJII;
                int i3 = i / i2;
                float f = i3;
                final float f2 = fFloatValue / f;
                final float f3 = fFloatValue2 / f;
                long j = i2;
                Disposable disposableSubscribe = Observable.intervalRange(1L, i3, j, j, TimeUnit.SECONDS, Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS608S0100000_50(type, 3)).subscribe(new AConsumerS128S0100000_41((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Manager$startShift$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Long r6) {
                        /*
                            r5 = this;
                            java.lang.Long r6 = (java.lang.Long) r6
                            float r4 = r2
                            android.view.View r0 = r3
                            float r0 = r0.getTranslationX()
                            float r4 = r4 + r0
                            float r3 = r4
                            android.view.View r0 = r3
                            float r0 = r0.getTranslationY()
                            float r3 = r3 + r0
                            int r0 = com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Manager.LIZ
                            boolean r0 = com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment.LIZ()
                            r2 = 1
                            if (r0 == 0) goto L84
                            kotlin.Lazy r1 = com.ss.android.ugc.aweme.main.experiment.StableDirectionShiftSetting.LIZIZ
                            java.lang.Object r0 = r1.getValue()
                            X.03ot r0 = (X.C1000403ot) r0
                            if (r0 == 0) goto L84
                            boolean r0 = r0.LIZ()
                            if (r0 != r2) goto L84
                            java.lang.Object r0 = r1.getValue()
                            X.03ot r0 = (X.C1000403ot) r0
                            if (r0 == 0) goto L84
                            java.lang.Integer r1 = r0.LIZIZ()
                            if (r1 == 0) goto L84
                            int r0 = r1.intValue()
                            if (r0 <= 0) goto L84
                            int r1 = r1.intValue()
                        L45:
                            float r0 = java.lang.Math.abs(r4)
                            float r1 = (float) r1
                            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                            if (r0 >= 0) goto L53
                            android.view.View r0 = r3
                            r0.setTranslationX(r4)
                        L53:
                            float r0 = java.lang.Math.abs(r3)
                            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                            if (r0 >= 0) goto L60
                            android.view.View r0 = r3
                            r0.setTranslationY(r3)
                        L60:
                            android.view.View r1 = r3
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.RefreshGPUOptV2.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Number r0 = (java.lang.Number) r0
                            int r0 = r0.intValue()
                            if (r0 != r2) goto L81
                            android.view.ViewParent r1 = r1.getParent()
                            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                            if (r1 == 0) goto L81
                            boolean r0 = r1.getClipChildren()
                            if (r0 != 0) goto L81
                            r1.setClipChildren(r2)
                        L81:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L84:
                            r1 = 10
                            goto L45
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Manager$startShift$disposable$2.invoke(java.lang.Object):java.lang.Object");
                    }
                }, 42));
                int i4 = C1FKE.LIZ[type.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            LJ = disposableSubscribe;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        LJFF = disposableSubscribe;
                    }
                } else {
                    LIZLLL = disposableSubscribe;
                }
                LJIIIIZZ.put(type.getValue(), new WeakReference<>(view));
                return;
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("startShift >>> type:");
        sb6.append(type);
        sb6.append(" layout is not on screen");
        ALog.e("ScreenInBurnV3", StringBuilderCache.release(sb6));
    }
}
