package com.ss.android.ugc.aweme.discover.preload;

import X.C883900YfB;
import X.C893980YvR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_dynamic_component_preload_config")
/* loaded from: classes15.dex */
public final class PreloadDynamicComponentAB {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, C883900YfB> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(285));
    public static final HashMap<String, C883900YfB> LIZJ = new HashMap<>();

    @JvmStatic
    public static final C883900YfB LIZ(String str) {
        Object obj;
        if (str == null) {
            return null;
        }
        try {
            HashMap<String, C883900YfB> map = LIZJ;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            Map map2 = (Map) LIZIZ.getValue();
            if (map2 == null || (obj = map2.get(str)) == null) {
                return null;
            }
            ISearchDynamicHost.LIZ.getClass();
            C883900YfB c883900YfB = (C883900YfB) C893980YvR.LIZ().getGson().fromJson(GsonUtil.toJson(obj), C883900YfB.class);
            map.put(str, c883900YfB);
            return c883900YfB;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre1.PreloadDynamicComponentAB", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            ISearchDynamicHost.LIZ.getClass();
            ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
            if (iSearchDynamicHostLIZIZ != null) {
                iSearchDynamicHostLIZIZ.LJIIIIZZ(e);
            }
            ISearchDynamicHost iSearchDynamicHostLIZIZ2 = C893980YvR.LIZIZ();
            if (iSearchDynamicHostLIZIZ2 != null) {
                iSearchDynamicHostLIZIZ2.LIZLLL(e);
            }
            return null;
        }
    }
}
