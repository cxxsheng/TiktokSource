package com.ss.android.ugc.aweme.live.settings;

import X.C393801Yf;
import X.C393901Yg;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_cold_back_landing_config")
/* loaded from: classes.dex */
public final class LiveColdBackLandingOpt {

    @Group(isDefault = true, value = "默认值")
    public static final C393801Yf LIZ = new C393801Yf(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LiveColdBackLandingOpt$config$2) new Function0<C393801Yf>() { // from class: com.ss.android.ugc.aweme.live.settings.LiveColdBackLandingOpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C393801Yf invoke() {
            ABManager aBManager = ABManager.getInstance();
            C393801Yf c393801Yf = LiveColdBackLandingOpt.LIZ;
            C393801Yf c393801Yf2 = (C393801Yf) aBManager.getValueSafely(true, "live_cold_back_landing_config", 31744, C393801Yf.class, c393801Yf);
            if (c393801Yf2 != null) {
                return c393801Yf2;
            }
            return c393801Yf;
        }
    });

    public static String LIZ(String str) {
        Object next;
        String strLIZIZ;
        List<C393901Yg> listLIZ = ((C393801Yf) LIZIZ.getValue()).LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C393901Yg) next).LIZ(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C393901Yg c393901Yg = (C393901Yg) next;
            if (c393901Yg != null && (strLIZIZ = c393901Yg.LIZIZ()) != null) {
                return strLIZIZ;
            }
        }
        return "";
    }
}
