package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C1695330u6q;
import X.C600202Fp;
import X.C8202032f;
import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EntertainmentLogExtraStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NetworkAwemeInterceptor implements IMobInterceptor {
    public static volatile NetworkAwemeInterceptor LIZ;

    public static NetworkAwemeInterceptor LJ() {
        if (LIZ == null) {
            synchronized (NetworkAwemeInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new NetworkAwemeInterceptor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final void LIZJ(InterfaceC1697150u9m currentContext, String currentKey) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
    }

    public static Map LJFF(Aweme aweme) {
        String str;
        Map map;
        Map map2;
        Map map3;
        Map map4;
        if (aweme == null) {
            return null;
        }
        try {
            EntertainmentLogExtraStruct entertainmentLogExtraStruct = aweme.entLogExtra;
            if (entertainmentLogExtraStruct != null) {
                str = entertainmentLogExtraStruct.logExtra;
            } else {
                str = null;
            }
            Map mapLIZJ = C600202Fp.LIZJ(str);
            if (mapLIZJ == null) {
                mapLIZJ = MapsKt__MapsKt.emptyMap();
            }
            Object obj = mapLIZJ.get("page_log_extra");
            if (obj instanceof Map) {
                map = (Map) obj;
            } else {
                map = null;
            }
            if (map == null) {
                map = new HashMap();
            }
            Object obj2 = mapLIZJ.get("extra_log_extra");
            if (obj2 instanceof Map) {
                map2 = (Map) obj2;
            } else {
                map2 = null;
            }
            if (map2 == null) {
                map2 = new HashMap();
            }
            Object obj3 = mapLIZJ.get("global_log_extra");
            if (obj3 instanceof Map) {
                map3 = (Map) obj3;
            } else {
                map3 = null;
            }
            if (map3 == null) {
                map3 = new HashMap();
            }
            Object obj4 = mapLIZJ.get("aweme_log_extra");
            if (obj4 instanceof Map) {
                map4 = (Map) obj4;
            } else {
                map4 = null;
            }
            if (map4 == null) {
                map4 = new HashMap();
            }
            return MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(map, map2), map3), map4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.mob.int2.net36", "gnet1worlex", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZLLL(InterfaceC1697150u9m interfaceC1697150u9m, String str, String str2, Object obj) {
        C8202032f.LIZ(interfaceC1697150u9m, str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        C1695330u6q c1695330u6q;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        if (obj instanceof Aweme) {
            return LJFF((Aweme) obj);
        }
        Map<String, Object> mapLJFF = null;
        if ((obj instanceof C1695330u6q) && (c1695330u6q = (C1695330u6q) obj) != null) {
            try {
                Object obj2 = c1695330u6q.LJIL;
                if (obj2 instanceof Aweme) {
                    aweme = (Aweme) obj2;
                } else {
                    aweme = null;
                }
                mapLJFF = LJFF(aweme);
                return mapLJFF;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.mob.int2.net36", "gnet1worlex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return mapLJFF;
    }
}
