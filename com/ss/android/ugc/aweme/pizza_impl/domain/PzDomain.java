package com.ss.android.ugc.aweme.pizza_impl.domain;

import X.C0UMM;
import X.C1789990wZW;
import X.C1790310wa2;
import X.C1790350wa6;
import X.C1790570waS;
import X.C1790900waz;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.ss.android.ugc.aweme.pizza_impl.mob.PzSLOMonitor;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes30.dex */
public final class PzDomain {
    public final String LIZ;
    public volatile C1790350wa6 LIZIZ;
    public final List<WeakReference<PzEngine>> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final C1789990wZW LIZJ() {
        return (C1789990wZW) this.LIZLLL.getValue();
    }

    public final ExecutorService LIZLLL() {
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public final Object LIZ(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PzDomain$clearDbExpiredData$2(this, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public PzDomain(String domainName) {
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        this.LIZ = domainName;
        this.LIZJ = new ArrayList();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 285));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS309S0000000_12.get$arr$(361));
    }

    public final PzEngine LIZIZ(C1790900waz c1790900waz) {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference != null && reference.get() == null) {
                it.remove();
            }
        }
        PzEngine pzEngine = new PzEngine(this.LIZ, c1790900waz);
        ((ArrayList) this.LIZJ).add(new WeakReference(pzEngine));
        return pzEngine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, X.0wa6] */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, X.0wa6] */
    public final C1790350wa6 LJ(C0UMM from) {
        C1790350wa6 c1790350wa6;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LIZIZ == null) {
            ConcurrentHashMap<String, PzDomain> concurrentHashMap = PzDomainsManager.LIZ;
            Integer numValueOf = null;
            if (!PzDomainsManager.LIZ(this.LIZ)) {
                return null;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ConcurrentHashMap<String, C1790350wa6> concurrentHashMap2 = PzConfigDataManager.LIZ;
            ?? LIZJ = PzConfigDataManager.LIZJ(this.LIZ, from);
            objectRef.element = LIZJ;
            if (LIZJ == 0) {
                String domain = this.LIZ;
                Intrinsics.checkNotNullParameter(domain, "domain");
                C1790310wa2 c1790310wa2 = (C1790310wa2) ((LinkedHashMap) PzDomainsManager.LIZIZ).get(domain);
                if (c1790310wa2 != null) {
                    ?? c1790350wa62 = new C1790350wa6(this.LIZ, c1790310wa2.LIZ, c1790310wa2.LIZIZ, 1000, 1296000L, "", 0);
                    c1790350wa62.LJIIIZ = 3;
                    objectRef.element = c1790350wa62;
                }
                PzSLOMonitor.LIZLLL(1, this.LIZ);
            } else {
                PzSLOMonitor.LIZLLL(0, this.LIZ);
            }
            if (this.LIZIZ == null) {
                T t2 = objectRef.element;
                if (t2 != 0) {
                    Intrinsics.checkNotNull(t2);
                    c1790350wa6 = (C1790350wa6) t2;
                } else {
                    PzSLOMonitor.LIZLLL(2, this.LIZ);
                    c1790350wa6 = new C1790350wa6(this.LIZ, null, null, 1000, 1296000L, "", 0);
                    c1790350wa6.LJIIIZ = 4;
                }
                this.LIZIZ = c1790350wa6;
                C1790570waS c1790570waS = C1790570waS.LIZ;
                StringBuilder sb = new StringBuilder("domain:");
                sb.append(this.LIZ);
                sb.append(" initCacheDomainConfig, data hash:");
                C1790350wa6 c1790350wa63 = this.LIZIZ;
                if (c1790350wa63 != null) {
                    strLIZJ = c1790350wa63.LIZJ();
                } else {
                    strLIZJ = null;
                }
                sb.append(strLIZJ);
                sb.append(" source:");
                C1790350wa6 c1790350wa64 = this.LIZIZ;
                if (c1790350wa64 != null) {
                    numValueOf = Integer.valueOf(c1790350wa64.LJIIIZ);
                }
                sb.append(numValueOf);
                c1790570waS.LIZJ("Domain", sb.toString());
            }
            PzConfigDataManager.LJI(this.LIZ);
        }
        return this.LIZIZ;
    }
}
