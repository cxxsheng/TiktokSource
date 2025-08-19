package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C8202032f;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BargeInterceptor implements IMobInterceptor {
    public static volatile BargeInterceptor LIZ;

    public static BargeInterceptor LJ() {
        if (LIZ == null) {
            synchronized (BargeInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new BargeInterceptor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final void LIZJ(InterfaceC1697150u9m currentContext, String currentKey) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZLLL(InterfaceC1697150u9m interfaceC1697150u9m, String str, String str2, Object obj) {
        C8202032f.LIZ(interfaceC1697150u9m, str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        String extraParams = currentContext.getExtraParams("__temp_from_playlet_id");
        String str2 = "";
        if (extraParams == null) {
            extraParams = "";
        }
        String extraParams2 = currentContext.getExtraParams("__current_playlet_id");
        if (extraParams2 != null) {
            str2 = extraParams2;
        }
        String strLJIIIZ = currentContext.LJIIIZ("first_page");
        if (Intrinsics.areEqual(extraParams, str2) && Intrinsics.areEqual(strLJIIIZ, "playlet_center_page_stream")) {
            return false;
        }
        return true;
    }
}
