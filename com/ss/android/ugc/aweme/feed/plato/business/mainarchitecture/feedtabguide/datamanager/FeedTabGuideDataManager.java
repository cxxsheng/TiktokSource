package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager;

import X.C1790900waz;
import X.C1791100wbJ;
import X.C1791140wbN;
import X.C1791150wbO;
import X.C1791160wbP;
import X.C1AS2;
import X.C2254751D6w;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp.FeedTabGuideDebugExperiment;
import com.ss.android.ugc.pizza_api.PzDomainName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes30.dex */
public final class FeedTabGuideDataManager {
    public static final InterfaceC1791130wbM LIZ;
    public static final CoroutineScope LIZIZ;
    public static final Map<String, InterfaceC1790950wb4> LIZJ;

    public static void LIZJ() {
        InterfaceC1791130wbM interfaceC1791130wbM = LIZ;
        if (interfaceC1791130wbM == null) {
            C1AS2.LIZIZ.LIZLLL("FeedTabGuideDataManager", "updateTabGuideLimitList pizzaEngine is null!!");
        } else {
            Lazy lazy = FeedTabGuideDebugExperiment.LIZ;
            BuildersKt__Builders_commonKt.async$default(LIZIZ, null, null, new FeedTabGuideDataManager$updateTabGuideLimitList$1(interfaceC1791130wbM, null), 3, null);
        }
    }

    static {
        C1791140wbN c1791140wbN = InterfaceC1791130wbM.LIZ;
        String domain = PzDomainName.FeedInteraction.getValue();
        C1791150wbO c1791150wbO = new C1791150wbO();
        c1791150wbO.LIZ = true;
        c1791150wbO.LIZIZ = true;
        C1790900waz c1790900waz = new C1790900waz(c1791150wbO.LIZ, c1791150wbO.LIZIZ);
        c1791140wbN.getClass();
        Intrinsics.checkNotNullParameter(domain, "domain");
        LIZ = C2254751D6w.LIZIZ.LJIIIZ(domain, c1790900waz);
        LIZIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C1791100wbJ(CoroutineExceptionHandler.Key)));
        LIZJ = new LinkedHashMap();
    }

    public static InterfaceC1790950wb4 LIZ(String componentId) {
        boolean z;
        InterfaceC1791130wbM interfaceC1791130wbM;
        if (componentId != null && componentId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (interfaceC1791130wbM = LIZ) == null) {
            return null;
        }
        C1791160wbP c1791160wbP = new C1791160wbP();
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        c1791160wbP.LIZ = componentId;
        c1791160wbP.LIZJ = true;
        c1791160wbP.LIZLLL = true;
        return interfaceC1791130wbM.hd(c1791160wbP.LIZ());
    }

    public static void LIZLLL(String str, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1790950wb4 interfaceC1790950wb4LIZ = LIZ(str);
        if (interfaceC1790950wb4LIZ != null) {
            if (str != null && str.length() > 0) {
                LIZJ.put(str, interfaceC1790950wb4LIZ);
            }
        } else {
            interfaceC1790950wb4LIZ = null;
        }
        BuildersKt__Builders_commonKt.async$default(LIZIZ, null, null, new FeedTabGuideDataManager$verifyCustomComponent$1(interfaceC1790950wb4LIZ, callback, null), 3, null);
    }

    public static void LIZIZ(List awemeList, int i, String eventType, FeedTabGuideManager.GuideType guideType) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BuildersKt__Builders_commonKt.async$default(LIZIZ, null, null, new FeedTabGuideDataManager$preLoadTabGuideInfo$1(awemeList, i, eventType, guideType, null), 3, null);
    }
}
