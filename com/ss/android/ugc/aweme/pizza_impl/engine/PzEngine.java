package com.ss.android.ugc.aweme.pizza_impl.engine;

import X.AbstractC1790550waQ;
import X.C1790020wZZ;
import X.C1790340wa5;
import X.C1790350wa6;
import X.C1790360wa7;
import X.C1790480waJ;
import X.C1790490waK;
import X.C1790580waT;
import X.C1790680wad;
import X.C1790700waf;
import X.C1790730wai;
import X.C1790740waj;
import X.C1790750wak;
import X.C1790760wal;
import X.C1790770wam;
import X.C1790900waz;
import X.C1791600wc7;
import X.C561620Ltd;
import X.C968690bCq;
import X.InterfaceC1790660wab;
import X.InterfaceC1790800wap;
import X.InterfaceC1790810waq;
import X.InterfaceC1790820war;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC547590LSw;
import Y.AComparatorS64S0000000_10;
import android.os.SystemClock;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.context.PzContextManager;
import com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomainsManager;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.ss.android.ugc.aweme.pizza_impl.mob.PzMobHelper;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaAddVerifyComponentTypeAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzStateCheckCrashEnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class PzEngine implements InterfaceC1791130wbM {
    public final String LIZIZ;
    public final C1790900waz LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final C1790340wa5 LJI;

    @Override // X.InterfaceC1791130wbM
    public final String getDomain() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1791130wbM
    public final boolean LIZIZ() {
        C561620Ltd listener = C561620Ltd.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
        PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(this.LIZIZ);
        ConcurrentHashMap<String, C1790350wa6> concurrentHashMap2 = PzConfigDataManager.LIZ;
        String domainName = pzDomainLIZIZ.LIZ;
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        if (Intrinsics.areEqual(PzConfigDataManager.LJIIIIZZ.get(domainName), Boolean.TRUE)) {
            HomeTabLottieConfigManager.LJ(1);
            return true;
        }
        CopyOnWriteArrayList<InterfaceC547590LSw> copyOnWriteArrayList = PzConfigDataManager.LJIIIZ.get(domainName);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1791130wbM
    public final void LJFF(final InterfaceC1790660wab listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0wan
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!((List) this.a.LJFF.getValue()).contains(listener)) {
                    ((List) this.a.LJFF.getValue()).add(listener);
                }
            }
        });
    }

    @Override // X.InterfaceC1791130wbM
    public final void Zd(final InterfaceC1790660wab listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0wao
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((List) this.a.LJFF.getValue()).remove(listener);
            }
        });
    }

    @Override // X.InterfaceC1791130wbM
    public final C1791600wc7 LJ(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        PzComponent pzComponent = (PzComponent) component;
        pzComponent.LJ = 1;
        C1790760wal c1790760walLJIILL = LJIILL(component);
        pzComponent.LJ = 0;
        return c1790760walLJIILL.LIZ;
    }

    @Override // X.InterfaceC1791130wbM
    public final C1791600wc7 LJI(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        PzComponent pzComponent = (PzComponent) component;
        pzComponent.LJ = 1;
        PzMobHelper.LJ(pzComponent, jElapsedRealtime, SyncSampleEntry.TYPE);
        C1791600wc7 c1791600wc7LJIILJJIL = LJIILJJIL(component);
        pzComponent.LJ = 0;
        return c1791600wc7LJIILJJIL;
    }

    @Override // X.InterfaceC1791130wbM
    public final void LJIIIZ(InterfaceC1790820war observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!((CopyOnWriteArrayList) this.LJ.getValue()).contains(observer)) {
            ((CopyOnWriteArrayList) this.LJ.getValue()).add(observer);
        }
    }

    public static boolean LJIIL(PzComponent pzComponent) {
        List<String> listLIZLLL;
        C1790700waf c1790700waf;
        C1790680wad c1790680wad = pzComponent.LIZIZ;
        if (c1790680wad != null && c1790680wad.LJFF) {
            C1790490waK c1790490waK = pzComponent.LIZJ;
            if (c1790490waK == null || (listLIZLLL = c1790490waK.LIZLLL()) == null || listLIZLLL.isEmpty() || ((c1790700waf = pzComponent.LIZLLL) != null && !c1790700waf.LJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1791130wbM
    public final void LIZJ(List<? extends InterfaceC1790950wb4> components) {
        Intrinsics.checkNotNullParameter(components, "components");
        C1790900waz c1790900waz = this.LIZJ;
        if (c1790900waz != null && c1790900waz.LIZIZ) {
            final ArrayList arrayList = new ArrayList();
            arrayList.addAll(components);
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            PzDomainsManager.LIZIZ(this.LIZIZ).LIZLLL().submit(new Runnable() { // from class: X.0wae
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    for (InterfaceC1790950wb4 interfaceC1790950wb4 : arrayList) {
                        Intrinsics.checkNotNull(interfaceC1790950wb4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pizza_impl.component.PzComponent");
                        PzComponent pzComponent = (PzComponent) interfaceC1790950wb4;
                        if (pzComponent.LJ == 0) {
                            pzComponent.LIZ = null;
                            pzComponent.LIZIZ = null;
                            pzComponent.LIZJ = null;
                            pzComponent.LIZLLL = null;
                            synchronized (PzComponent.LJI) {
                                if (PzComponent.LJIIIIZZ < 20) {
                                    pzComponent.LJFF = PzComponent.LJII;
                                    PzComponent.LJII = pzComponent;
                                    PzComponent.LJIIIIZZ++;
                                    pzComponent.LJ = 2;
                                }
                            }
                        }
                    }
                }
            });
            this.LJI.LIZJ = false;
        }
    }

    @Override // X.InterfaceC1791130wbM
    public final List<C1790490waK> LJII(String componentType) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        try {
            objCreateFailure = this.LJI.LIZIZ(componentType);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.pze", "gcom2con21", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, this.LIZLLL);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List<C1790490waK> list = (List) objCreateFailure;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC1791130wbM
    public final C1790490waK LJIIIIZZ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        try {
            return this.LJI.LIZ(componentId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.pze", "gcom2con", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, this.LIZLLL);
                return null;
            }
            return null;
        }
    }

    @Override // X.InterfaceC1791130wbM
    public final void Q4(InterfaceC1790950wb4 component) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(component, "component");
        try {
            PzContextManager.LIZJ(component);
            C1790700waf c1790700waf = ((PzComponent) component).LIZLLL;
            if (c1790700waf == null || (str = c1790700waf.LIZ) == null) {
                str = "";
            }
            LJIILIIL(component, "removed", str);
            if (c1790700waf != null) {
                c1790700waf.LIZ = "removed";
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.pze", "remfcon5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, this.LIZLLL);
        }
    }

    @Override // X.InterfaceC1791130wbM
    public final void fd(InterfaceC1790950wb4 component) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(component, "component");
        try {
            PzContextManager.LIZ(component);
            C1790700waf c1790700waf = ((PzComponent) component).LIZLLL;
            if (c1790700waf == null || (str = c1790700waf.LIZ) == null) {
                str = "";
            }
            LJIILIIL(component, "added", str);
            if (c1790700waf != null) {
                c1790700waf.LIZ = "added";
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.pze", "atcon5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, this.LIZLLL);
        }
    }

    @Override // X.InterfaceC1791130wbM
    public final PzComponent hd(C1790680wad config) {
        PzComponent pzComponent;
        Intrinsics.checkNotNullParameter(config, "config");
        C1790900waz c1790900waz = this.LIZJ;
        if (c1790900waz != null && c1790900waz.LIZIZ) {
            synchronized (PzComponent.LJI) {
                pzComponent = PzComponent.LJII;
                if (pzComponent != null) {
                    PzComponent.LJII = pzComponent.LJFF;
                    pzComponent.LJFF = null;
                    pzComponent.LJ = 0;
                    PzComponent.LJIIIIZZ--;
                } else {
                    pzComponent = new PzComponent(null, null, null, 15);
                }
            }
            pzComponent.LIZ = new WeakReference<>(this);
            pzComponent.LIZIZ = config;
            pzComponent.LIZLLL = new C1790700waf(0);
            return pzComponent;
        }
        return new PzComponent(new WeakReference(this), config, new C1790700waf(0), 4);
    }

    public final C1791600wc7 LJIILJJIL(InterfaceC1790950wb4 interfaceC1790950wb4) {
        Intrinsics.checkNotNull(interfaceC1790950wb4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pizza_impl.component.PzComponent");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(this.LIZIZ);
            C1790760wal c1790760walLJIILL = LJIILL(interfaceC1790950wb4);
            C1791600wc7 c1791600wc7 = c1790760walLJIILL.LIZ;
            new ALambdaS309S0300000_35(pzDomainLIZIZ, c1791600wc7, interfaceC1790950wb4, 25);
            C1790680wad c1790680wad = ((PzComponent) interfaceC1790950wb4).LIZIZ;
            if ((c1790680wad != null && c1790680wad.LJ) || !c1791600wc7.LJ()) {
                return new C1791600wc7(c1791600wc7.LIZ, c1791600wc7.LIZIZ);
            }
            C1790740waj c1790740wajLJIILLIIL = LJIILLIIL((PzComponent) interfaceC1790950wb4, jElapsedRealtime);
            C1791600wc7 c1791600wc72 = c1790740wajLJIILLIIL.LIZ;
            new ALambdaS309S0300000_35(pzDomainLIZIZ, c1791600wc72, interfaceC1790950wb4, 26);
            PzMobHelper.LIZ((PzComponent) interfaceC1790950wb4, pzDomainLIZIZ, c1790760walLJIILL.LIZIZ, c1790740wajLJIILLIIL.LIZIZ);
            C1790700waf c1790700waf = ((PzComponent) interfaceC1790950wb4).LIZLLL;
            if (c1790700waf != null) {
                c1790700waf.LIZIZ = c1791600wc72.LJ();
                return c1791600wc72;
            }
            return c1791600wc72;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.pze", "rea1vercom2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, "PzEngine-Verify");
            }
            return new C1791600wc7(-2, "pizza engine happens exception");
        }
    }

    @Override // X.InterfaceC1791130wbM
    public final boolean M7(final InterfaceC1790950wb4 component) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(component, "component");
        PzComponent pzComponent = (PzComponent) component;
        C1790730wai c1790730waiLJIIJ = LJIIJ(pzComponent, "consume");
        final C1790700waf c1790700waf = pzComponent.LIZLLL;
        C1790580waT c1790580waT = C1790580waT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(this.LIZIZ);
        sb.append(", component:");
        sb.append(pzComponent.id());
        sb.append(", check result:");
        sb.append(c1790730waiLJIIJ);
        AbstractC1790550waQ.LIZLLL("Consume", StringBuilderCache.release(sb));
        new ALambdaS309S0300000_35(this, c1790730waiLJIIJ, component, 22);
        int i = c1790730waiLJIIJ.LIZ;
        if (c1790700waf == null || (str = c1790700waf.LIZ) == null) {
            str = "none";
        }
        PzMobHelper.LJFF(i, pzComponent, "consume", str);
        if (c1790730waiLJIIJ.LIZ != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Pizza#onConsume component state check failed. component id:");
            sb2.append(pzComponent.id());
            sb2.append(", reason: ");
            sb2.append(c1790730waiLJIIJ.LIZIZ);
            sb2.append('.');
            c1790580waT.LJI("Consume", StringBuilderCache.release(sb2));
            ((Boolean) PzStateCheckCrashEnable.LIZ.getValue()).booleanValue();
            return false;
        }
        pzComponent.LJ = 1;
        if (c1790700waf == null || (str2 = c1790700waf.LIZ) == null) {
            str2 = "";
        }
        LJIILIIL(component, "consume", str2);
        if (c1790700waf != null) {
            c1790700waf.LIZ = "consume";
            c1790700waf.LJI = true;
        }
        C1790680wad c1790680wad = pzComponent.LIZIZ;
        if (c1790680wad != null && c1790680wad.LIZJ) {
            if (LJIIL(pzComponent)) {
                pzComponent.LJ = 0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("domain:");
                sb3.append(this.LIZIZ);
                sb3.append(", component:");
                sb3.append(pzComponent.id());
                sb3.append(", noRecordWhenEmptyDbStrategy");
                AbstractC1790550waQ.LIZLLL("Consume", StringBuilderCache.release(sb3));
                return true;
            }
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            final PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(this.LIZIZ);
            pzDomainLIZIZ.LIZLLL().submit(new Runnable() { // from class: X.0waN
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r11 = this;
                        java.lang.String r7 = ", component:"
                        java.lang.String r6 = "Consume"
                        java.lang.String r8 = "domain:"
                        X.0waf r9 = r1
                        com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine r4 = r3
                        X.0wb4 r3 = r4
                        com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain r2 = r2
                        r5 = 0
                        if (r9 == 0) goto L2c
                        long r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
                        X.0wZW r2 = r2.LIZJ()     // Catch: java.lang.Throwable -> L5d
                        r2.LIZIZ(r0)     // Catch: java.lang.Throwable -> L5d
                        long r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L5d
                        if (r0 == 0) goto L2c
                        long r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
                        r9 = 0
                        int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                        if (r2 < 0) goto L2c
                        r2 = 1
                        goto L2d
                    L2c:
                        r2 = 0
                    L2d:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d
                        r1.<init>(r8)     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L5d
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        r1.append(r7)     // Catch: java.lang.Throwable -> L5d
                        com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r3 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r3     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = r3.id()     // Catch: java.lang.Throwable -> L5d
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = " record db result:"
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        r1.append(r2)     // Catch: java.lang.Throwable -> L5d
                        r0 = 46
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L5d
                        X.AbstractC1790550waQ.LIZLLL(r6, r0)     // Catch: java.lang.Throwable -> L5d
                        kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5d
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L5d
                        goto L70
                    L5d:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.piz.eng.PzEngine$onConsume$2"
                        java.lang.String r2 = "ru"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L70:
                        com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine r0 = r3
                        X.0wb4 r4 = r4
                        java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                        if (r3 == 0) goto L9e
                        X.0waR r2 = X.C1790560waR.LIZ
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        r1.<init>(r8)
                        java.lang.String r0 = r0.LIZIZ
                        r1.append(r0)
                        r1.append(r7)
                        com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r4 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r4
                        java.lang.String r0 = r4.id()
                        r1.append(r0)
                        java.lang.String r0 = " record db exception."
                        r1.append(r0)
                        java.lang.String r0 = r1.toString()
                        r2.LIZIZ(r6, r0, r3)
                    L9e:
                        X.0wb4 r0 = r4
                        com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r0 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r0
                        r0.LJ = r5
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1790520waN.run():void");
                }
            });
            return true;
        }
        pzComponent.LJ = 0;
        return true;
    }

    @Override // X.InterfaceC1791130wbM
    public final boolean ka(final InterfaceC1790950wb4 component) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(component, "component");
        PzComponent pzComponent = (PzComponent) component;
        C1790730wai c1790730waiLJIIJ = LJIIJ(pzComponent, "show");
        final C1790700waf c1790700waf = pzComponent.LIZLLL;
        C1790580waT c1790580waT = C1790580waT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(this.LIZIZ);
        sb.append(", component:");
        sb.append(pzComponent.id());
        sb.append(", check result:");
        sb.append(c1790730waiLJIIJ);
        AbstractC1790550waQ.LIZLLL("Show", StringBuilderCache.release(sb));
        new ALambdaS309S0300000_35(this, c1790730waiLJIIJ, component, 24);
        int i = c1790730waiLJIIJ.LIZ;
        if (c1790700waf == null || (str = c1790700waf.LIZ) == null) {
            str = "none";
        }
        PzMobHelper.LJFF(i, pzComponent, "show", str);
        if (c1790730waiLJIIJ.LIZ != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Pizza#onShow component state check failed. component id:");
            sb2.append(pzComponent.id());
            sb2.append(", reason: ");
            sb2.append(c1790730waiLJIIJ.LIZIZ);
            sb2.append('.');
            c1790580waT.LJI("Show", StringBuilderCache.release(sb2));
            ((Boolean) PzStateCheckCrashEnable.LIZ.getValue()).booleanValue();
            return false;
        }
        pzComponent.LJ = 1;
        if (c1790700waf == null || (str2 = c1790700waf.LIZ) == null) {
            str2 = "";
        }
        LJIILIIL(component, "show", str2);
        if (c1790700waf != null) {
            c1790700waf.LIZ = "show";
            c1790700waf.LIZLLL = SystemClock.elapsedRealtime();
        }
        C1790680wad c1790680wad = pzComponent.LIZIZ;
        if (c1790680wad != null && c1790680wad.LIZJ) {
            if (LJIIL(pzComponent)) {
                pzComponent.LJ = 0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("domain:");
                sb3.append(this.LIZIZ);
                sb3.append(", component:");
                sb3.append(pzComponent.id());
                sb3.append(", noRecordWhenEmptyDbStrategy");
                AbstractC1790550waQ.LIZLLL("Show", StringBuilderCache.release(sb3));
                return true;
            }
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            final PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(this.LIZIZ);
            pzDomainLIZIZ.LIZLLL().submit(new Runnable() { // from class: X.0waM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    String strLJFF;
                    List<String> listEmptyList;
                    boolean z;
                    PzDomain pzDomain = pzDomainLIZIZ;
                    InterfaceC1790950wb4 interfaceC1790950wb4 = component;
                    C1790700waf c1790700waf2 = c1790700waf;
                    PzEngine pzEngine = this;
                    try {
                        C1789990wZW c1789990wZWLIZJ = pzDomain.LIZJ();
                        String strId = ((PzComponent) interfaceC1790950wb4).id();
                        C1790490waK c1790490waK = ((PzComponent) interfaceC1790950wb4).LIZJ;
                        if (c1790490waK == null || (strLJFF = c1790490waK.LJFF()) == null) {
                            strLJFF = "";
                        }
                        List<String> listLJII = ((PzComponent) interfaceC1790950wb4).LJII();
                        if (listLJII == null) {
                            listLJII = CollectionsKt__CollectionsKt.emptyList();
                        }
                        C1790490waK c1790490waK2 = ((PzComponent) interfaceC1790950wb4).LIZJ;
                        if (c1790490waK2 == null || (listEmptyList = c1790490waK2.LJ()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        long jLJII = c1789990wZWLIZJ.LJII(strId, strLJFF, listLJII, listEmptyList);
                        if (jLJII >= 0) {
                            z = true;
                            if (c1790700waf2 != null) {
                                c1790700waf2.LIZJ = jLJII;
                            }
                        } else {
                            z = false;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("domain:");
                        sb4.append(pzEngine.LIZIZ);
                        sb4.append(", component:");
                        sb4.append(((PzComponent) interfaceC1790950wb4).id());
                        sb4.append(" record db result:");
                        sb4.append(z);
                        sb4.append(". journalId:");
                        sb4.append(jLJII);
                        AbstractC1790550waQ.LIZLLL("Show", StringBuilderCache.release(sb4));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.PzEngine$onShow$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    PzEngine pzEngine2 = this;
                    InterfaceC1790950wb4 interfaceC1790950wb42 = component;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1790560waR.LIZ.LIZIZ("Show", "domain:" + pzEngine2.LIZIZ + ", component:" + ((PzComponent) interfaceC1790950wb42).id() + " record db exception.", thM1869exceptionOrNullimpl);
                    }
                    ((PzComponent) component).LJ = 0;
                }
            });
            return true;
        }
        pzComponent.LJ = 0;
        return true;
    }

    @Override // X.InterfaceC1791130wbM
    public final boolean z9(final InterfaceC1790950wb4 component) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(component, "component");
        PzComponent pzComponent = (PzComponent) component;
        C1790730wai c1790730waiLJIIJ = LJIIJ(pzComponent, "hide");
        final C1790700waf c1790700waf = pzComponent.LIZLLL;
        C1790580waT c1790580waT = C1790580waT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(this.LIZIZ);
        sb.append(", component:");
        sb.append(pzComponent.id());
        sb.append(", check result:");
        sb.append(c1790730waiLJIIJ);
        AbstractC1790550waQ.LIZLLL("Hide", StringBuilderCache.release(sb));
        int i = c1790730waiLJIIJ.LIZ;
        if (c1790700waf == null || (str = c1790700waf.LIZ) == null) {
            str = "none";
        }
        PzMobHelper.LJFF(i, pzComponent, "hide", str);
        new ALambdaS309S0300000_35(this, c1790730waiLJIIJ, component, 23);
        if (c1790730waiLJIIJ.LIZ != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Pizza#onHide component state check failed. component id:");
            sb2.append(pzComponent.id());
            sb2.append(", reason: ");
            sb2.append(c1790730waiLJIIJ.LIZIZ);
            sb2.append('.');
            c1790580waT.LJI("Hide", StringBuilderCache.release(sb2));
            ((Boolean) PzStateCheckCrashEnable.LIZ.getValue()).booleanValue();
            return false;
        }
        pzComponent.LJ = 1;
        if (c1790700waf == null || (str2 = c1790700waf.LIZ) == null) {
            str2 = "";
        }
        LJIILIIL(component, "hide", str2);
        if (c1790700waf != null) {
            c1790700waf.LIZ = "hide";
        }
        C1790680wad c1790680wad = pzComponent.LIZIZ;
        if (c1790680wad != null && c1790680wad.LIZJ) {
            if (LJIIL(pzComponent)) {
                pzComponent.LJ = 0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("domain:");
                sb3.append(this.LIZIZ);
                sb3.append(", component:");
                sb3.append(pzComponent.id());
                sb3.append(", noRecordWhenEmptyDbStrategy");
                AbstractC1790550waQ.LIZLLL("Hide", StringBuilderCache.release(sb3));
                return true;
            }
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            final PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(this.LIZIZ);
            pzDomainLIZIZ.LIZLLL().submit(new Runnable() { // from class: X.0waO
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r11 = this;
                        java.lang.String r7 = ", component:"
                        java.lang.String r6 = "Hide"
                        java.lang.String r8 = "domain:"
                        X.0waf r9 = r1
                        com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine r4 = r3
                        X.0wb4 r3 = r4
                        com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain r2 = r2
                        r5 = 0
                        if (r9 == 0) goto L2c
                        long r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
                        X.0wZW r2 = r2.LIZJ()     // Catch: java.lang.Throwable -> L5d
                        r2.LJI(r0)     // Catch: java.lang.Throwable -> L5d
                        long r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L5d
                        if (r0 == 0) goto L2c
                        long r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
                        r9 = 0
                        int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
                        if (r2 < 0) goto L2c
                        r2 = 1
                        goto L2d
                    L2c:
                        r2 = 0
                    L2d:
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5d
                        r1.<init>(r8)     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L5d
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        r1.append(r7)     // Catch: java.lang.Throwable -> L5d
                        com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r3 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r3     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = r3.id()     // Catch: java.lang.Throwable -> L5d
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = " record db result:"
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        r1.append(r2)     // Catch: java.lang.Throwable -> L5d
                        r0 = 46
                        r1.append(r0)     // Catch: java.lang.Throwable -> L5d
                        java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L5d
                        X.AbstractC1790550waQ.LIZLLL(r6, r0)     // Catch: java.lang.Throwable -> L5d
                        kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5d
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L5d
                        goto L70
                    L5d:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.piz.eng.PzEngine$onHide$2"
                        java.lang.String r2 = "ru"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L70:
                        com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine r0 = r3
                        X.0wb4 r4 = r4
                        java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                        if (r3 == 0) goto L9e
                        X.0waR r2 = X.C1790560waR.LIZ
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder
                        r1.<init>(r8)
                        java.lang.String r0 = r0.LIZIZ
                        r1.append(r0)
                        r1.append(r7)
                        com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r4 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r4
                        java.lang.String r0 = r4.id()
                        r1.append(r0)
                        java.lang.String r0 = " record db exception."
                        r1.append(r0)
                        java.lang.String r0 = r1.toString()
                        r2.LIZIZ(r6, r0, r3)
                    L9e:
                        X.0wb4 r0 = r4
                        com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r0 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r0
                        r0.LJ = r5
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1790530waO.run():void");
                }
            });
            return true;
        }
        pzComponent.LJ = 0;
        return true;
    }

    @Override // X.InterfaceC1791130wbM
    public final C1790770wam LIZ(List<? extends InterfaceC1790950wb4> mComponents) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(mComponents, "mComponents");
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("m2n start, m size:");
        ArrayList arrayList = (ArrayList) mComponents;
        sb.append(arrayList.size());
        AbstractC1790550waQ.LIZLLL(str, StringBuilderCache.release(sb));
        if (arrayList.isEmpty()) {
            new ALambdaS560S0200000_35(this, (PzEngine) mComponents, (List<? extends InterfaceC1790950wb4>) 56);
            AbstractC1790550waQ.LIZLLL(this.LIZLLL, "m2n end, n size:0");
            return new C1790770wam(mComponents, CollectionsKt__CollectionsKt.emptyList());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(mComponents);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) it.next();
            if (!interfaceC1790950wb4.valid()) {
                arrayList4.add(new C1790750wak(1, interfaceC1790950wb4, ""));
            } else {
                Intrinsics.checkNotNull(interfaceC1790950wb4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pizza_impl.component.PzComponent");
                PzComponent pzComponent = (PzComponent) interfaceC1790950wb4;
                C1790490waK c1790490waK = pzComponent.LIZJ;
                if (c1790490waK != null) {
                    for (C1790480waJ c1790480waJ : this.LJI.LIZLLL(c1790490waK.LIZLLL())) {
                        String strLIZJ = c1790480waJ.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        RenamedArrayMap<String, Class<? extends InterfaceC1790810waq>> renamedArrayMap = C1790360wa7.LIZ;
                        String strLJ = c1790480waJ.LJ();
                        if (strLJ == null) {
                            strLJ = "";
                        }
                        boolean z = C1790360wa7.LIZIZ(strLIZJ, strLJ) instanceof InterfaceC1790800wap;
                        boolean zLJIIJJI = LJIIJJI(c1790480waJ, pzComponent, c1790490waK);
                        if (z && zLJIIJJI) {
                            if (linkedHashMap.get(strLIZJ) == null) {
                                linkedHashMap.put(strLIZJ, new ArrayList());
                            }
                            List list = (List) linkedHashMap.get(strLIZJ);
                            if (list != null) {
                                list.add(interfaceC1790950wb4);
                            }
                            linkedHashSet.add(c1790480waJ);
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == arrayList4.size()) {
            new ALambdaS309S0300000_35(this, (PzEngine) mComponents, (List<? extends InterfaceC1790950wb4>) arrayList2, (List<InterfaceC1790950wb4>) 21);
            String str2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("m2n end, n size:");
            sb2.append(arrayList2.size());
            AbstractC1790550waQ.LIZLLL(str2, StringBuilderCache.release(sb2));
            return new C1790770wam(CollectionsKt__CollectionsKt.emptyList(), arrayList4);
        }
        if (!arrayList4.isEmpty()) {
            arrayList3.addAll(arrayList4);
        }
        if (linkedHashSet.isEmpty()) {
            return new C1790770wam(arrayList2, arrayList3);
        }
        for (C1790480waJ c1790480waJ2 : CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(linkedHashSet), new AComparatorS64S0000000_10(17))) {
            String strLIZJ2 = c1790480waJ2.LIZJ();
            if (strLIZJ2 == null) {
                strLIZJ2 = "";
            }
            List<? extends InterfaceC1790950wb4> arrayList5 = (List) linkedHashMap.get(strLIZJ2);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList<>();
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList5, (Function1) new ALambdaS919S0100000_35(arrayList3, (List<String>) 149));
            RenamedArrayMap<String, Class<? extends InterfaceC1790810waq>> renamedArrayMap2 = C1790360wa7.LIZ;
            String strLJ2 = c1790480waJ2.LJ();
            if (strLJ2 == null) {
                strLJ2 = "";
            }
            InterfaceC1790810waq interfaceC1790810waqLIZIZ = C1790360wa7.LIZIZ(strLIZJ2, strLJ2);
            Intrinsics.checkNotNull(interfaceC1790810waqLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.pizza_api.strategy.PzM2NStrategyProtocol");
            InterfaceC1790800wap interfaceC1790800wap = (InterfaceC1790800wap) interfaceC1790810waqLIZIZ;
            interfaceC1790800wap.LIZJ(c1790480waJ2);
            arrayList3.addAll(interfaceC1790800wap.LIZ(arrayList5));
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList2.remove(((C1790750wak) it2.next()).LIZ);
        }
        String str3 = this.LIZLLL;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("m2n end, n size:");
        sb3.append(arrayList2.size());
        AbstractC1790550waQ.LIZLLL(str3, StringBuilderCache.release(sb3));
        new ALambdaS154S0400000_35(this, (PzEngine) mComponents, (List<? extends InterfaceC1790950wb4>) arrayList2, (List<InterfaceC1790950wb4>) arrayList3, (List<C1790750wak>) 9);
        return new C1790770wam(arrayList2, arrayList3);
    }

    public final C1790760wal LJIILL(InterfaceC1790950wb4 interfaceC1790950wb4) {
        C1791600wc7 c1791600wc7;
        List<String> list;
        List<String> listLIZJ;
        List<String> listLIZJ2;
        C1790680wad c1790680wad;
        String str;
        Boolean boolValueOf;
        Intrinsics.checkNotNull(interfaceC1790950wb4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pizza_impl.component.PzComponent");
        PzComponent pzComponent = (PzComponent) interfaceC1790950wb4;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
        int i = 0;
        if (!PzDomainsManager.LIZ(this.LIZIZ)) {
            C1790700waf c1790700waf = pzComponent.LIZLLL;
            if (c1790700waf != null) {
                c1790700waf.LIZIZ = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("domain:");
            sb.append(this.LIZIZ);
            sb.append(" didn't register");
            c1791600wc7 = new C1791600wc7(999, StringBuilderCache.release(sb));
        } else {
            C1790490waK c1790490waKLIZ = this.LJI.LIZ(pzComponent.id());
            if (c1790490waKLIZ == null) {
                C1790700waf c1790700waf2 = pzComponent.LIZLLL;
                if (c1790700waf2 != null) {
                    c1790700waf2.LIZIZ = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("domain:");
                sb2.append(this.LIZIZ);
                sb2.append(", component:");
                sb2.append(pzComponent.id());
                sb2.append(" didn't register");
                c1791600wc7 = new C1791600wc7(1, StringBuilderCache.release(sb2));
            } else if (((Boolean) PizzaAddVerifyComponentTypeAB.LIZ.getValue()).booleanValue() && (c1790680wad = pzComponent.LIZIZ) != null && (str = c1790680wad.LJIIIZ) != null && !Intrinsics.areEqual(str, c1790490waKLIZ.LJFF())) {
                C1790700waf c1790700waf3 = pzComponent.LIZLLL;
                if (c1790700waf3 != null) {
                    c1790700waf3.LIZIZ = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("component:");
                sb3.append(pzComponent.id());
                sb3.append(" type:");
                sb3.append(str);
                sb3.append(" didn't match config model type:");
                sb3.append(c1790490waKLIZ.LJFF());
                c1791600wc7 = new C1791600wc7(5, StringBuilderCache.release(sb3));
            } else {
                pzComponent.LIZJ = c1790490waKLIZ;
                C1790680wad c1790680wad2 = pzComponent.LIZIZ;
                if (c1790680wad2 == null || (list = c1790680wad2.LIZIZ) == null || list.isEmpty() || (listLIZJ = c1790490waKLIZ.LIZJ()) == null || listLIZJ.isEmpty() || (list != null && !list.isEmpty() && (listLIZJ2 = c1790490waKLIZ.LIZJ()) != null && listLIZJ2.containsAll(list))) {
                    C1790700waf c1790700waf4 = pzComponent.LIZLLL;
                    if (c1790700waf4 != null) {
                        c1790700waf4.LIZIZ = true;
                    }
                    c1791600wc7 = new C1791600wc7(0, "component registry verify success");
                } else {
                    C1790700waf c1790700waf5 = pzComponent.LIZLLL;
                    if (c1790700waf5 != null) {
                        c1790700waf5.LIZIZ = false;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("request locs:");
                    sb4.append(list);
                    sb4.append(" didn't register. Authorized locs:");
                    sb4.append(c1790490waKLIZ.LIZJ());
                    c1791600wc7 = new C1791600wc7(2, StringBuilderCache.release(sb4));
                }
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (!c1791600wc7.LJ()) {
            C1790580waT c1790580waT = C1790580waT.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("registry verify, result:");
            sb5.append(c1791600wc7.LJ());
            sb5.append(", reason:");
            sb5.append(c1791600wc7.LIZIZ);
            sb5.append(". domain:");
            sb5.append(this.LIZIZ);
            sb5.append(" component:");
            sb5.append(pzComponent.id());
            sb5.append(" isOnlyVerifyRegister:");
            C1790680wad c1790680wad3 = pzComponent.LIZIZ;
            if (c1790680wad3 != null) {
                boolValueOf = Boolean.valueOf(c1790680wad3.LJ);
            } else {
                boolValueOf = null;
            }
            sb5.append(boolValueOf);
            sb5.append(". costTime:");
            sb5.append(jElapsedRealtime2);
            c1790580waT.LIZJ("Verify", StringBuilderCache.release(sb5));
        }
        C1790680wad c1790680wad4 = pzComponent.LIZIZ;
        if (c1790680wad4 != null && c1790680wad4.LJ) {
            i = 1;
        }
        C968690bCq c968690bCq = new C968690bCq(c1791600wc7.LIZ, i, jElapsedRealtime2, c1791600wc7.LIZIZ);
        String domainName = this.LIZIZ;
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        if (!Intrinsics.areEqual(((Map) PzDomainsManager.LIZJ.getValue()).get(domainName), Boolean.FALSE)) {
            PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(this.LIZIZ);
            if (!c1791600wc7.LJ() || i != 0) {
                PzMobHelper.LIZ(pzComponent, pzDomainLIZIZ, c968690bCq, null);
            }
        }
        return new C1790760wal(c1791600wc7, c968690bCq);
    }

    @Override // X.InterfaceC1791130wbM
    public final void LIZLLL(final InterfaceC1790950wb4 component, final Function1<? super C1791600wc7, Unit> callback) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((PzComponent) component).LJ = 1;
        ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
        PzDomainsManager.LIZIZ(this.LIZIZ).LIZLLL().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine$verifyComponent$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PzMobHelper.LJ((PzComponent) component, jElapsedRealtime, "async");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(callback, this.LJIILJJIL(component), component, null), 2, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine$verifyComponent$1$1", f = "PzEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine$verifyComponent$1$1, reason: invalid class name */
            /* loaded from: classes45.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ Function1<C1791600wc7, Unit> $callback;
                public final /* synthetic */ InterfaceC1790950wb4 $component;
                public final /* synthetic */ C1791600wc7 $verifyResult;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass1(Function1<? super C1791600wc7, Unit> function1, C1791600wc7 c1791600wc7, InterfaceC1790950wb4 interfaceC1790950wb4, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$callback = function1;
                    this.$verifyResult = c1791600wc7;
                    this.$component = interfaceC1790950wb4;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.$callback, this.$verifyResult, this.$component, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.$callback.invoke(this.$verifyResult);
                        ((PzComponent) this.$component).LJ = 0;
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        });
    }

    public PzEngine(String domainName, C1790900waz c1790900waz) {
        boolean z;
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        this.LIZIZ = domainName;
        this.LIZJ = c1790900waz;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzEngine-");
        sb.append(domainName);
        this.LIZLLL = StringBuilderCache.release(sb);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS323S0000000_25.get$arr$(390));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(812));
        PzDomain pzDomainLIZIZ = PzDomainsManager.LIZIZ(domainName);
        if (c1790900waz != null) {
            z = c1790900waz.LIZ;
        } else {
            z = false;
        }
        this.LJI = new C1790340wa5(pzDomainLIZIZ, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1790730wai LJIIJ(com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine.LJIIJ(com.ss.android.ugc.aweme.pizza_impl.component.PzComponent, java.lang.String):X.0wai");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x062c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1790740waj LJIILLIIL(com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r29, long r30) throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 1625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine.LJIILLIIL(com.ss.android.ugc.aweme.pizza_impl.component.PzComponent, long):X.0waj");
    }

    public static boolean LJIIJJI(C1790480waJ c1790480waJ, PzComponent pzComponent, C1790490waK c1790490waK) {
        List<C1790020wZZ> listLIZLLL = c1790480waJ.LIZLLL();
        boolean z = false;
        if (listLIZLLL != null && (!(listLIZLLL instanceof Collection) || !listLIZLLL.isEmpty())) {
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                if (C1790360wa7.LIZ(pzComponent, c1790490waK, (C1790020wZZ) it.next())) {
                    List<C1790020wZZ> listLIZIZ = c1790480waJ.LIZIZ();
                    if (listLIZIZ != null && (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty())) {
                        Iterator<T> it2 = listLIZIZ.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (C1790360wa7.LIZ(pzComponent, c1790490waK, (C1790020wZZ) it2.next())) {
                                z = true;
                                break;
                            }
                        }
                    }
                    return !z;
                }
            }
        }
        return false;
    }

    public final void LJIILIIL(InterfaceC1790950wb4 interfaceC1790950wb4, String str, String str2) {
        Object objCreateFailure;
        try {
            Iterator it = ((CopyOnWriteArrayList) this.LJ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1790820war) it.next()).LIZ(interfaceC1790950wb4, str, str2);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.eng.pze", "nocom2lifcycha", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, this.LIZLLL);
        }
    }
}
