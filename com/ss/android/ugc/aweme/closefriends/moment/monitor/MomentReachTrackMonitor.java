package com.ss.android.ugc.aweme.closefriends.moment.monitor;

import X.C1407050mbs;
import X.C1788930wXo;
import X.C1789000wXv;
import com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentReachTrackMonitor {
    public static final Map<String, C1789000wXv> LIZ = new LinkedHashMap();
    public static final Map<String, C1789000wXv> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(118));

    public static void LIZJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(type, "color_ring")) {
            Iterator it = ((ArrayList) ((BaseColorRingStatusManager) LIZJ.getValue()).LIZJ()).iterator();
            while (it.hasNext()) {
                C1788930wXo c1788930wXo = (C1788930wXo) it.next();
                if (c1788930wXo.LIZJ != 0) {
                    Map<String, C1789000wXv> map = LIZIZ;
                    if (!map.containsKey(c1788930wXo.LIZ)) {
                        map.put(c1788930wXo.LIZ, new C1789000wXv(Long.valueOf(jCurrentTimeMillis)));
                        LIZIZ(null, "state_from_server", "color_ring", c1788930wXo.LIZ);
                    }
                }
            }
            return;
        }
        if (Intrinsics.areEqual(type, "bubble")) {
            for (Map.Entry<String, NotesInfo> entry : C1407050mbs.LIZIZ.wc().entrySet()) {
                Map<String, C1789000wXv> map2 = LIZ;
                if (!map2.containsKey(entry.getKey())) {
                    map2.put(entry.getKey(), new C1789000wXv(Long.valueOf(jCurrentTimeMillis)));
                    LIZIZ(null, "state_from_server", "bubble", entry.getKey());
                }
            }
        }
    }

    public static void LIZ(String uid, String type) {
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(type, "type");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(type, "color_ring")) {
            Map<String, C1789000wXv> map = LIZIZ;
            C1789000wXv c1789000wXv = (C1789000wXv) ((LinkedHashMap) map).get(uid);
            if (c1789000wXv != null && (l2 = c1789000wXv.LIZ) != null) {
                LIZIZ(Long.valueOf(jCurrentTimeMillis - l2.longValue()), "state_client_show", "color_ring", uid);
                map.remove(uid);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "bubble")) {
            return;
        }
        Map<String, C1789000wXv> map2 = LIZ;
        C1789000wXv c1789000wXv2 = (C1789000wXv) ((LinkedHashMap) map2).get(uid);
        if (c1789000wXv2 == null || (l = c1789000wXv2.LIZ) == null) {
            return;
        }
        LIZIZ(Long.valueOf(jCurrentTimeMillis - l.longValue()), "state_client_show", "bubble", uid);
        map2.remove(uid);
    }

    public static void LIZIZ(Long l, String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str2);
        linkedHashMap.put("stage", str);
        linkedHashMap.put("uid", str3);
        linkedHashMap.put("duration", String.valueOf(l));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_reach_track", linkedHashMap, "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentReachTrackMonitor", "mobTrack", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "0");
    }
}
