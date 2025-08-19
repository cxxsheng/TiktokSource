package com.ss.android.ugc.aweme.marketing.impl.preload;

import X.C0UXZ;
import X.C1111820evh;
import X.C1111850evk;
import X.C304300zu;
import X.InterfaceC1111870evm;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.marketing.api.IMarketingPreloadService;
import com.ss.android.ugc.aweme.marketing.impl.preload.icon.IconPreloadService;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MarketingPreloadServiceImpl implements IMarketingPreloadService, InterfaceC1111870evm {
    public static volatile MarketingPreloadServiceImpl LJI;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(363));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(364));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 237));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(365));
    public final ConcurrentHashMap<String, ConcurrentHashSet<Function1<String, Unit>>> LJ = new ConcurrentHashMap<>();
    public final ConcurrentHashSet<Function1<String, Unit>> LJFF = new ConcurrentHashSet<>();

    public static MarketingPreloadServiceImpl LIZIZ() {
        if (LJI == null) {
            synchronized (MarketingPreloadServiceImpl.class) {
                if (LJI == null) {
                    LJI = new MarketingPreloadServiceImpl();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingPreloadService
    public final void LIZ() {
        if (C304300zu.LIZ() == 1) {
            IconPreloadService iconPreloadService = (IconPreloadService) this.LIZIZ.getValue();
            if (iconPreloadService.LIZ != null) {
                C0UXZ c0uxz = (C0UXZ) iconPreloadService.LJII.getValue();
                if (c0uxz != null && Intrinsics.areEqual(c0uxz.LIZ(), Boolean.TRUE)) {
                    iconPreloadService.LJ();
                }
                if (!((ConcurrentHashMap) iconPreloadService.LJFF.getValue()).isEmpty()) {
                    Iterator it = ((ConcurrentHashMap) iconPreloadService.LJFF.getValue()).entrySet().iterator();
                    while (it.hasNext()) {
                        String enterFrom = (String) ((Map.Entry) it.next()).getKey();
                        ConcurrentHashMap map = (ConcurrentHashMap) iconPreloadService.LJFF.getValue();
                        Intrinsics.checkNotNullParameter(map, "map");
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        if (map.containsKey(enterFrom)) {
                            C0UXZ c0uxz2 = (C0UXZ) iconPreloadService.LJII.getValue();
                            if (c0uxz2 != null && Intrinsics.areEqual(c0uxz2.LIZ(), Boolean.TRUE)) {
                                iconPreloadService.LIZIZ(enterFrom, new ALambdaS107S1200000_25((AbstractPreloadService) iconPreloadService, (AbstractPreloadService) map, (ConcurrentHashMap<String, C1111820evh>) enterFrom, (String) 5));
                            } else {
                                iconPreloadService.LIZJ(enterFrom, map);
                            }
                        }
                    }
                }
                if (!((ConcurrentHashMap) iconPreloadService.LJ.getValue()).isEmpty()) {
                    for (Map.Entry entry : ((ConcurrentHashMap) iconPreloadService.LJ.getValue()).entrySet()) {
                        String str = (String) entry.getKey();
                        C1111820evh c1111820evh = (C1111820evh) entry.getValue();
                        ALambdaS150S1100000_25 aLambdaS150S1100000_25 = new ALambdaS150S1100000_25(iconPreloadService, str, 7);
                        ((ConcurrentHashMap) iconPreloadService.LIZLLL.getValue()).put(str, aLambdaS150S1100000_25);
                        MarketingPreloadServiceImpl marketingPreloadServiceImpl = iconPreloadService.LIZ;
                        String strLIZJ = c1111820evh.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        marketingPreloadServiceImpl.getClass();
                        if (strLIZJ.length() != 0) {
                            ConcurrentHashSet<Function1<String, Unit>> concurrentHashSet = marketingPreloadServiceImpl.LJ.get(strLIZJ);
                            if (concurrentHashSet == null) {
                                concurrentHashSet = new ConcurrentHashSet<>();
                            }
                            concurrentHashSet.add(aLambdaS150S1100000_25);
                            marketingPreloadServiceImpl.LJ.put(strLIZJ, concurrentHashSet);
                        }
                    }
                }
                if (!iconPreloadService.LIZ().isEmpty()) {
                    ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(iconPreloadService, 144);
                    iconPreloadService.LJI = aLambdaS909S0100000_25;
                    MarketingPreloadServiceImpl marketingPreloadServiceImpl2 = iconPreloadService.LIZ;
                    marketingPreloadServiceImpl2.getClass();
                    try {
                        Result.m1866constructorimpl(Boolean.valueOf(marketingPreloadServiceImpl2.LJFF.add(aLambdaS909S0100000_25)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.pre1.mar12", "regbtmlis", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        if (!this.LJ.isEmpty()) {
            C1111850evk c1111850evk = (C1111850evk) this.LIZLLL.getValue();
            c1111850evk.getClass();
            c1111850evk.a = this;
            Iterator<Map.Entry<String, ConcurrentHashSet<Function1<String, Unit>>>> it2 = this.LJ.entrySet().iterator();
            while (it2.hasNext()) {
                String key = it2.next().getKey();
                if (!r0.getValue().isEmpty()) {
                    EventCenter.registerJsEventSubscriber(key, (C1111850evk) this.LIZLLL.getValue());
                } else {
                    this.LJ.remove(key);
                }
            }
        }
        if (!this.LJFF.isEmpty()) {
            BtmSDK.INSTANCE.registerBtmPageCallback((BtmPageCallback) this.LIZJ.getValue());
        }
    }

    public final void LIZJ(Function1<? super String, Unit> function1) {
        Object objCreateFailure;
        if (function1 != null) {
            try {
                objCreateFailure = Boolean.valueOf(this.LJFF.remove(function1));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.pre1.mar12", "unr1btmlis", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @Override // X.InterfaceC1111870evm
    public void onReceivePreloadEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashSet<Function1<String, Unit>> concurrentHashSet = this.LJ.get(eventName);
        if (concurrentHashSet != null) {
            Iterator<Function1<String, Unit>> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                it.next().invoke(eventName);
            }
            if (!concurrentHashSet.isEmpty()) {
                return;
            }
        }
        EventCenter.unregisterJsEventSubscriber(eventName, (C1111850evk) this.LIZLLL.getValue());
    }

    public final void LIZLLL(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            Iterator<Map.Entry<String, ConcurrentHashSet<Function1<String, Unit>>>> it = this.LJ.entrySet().iterator();
            while (it.hasNext()) {
                ConcurrentHashSet<Function1<String, Unit>> value = it.next().getValue();
                if (value.contains(listener)) {
                    value.remove(listener);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.pre1.mar12", "unr1elis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
