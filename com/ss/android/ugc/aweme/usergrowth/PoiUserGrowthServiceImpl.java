package com.ss.android.ugc.aweme.usergrowth;

import X.C01L0;
import X.C488301oU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiUserGrowthService;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiUserGrowthServiceImpl implements IPoiUserGrowthService {
    public static volatile PoiUserGrowthServiceImpl LIZ;

    public static PoiUserGrowthServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (PoiUserGrowthServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiUserGrowthServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPoiUserGrowthService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiUserGrowthService.class, false);
        if (serviceFromMap != null) {
            return (IPoiUserGrowthService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiUserGrowthService
    public final Map<String, String> LIZ(TraceBizTag key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZIZ(key, null);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiUserGrowthService
    public final Map<String, String> LIZIZ(TraceBizTag key, Map<String, String> map) {
        Map<String, Object> mapLIZ;
        String string;
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Object> mapLIZLLL = null;
        C01L0 c01l0 = (C01L0) SettingsManager.getInstance().getValueSafely("poi_basic_settings", C01L0.class, null);
        if (c01l0 != null) {
            mapLIZ = c01l0.LIZ();
        } else {
            mapLIZ = null;
        }
        if (mapLIZ != null && (obj = mapLIZ.get(key.getV())) != null) {
            mapLIZLLL = C488301oU.LIZLLL(obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (mapLIZLLL != null) {
            try {
                Set<String> setKeySet = mapLIZLLL.keySet();
                if (setKeySet != null) {
                    for (String str2 : setKeySet) {
                        Object obj2 = mapLIZLLL.get(str2);
                        if (obj2 != null && (string = obj2.toString()) != null) {
                            linkedHashMap.put(str2, string);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use88.poi200", "gtra1cha6hea", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (map != null && (str = map.get("Life-Btm-Virtual-Token")) != null) {
            return linkedHashMap;
        }
        return linkedHashMap;
    }
}
