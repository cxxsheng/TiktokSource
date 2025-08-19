package com.ss.android.ugc.aweme.pizza_impl;

import X.AbstractC1790550waQ;
import X.C1790310wa2;
import X.C1790350wa6;
import X.C1790360wa7;
import X.C1790370wa8;
import X.C1790390waA;
import X.C1790570waS;
import X.C1790580waT;
import X.C1790590waU;
import X.C1790900waz;
import X.C2319031FjG;
import X.InterfaceC1790810waq;
import X.InterfaceC1791130wbM;
import X.InterfaceC968640bCl;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomainsManager;
import com.ss.android.ugc.aweme.pizza_impl.keva.PzComponentKevaHelper;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaConfigMigrateToKevaAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaDBJournalCacheConfigAB;
import com.ss.android.ugc.aweme.pizza_impl.setting.PzFrameDisable;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pizza_api.IPizzaService;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class PizzaServiceImpl implements IPizzaService {
    public static volatile PizzaServiceImpl LJ;
    public boolean LIZ;
    public final Map<String, Boolean> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public static PizzaServiceImpl LJIIJJI() {
        if (LJ == null) {
            synchronized (PizzaServiceImpl.class) {
                if (LJ == null) {
                    LJ = new PizzaServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LIZJ() {
        if (PizzaConfigMigrateToKevaAB.LIZ()) {
            PzComponentKevaHelper pzComponentKevaHelper = PzComponentKevaHelper.LIZ;
            PzComponentKevaHelper.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final boolean LIZIZ() {
        Lazy lazy = PzFrameDisable.LIZ;
        return !((Boolean) PzFrameDisable.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJII() {
        if (((Boolean) PizzaDBJournalCacheConfigAB.LIZJ.getValue()).booleanValue()) {
            PzDBCacheManager pzDBCacheManager = PzDBCacheManager.LIZ;
            PzDBCacheManager.LIZLLL("boot_finish");
        }
    }

    public PizzaServiceImpl() {
        new ConcurrentHashMap();
        this.LIZIZ = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 274));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 273));
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJ() {
        if (!LIZIZ()) {
            C1790590waU.LIZ.LJI("clearDbExpiredData", "pizza frame disable");
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PizzaServiceImpl$clearDbExpiredData$1(null), 2, null);
        }
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void initData() {
        Object objCreateFailure;
        C1790590waU c1790590waU = C1790590waU.LIZ;
        StringBuilder sb = new StringBuilder("pizza frame disable:");
        sb.append(!LIZIZ());
        c1790590waU.LIZJ("initData", sb.toString());
        try {
            if (!C2319031FjG.LIZLLL() && !ABManager.getInstance().getBooleanValue(true, "fetch_pizza_config_delay_opt", 31744, false)) {
                LJIIJ("cold_launch");
            }
            ActivityStack.addAppBackGroundListener((C1790370wa8) this.LIZLLL.getValue());
            AccountProxyService.get().addLoginOrLogoutListener((C1790390waA) this.LIZJ.getValue());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.piz2", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1790590waU.LIZ.LIZJ("initData", "exception:" + thM1869exceptionOrNullimpl);
            Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, "initData");
        }
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final boolean LJFF(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        ConcurrentHashMap<String, C1790350wa6> concurrentHashMap = PzConfigDataManager.LIZ;
        return !PzConfigDataManager.LIZLLL(domain);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJIIJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        PzConfigDataManager.LIZ(scene, false);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJI(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(domain);
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(obj, bool);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadConfigData:");
        sb.append(domain);
        sb.append(" has loaded:");
        sb.append(zAreEqual);
        AbstractC1790550waQ.LIZLLL("IPizzaService", StringBuilderCache.release(sb));
        if (zAreEqual) {
            return;
        }
        this.LIZIZ.put(domain, bool);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PizzaServiceImpl$preloadConfigData$1(domain, null), 2, null);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LIZLLL(String domain, InterfaceC968640bCl log) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(log, "log");
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJIIIIZZ(Class strategyClass, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(strategyClass, "strategyClass");
        RenamedArrayMap<String, Class<? extends InterfaceC1790810waq>> renamedArrayMap = C1790360wa7.LIZ;
        C1790360wa7.LIZ.put(type, strategyClass);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LIZ(PzDomainName domain, C1790310wa2 config) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(config, "config");
        C1790570waS c1790570waS = C1790570waS.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("domain:");
        sb.append(domain.getValue());
        c1790570waS.LIZJ("setDomainDefaultConfig", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
        String domain2 = domain.getValue();
        Intrinsics.checkNotNullParameter(domain2, "domain");
        PzDomainsManager.LIZIZ.put(domain2, config);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final InterfaceC1791130wbM LJIIIZ(final String domain, C1790900waz c1790900waz) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (!LIZIZ()) {
            C1790580waT.LIZ.LJI("createEngine", "domain:" + domain + " forbid engine");
            return new InterfaceC1791130wbM(domain) { // from class: X.0wac
                public final String LIZIZ;

                @Override // X.InterfaceC1791130wbM
                public final void LIZJ(List<? extends InterfaceC1790950wb4> components) {
                    Intrinsics.checkNotNullParameter(components, "components");
                }

                @Override // X.InterfaceC1791130wbM
                public final void LJFF(InterfaceC1790660wab listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.InterfaceC1791130wbM
                public final C1790490waK LJIIIIZZ(String componentId) {
                    Intrinsics.checkNotNullParameter(componentId, "componentId");
                    return null;
                }

                @Override // X.InterfaceC1791130wbM
                public final void LJIIIZ(InterfaceC1790820war observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                }

                @Override // X.InterfaceC1791130wbM
                public final boolean M7(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    return false;
                }

                @Override // X.InterfaceC1791130wbM
                public final void Q4(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                }

                @Override // X.InterfaceC1791130wbM
                public final void Zd(InterfaceC1790660wab listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                }

                @Override // X.InterfaceC1791130wbM
                public final void fd(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                }

                @Override // X.InterfaceC1791130wbM
                public final boolean ka(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    return false;
                }

                @Override // X.InterfaceC1791130wbM
                public final boolean z9(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    return false;
                }

                @Override // X.InterfaceC1791130wbM
                public final String getDomain() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1791130wbM
                public final boolean LIZIZ() {
                    C561620Ltd listener = C561620Ltd.LIZ;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(domain, "domainName");
                    this.LIZIZ = domain;
                }

                @Override // X.InterfaceC1791130wbM
                public final C1790770wam LIZ(List<? extends InterfaceC1790950wb4> mComponents) {
                    Intrinsics.checkNotNullParameter(mComponents, "mComponents");
                    return new C1790770wam(mComponents, CollectionsKt__CollectionsKt.emptyList());
                }

                @Override // X.InterfaceC1791130wbM
                public final C1791600wc7 LJ(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    return new C1791600wc7(-1, "pizza is degrade, engine reject verify.");
                }

                @Override // X.InterfaceC1791130wbM
                public final C1791600wc7 LJI(InterfaceC1790950wb4 component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    return new C1791600wc7(-1, "pizza is degrade, engine reject verify.");
                }

                @Override // X.InterfaceC1791130wbM
                public final List<C1790490waK> LJII(String componentType) {
                    Intrinsics.checkNotNullParameter(componentType, "componentType");
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.InterfaceC1791130wbM
                public final PzComponent hd(C1790680wad config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    return new PzComponent(new WeakReference(this), config, new C1790700waf(0), 4);
                }

                @Override // X.InterfaceC1791130wbM
                public final void LIZLLL(InterfaceC1790950wb4 component, Function1<? super C1791600wc7, Unit> callback) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    callback.invoke(new C1791600wc7(-1, "pizza is degrade, engine reject verify."));
                }
            };
        }
        try {
            return PzDomainsManager.LIZIZ(domain).LIZIZ(c1790900waz);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.piz2", "ceng", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1790580waT.LIZ.LIZ("createEngine", "failed:" + thM1869exceptionOrNullimpl);
                Ensure.ensureNotReachHereWithLogType("PizzaException", thM1869exceptionOrNullimpl, "createEngine");
                return null;
            }
            return null;
        }
    }
}
