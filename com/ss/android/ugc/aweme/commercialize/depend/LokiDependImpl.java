package com.ss.android.ugc.aweme.commercialize.depend;

import X.C1501770p4e;
import X.C1504550p98;
import X.C1550120qKd;
import X.C1555460qTF;
import X.InterfaceC1519340pWz;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLokiJsbUseXBridgeSetting;
import com.ss.android.ugc.aweme.loki.ILokiDepend;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes26.dex */
public final class LokiDependImpl implements ILokiDepend {
    public static volatile LokiDependImpl LIZ;

    public static LokiDependImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LokiDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new LokiDependImpl();
                }
            }
        }
        return LIZ;
    }

    public static ILokiDepend LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILokiDepend.class, false);
        if (serviceFromMap != null) {
            return (ILokiDepend) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiDepend
    public final Map<String, Class<? extends InterfaceC1519340pWz>> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((Boolean) FeedAdLokiJsbUseXBridgeSetting.LIZ.getValue()).booleanValue()) {
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("openSchema", C1550120qKd.class), TuplesKt.to("x.showToast", C1501770p4e.class)));
            linkedHashMap.put("sendAdLog", C1555460qTF.class);
            linkedHashMap.put("sendLogV3", C1504550p98.class);
        }
        return linkedHashMap;
    }
}
