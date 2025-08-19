package com.bytedance.squirtle.security.route.impl;

import X.C0IQT;
import X.C0IQU;
import X.C1235250i8m;
import X.C1235380i8z;
import X.C1235550i9G;
import X.C1235590i9K;
import X.C1235600i9L;
import X.C1235610i9M;
import X.C1235670i9S;
import X.C1235690i9U;
import X.C1235720i9X;
import X.C1235760i9b;
import X.C1235790i9e;
import X.C1235810i9g;
import X.C1236010iA0;
import X.C1236090iA8;
import X.C1236140iAD;
import X.C1238960iEl;
import X.C1239070iEw;
import X.C1281690jLg;
import X.C721202kx;
import X.InterfaceC1281710jLi;
import X.InterfaceC2395571IjQ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.inlet.monitor.InstrumentationHelper;
import com.bytedance.squirtle.security.logbook.LogbookService;
import com.bytedance.squirtle.security.node.HybridRouteGuard;
import com.bytedance.squirtle.security.node.RouteSceneDetector;
import com.bytedance.squirtle.security.route.api.ITrafficShield;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.processors.PublishProcessor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TrafficShieldImpl implements ITrafficShield {
    public static volatile TrafficShieldImpl LIZ;

    public static TrafficShieldImpl LJIIL() {
        if (LIZ == null) {
            synchronized (TrafficShieldImpl.class) {
                if (LIZ == null) {
                    LIZ = new TrafficShieldImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final Flowable<C1235760i9b> LIZ() {
        C1235810i9g c1235810i9g = C1235590i9K.LIZ;
        C1235610i9M c1235610i9M = C1235590i9K.LJI;
        if (c1235610i9M == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeManager");
        }
        PublishProcessor<C1235760i9b> publishProcessor = c1235610i9M.LJII;
        publishProcessor.getClass();
        int i = Flowable.a;
        ObjectHelper.LIZIZ(i, "bufferSize");
        return new FlowableOnBackpressureBuffer(publishProcessor, i, true);
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJI(C1236010iA0 c1236010iA0) {
        C1236140iAD.LIZIZ = c1236010iA0;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJFF(C1238960iEl c1238960iEl) {
        C1235590i9K.LIZ = new C1235810i9g(c1238960iEl);
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJ(C1235720i9X c1235720i9X) {
        Object objCreateFailure;
        try {
            C1235810i9g c1235810i9g = C1235590i9K.LIZ;
            C1235590i9K.LIZIZ(c1235720i9X);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.TrafficShieldImpl", "detectLynxChangedSafety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
            return;
        }
        new Pair(Boolean.TRUE, "");
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIIIZZ(C1235670i9S c1235670i9S) {
        C1235690i9U c1235690i9ULIZ = c1235670i9S.LIZ();
        if (!c1235690i9ULIZ.LIZ()) {
            C1235250i8m.LIZIZ("ExportedComposeShield", "ExportedMgr Enable false");
        } else {
            if (!C1236140iAD.LIZJ.compareAndSet(false, true)) {
                return;
            }
            C1239070iEw.LJ(c1235690i9ULIZ, "exported_compose");
        }
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIIZ(boolean z, boolean z2) {
        C1235550i9G.LIZ = z;
        C1235550i9G.LIZIZ = z2;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIJJI(boolean z, boolean z2) {
        C1236090iA8.LIZ = z;
        C1236090iA8.LIZIZ = z2;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final Pair<Boolean, C0IQT> LIZIZ(WebView webView, C1235720i9X c1235720i9X) {
        Object objCreateFailure;
        try {
            if (!C1235590i9K.LJIIIZ && !C1235590i9K.LJII.LJI()) {
                objCreateFailure = new Pair(Boolean.TRUE, C0IQU.LIZ);
            } else {
                HybridRouteGuard hybridRouteGuard = C1235590i9K.LIZLLL;
                if (hybridRouteGuard == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridRoute");
                }
                objCreateFailure = hybridRouteGuard.LIZ(webView, c1235720i9X);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.TrafficShieldImpl", "detectUrlChangedSafety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Pair<Boolean, C0IQT> pair = (Pair) objCreateFailure;
        if (pair == null) {
            return new Pair<>(Boolean.TRUE, C0IQU.LIZ);
        }
        return pair;
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LIZJ(Context context, C1235670i9S c1235670i9S) {
        C1235590i9K c1235590i9K = C1235590i9K.LJIIJJI;
        Intrinsics.checkExpressionValueIsNotNull(context.getApplicationContext(), "context.applicationContext");
        synchronized (c1235590i9K) {
            if (!c1235670i9S.LIZLLL()) {
                return;
            }
            if (C1235590i9K.LJIIIIZZ.compareAndSet(false, true)) {
                C1235590i9K.LJII = c1235670i9S;
                C1235590i9K.LJFF = new RulerEngineExecute();
                C1235590i9K.LJI = new C1235610i9M();
                C1235590i9K.LJ = new RouteSceneDetector();
                C1235610i9M c1235610i9M = C1235590i9K.LJI;
                if (c1235610i9M == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeManager");
                }
                RouteSceneDetector routeSceneDetector = C1235590i9K.LJ;
                if (routeSceneDetector == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sceneDetector");
                }
                C1235590i9K.LIZJ = new C1235790i9e(c1235610i9M, routeSceneDetector);
                C1235610i9M c1235610i9M2 = C1235590i9K.LJI;
                if (c1235610i9M2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeManager");
                }
                RouteSceneDetector routeSceneDetector2 = C1235590i9K.LJ;
                if (routeSceneDetector2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sceneDetector");
                }
                C1235590i9K.LIZIZ = new C1235600i9L(c1235610i9M2, routeSceneDetector2);
                C1235610i9M c1235610i9M3 = C1235590i9K.LJI;
                if (c1235610i9M3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeManager");
                }
                RouteSceneDetector routeSceneDetector3 = C1235590i9K.LJ;
                if (routeSceneDetector3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sceneDetector");
                }
                C1235590i9K.LIZLLL = new HybridRouteGuard(c1235610i9M3, routeSceneDetector3);
                C1281690jLg.LIZIZ(new InterfaceC1281710jLi() { // from class: X.0i9R
                    @Override // X.InterfaceC1281710jLi
                    public final void onBackground() {
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void onForeground() {
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void onPause(Activity activity) {
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void onStart(Activity activity) {
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void onStop(Activity activity) {
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void LIZ(Activity activity) {
                        Object objCreateFailure;
                        if (C1235590i9K.LJIIIZ && activity != null) {
                            try {
                                C1235600i9L c1235600i9L = C1235590i9K.LIZIZ;
                                if (c1235600i9L == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("internalRoute");
                                }
                                c1235600i9L.LIZIZ(activity);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.RouteShield$init$1", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                C1235250i8m.LIZ("RouteShield", "InnerTraffic Checkout failed", thM1869exceptionOrNullimpl);
                            }
                        }
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void onDestroy(Activity activity) {
                        Object objCreateFailure;
                        if (C1235590i9K.LJIIIZ && activity != null) {
                            try {
                                C1235780i9d.LIZ.remove(C1235390i90.LIZ(activity));
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.RouteShield$init$1", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                C1235250i8m.LIZ("RouteShield", "InnerTraffic Checkout failed", thM1869exceptionOrNullimpl);
                            }
                        }
                    }

                    @Override // X.InterfaceC1281710jLi
                    public final void onResume(Activity activity) {
                        Object objCreateFailure;
                        C1235810i9g c1235810i9g = C1235590i9K.LIZ;
                        try {
                            objCreateFailure = C1235390i90.LIZ(activity);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.RouteShield$init$1", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        C1235590i9K.LJIIJ = (String) objCreateFailure;
                    }
                }, false);
                Lazy lazy = InstrumentationHelper.LIZ;
                InstrumentationHelper.LJIIIIZZ().add(new InterfaceC2395571IjQ() { // from class: X.0i9T
                    @Override // X.InterfaceC2395571IjQ
                    public final void LIZ(Activity activity) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LIZIZ(Context context2, Intent intent, int i, Bundle bundle) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LIZJ(Context context2, Intent intent, Bundle bundle) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LJ(Activity activity) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LJFF(Context context2, Intent intent, int i) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LJI(Activity activity, Bundle bundle) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LJII(Context context2, Intent intent) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void callActivityOnPause(Activity activity) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void callActivityOnResume(Activity activity) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void callActivityOnStop(Activity activity) {
                    }

                    @Override // X.InterfaceC2395571IjQ
                    public final void LIZLLL(Activity activity, Intent intent) {
                        Object objCreateFailure;
                        if (!C1235590i9K.LJIIIZ) {
                            return;
                        }
                        try {
                            C1235600i9L c1235600i9L = C1235590i9K.LIZIZ;
                            if (c1235600i9L == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("internalRoute");
                            }
                            c1235600i9L.LIZIZ(activity);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.RouteShield$init$2", "callActivityOnNewIntent", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1235250i8m.LIZ("RouteShield", "InnerTraffic Checkout failed", thM1869exceptionOrNullimpl);
                        }
                    }
                });
                Func func = new Func() { // from class: X.027i
                    @Override // com.bytedance.ruler.base.interfaces.Func
                    public final Object execute(List<? extends Object> list) {
                        Object objCreateFailure;
                        if (list != null && !list.isEmpty()) {
                            Object obj = list.get(0);
                            try {
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.RouteShield$registerRulerFunc$1", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (obj != null) {
                                objCreateFailure = Uri.parse((String) obj);
                                Result.m1866constructorimpl(objCreateFailure);
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                Uri uri = (Uri) objCreateFailure;
                                if (uri != null) {
                                    C1235810i9g c1235810i9g = C1235590i9K.LIZ;
                                    if (c1235810i9g != null) {
                                        return Boolean.valueOf(c1235810i9g.LIZ(uri, Boolean.FALSE));
                                    }
                                    return Boolean.TRUE;
                                }
                                return Boolean.TRUE;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                        }
                        return Boolean.TRUE;
                    }
                };
                AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
                C721202kx.LIZ(func);
                LogbookService.LJIIL().LIZJ();
                C1235590i9K.LJIIIZ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RouteShield init end. ");
                sb.append(c1235670i9S);
                C1235250i8m.LIZIZ("RouteShield", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final boolean LJII(Activity activity, String str, String str2) {
        Object objCreateFailure;
        boolean z;
        try {
            C1235810i9g c1235810i9g = C1235590i9K.LIZ;
            if (str2 == null) {
                str2 = "main";
            }
            if (!C1235590i9K.LJIIIZ) {
                z = true;
            } else {
                C1235600i9L c1235600i9L = C1235590i9K.LIZIZ;
                if (c1235600i9L == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("internalRoute");
                }
                z = !Intrinsics.areEqual(c1235600i9L.LIZ(activity, str, str2).LJFF, "block");
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.TrafficShieldImpl", "internalRouteCheckinSafety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final void LJIIJ(final int i, String str, final boolean z) {
        HybridRouteGuard hybridRouteGuard = C1235590i9K.LIZLLL;
        if (hybridRouteGuard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridRoute");
        }
        Function1<C1235380i8z, Unit> function1 = new Function1<C1235380i8z, Unit>() { // from class: com.bytedance.squirtle.security.route.impl.RouteShield$updateSeclinkResultByUrl$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1235380i8z c1235380i8z) {
                C1235380i8z c1235380i8z2 = c1235380i8z;
                if (c1235380i8z2 != null) {
                    c1235380i8z2.LJIIZILJ = Integer.valueOf(i);
                    c1235380i8z2.LJIJJ = Boolean.valueOf(z);
                }
                return Unit.INSTANCE;
            }
        };
        List<C1235380i8z> list = (List) ((LinkedHashMap) hybridRouteGuard.LIZLLL.LJ).get(str);
        if (list != null) {
            for (final C1235380i8z c1235380i8z : list) {
                final int iIdentityHashCode = System.identityHashCode(c1235380i8z);
                if (iIdentityHashCode != 0) {
                    function1.invoke(c1235380i8z);
                    final C1235610i9M c1235610i9M = hybridRouteGuard.LIZLLL;
                    c1235610i9M.LJIIIIZZ.execute(new Runnable() { // from class: X.0i9Q
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure;
                            C1235700i9V c1235700i9V = c1235610i9M.LIZLLL;
                            int i2 = iIdentityHashCode;
                            C1235380i8z c1235380i8z2 = c1235380i8z;
                            String str2 = (String) ((LinkedHashMap) c1235700i9V.LIZJ).get(Integer.valueOf(i2));
                            if (str2 != null) {
                                try {
                                    InterfaceC1241000iI3 interfaceC1241000iI3 = c1235700i9V.LIZ;
                                    Gson gson = C1242220iK1.LIZ;
                                    interfaceC1241000iI3.putString(str2, C1242220iK1.LIZJ(C1235400i91.LIZ(c1235380i8z2)));
                                    c1235700i9V.LIZJ.remove(Integer.valueOf(i2));
                                    c1235700i9V.LIZJ.put(Integer.valueOf(System.identityHashCode(c1235380i8z2)), str2);
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.nod.InletDataStore", "updateNodeToStorage", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.bytedance.squirtle.security.route.api.ITrafficShield
    public final boolean LIZLLL(String str, String str2, String str3, boolean z) {
        Object objCreateFailure;
        try {
            C1235810i9g c1235810i9g = C1235590i9K.LIZ;
            objCreateFailure = Boolean.valueOf(C1235590i9K.LIZJ(str, str2, str3, z));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.rou.im.TrafficShieldImpl", "exportCheckinSafety", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
