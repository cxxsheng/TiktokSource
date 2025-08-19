package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C8202032f;
import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SamePlayletIdInterceptor implements IMobInterceptor {
    public static volatile SamePlayletIdInterceptor LIZ;

    public static SamePlayletIdInterceptor LJ() {
        if (LIZ == null) {
            synchronized (SamePlayletIdInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new SamePlayletIdInterceptor();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        return true;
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
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        String str2;
        Map<String, String> mapLJIIJ;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        if (!(obj instanceof Aweme)) {
            return null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && Intrinsics.areEqual(str, ((Aweme) obj).getSeriesId())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        if (currentContext.LJIILLIIL()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("is_same_playlet", str2);
        if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
            mapLJIIJ = currentContext.LJIILIIL();
        } else {
            mapLJIIJ = currentContext.LJIIJ();
        }
        if (mapLJIIJ != null) {
            for (Map.Entry<String, String> entry : mapLJIIJ.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }
}
