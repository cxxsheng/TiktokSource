package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.AbstractC1268410j0G;
import X.AbstractC1268480j0N;
import X.C02JI;
import X.C1276760jDj;
import X.C1276780jDl;
import X.C1276790jDm;
import X.C1276810jDo;
import X.C1277010jE8;
import X.C2319031FjG;
import X.C709802j7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.pythia.DegradePythiaOptAB;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.degrade.experiment.ComponentDegradeConfigExp;
import com.ss.android.ugc.aweme.dpf.experiment.IMScenarioAB;
import com.ss.android.ugc.aweme.dpf.scenario.IMBlockOtherPageNitaViewTag;
import com.ss.android.ugc.aweme.experiment.AppLogInitOptAB;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultPerformanceOptFlavorService implements IPerformanceOptFlavorService {
    public static volatile DefaultPerformanceOptFlavorService LIZ;

    public static DefaultPerformanceOptFlavorService LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (DefaultPerformanceOptFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultPerformanceOptFlavorService();
                }
            }
        }
        return LIZ;
    }

    public static IPerformanceOptFlavorService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPerformanceOptFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IPerformanceOptFlavorService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final int LIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("applog_init_opt_ab", 1);
        Lazy lazy = AppLogInitOptAB.LIZ;
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("config", 0);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final int LJI() {
        if (!C709802j7.LIZIZ()) {
            return 0;
        }
        return Keva.getRepo("feed_preload_request_link_opt").getInt("config", 0);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final void LIZLLL() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "applog_init_opt_ab", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awemepaas_adapt.IPerformanceOptFlavorService$DefaultImpls", "updateAppLogInitOptABValue", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy = AppLogInitOptAB.LIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("applog_init_opt_ab", 1).storeInt("config", intValue);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final Set<String> LIZIZ() {
        if (!C2319031FjG.LJ() && !C02JI.LIZJ()) {
            if (DegradePythiaOptAB.LIZ()) {
                if (C1277010jE8.LIZJ()) {
                    return ArraysKt___ArraysKt.toHashSet(ComponentDegradeConfigExp.LIZ().getDelayToWindowFocusList());
                }
                return new HashSet();
            }
            return ArraysKt___ArraysKt.toHashSet(ComponentDegradeConfigExp.LIZ().getDelayToWindowFocusList());
        }
        return ArraysKt___ArraysKt.toHashSet(new String[]{"camera_component", "download_component", "feed_jsb_component", "common_ability_component", "sdcard_component", "privacy_dialog_component", "push_component", "search_component", "publish_component", "nearby_component", "follow_feed_component", "share_component"});
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final void LJFF(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final void LIZJ(ArrayList<AbstractC1268410j0G> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (((Boolean) IMBlockOtherPageNitaViewTag.LIZ.getValue()).booleanValue()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LIZ("biz_live");
            c1276790jDm.LIZ("biz_comment");
            c1276790jDm.LIZ("biz_nearby");
            list.add(new C1276780jDl(c1276790jDm));
        }
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService
    public final void LJ(HashMap<String, AbstractC1268480j0N> scenarioMap) {
        Intrinsics.checkNotNullParameter(scenarioMap, "scenarioMap");
        if (((Boolean) IMScenarioAB.LIZ.getValue()).booleanValue()) {
            C1276760jDj c1276760jDj = C1276760jDj.a;
            c1276760jDj.getClass();
            scenarioMap.put(C1276760jDj.b, c1276760jDj);
            C1276810jDo c1276810jDo = C1276810jDo.LIZ;
            C1276810jDo.LIZIZ.add(c1276760jDj);
        }
    }
}
