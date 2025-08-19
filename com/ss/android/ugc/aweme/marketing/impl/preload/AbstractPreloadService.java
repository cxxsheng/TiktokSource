package com.ss.android.ugc.aweme.marketing.impl.preload;

import X.C1111820evh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.marketing.api.IMarketingPreloadService;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class AbstractPreloadService {
    public final MarketingPreloadServiceImpl LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public Function1<? super String, Unit> LJI;

    public abstract void LIZIZ(String str, Function1<? super Boolean, Unit> function1);

    public abstract void LIZJ(String str, ConcurrentHashMap concurrentHashMap);

    public final ConcurrentHashMap<String, C1111820evh> LIZ() {
        return (ConcurrentHashMap) this.LIZJ.getValue();
    }

    public final void LJ() {
        for (Map.Entry<String, C1111820evh> entry : LIZ().entrySet()) {
            LIZIZ(entry.getKey(), new ALambdaS498S0200000_25(this, (AbstractPreloadService) entry, (Map.Entry<String, C1111820evh>) 39));
        }
    }

    public AbstractPreloadService() {
        IMarketingPreloadService iMarketingPreloadServiceLIZIZ;
        MarketingPreloadServiceImpl marketingPreloadServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarketingPreloadService.class, false);
        if (serviceFromMap != null) {
            iMarketingPreloadServiceLIZIZ = (IMarketingPreloadService) serviceFromMap;
        } else {
            iMarketingPreloadServiceLIZIZ = MarketingPreloadServiceImpl.LIZIZ();
        }
        if (iMarketingPreloadServiceLIZIZ instanceof MarketingPreloadServiceImpl) {
            marketingPreloadServiceImpl = (MarketingPreloadServiceImpl) iMarketingPreloadServiceLIZIZ;
        } else {
            marketingPreloadServiceImpl = null;
        }
        this.LIZ = marketingPreloadServiceImpl;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(361));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 234));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((AbstractPreloadService$eventSubscriber$2) new Function0<ConcurrentHashMap<String, Function1<? super String, ? extends Unit>>>() { // from class: com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService$eventSubscriber$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, Function1<? super String, ? extends Unit>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 236));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 235));
    }

    public final void LIZLLL(String enterFrom, ConcurrentHashMap map) {
        Unit unit;
        MarketingPreloadServiceImpl marketingPreloadServiceImpl;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        try {
            map.remove(enterFrom);
            Function1<? super String, Unit> function1 = (Function1) ((ConcurrentHashMap) this.LIZLLL.getValue()).get(enterFrom);
            if (function1 != null && (marketingPreloadServiceImpl = this.LIZ) != null) {
                marketingPreloadServiceImpl.LIZLLL(function1);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.pre1.abs83", "rem", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
