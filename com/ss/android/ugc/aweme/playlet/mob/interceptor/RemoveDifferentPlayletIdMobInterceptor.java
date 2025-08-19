package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C1693080u3D;
import X.C8202032f;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RemoveDifferentPlayletIdMobInterceptor implements IMobInterceptor {
    public static volatile RemoveDifferentPlayletIdMobInterceptor LIZ;

    public static RemoveDifferentPlayletIdMobInterceptor LJ() {
        if (LIZ == null) {
            synchronized (RemoveDifferentPlayletIdMobInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new RemoveDifferentPlayletIdMobInterceptor();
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
        String params;
        String str2;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        if (!(obj instanceof Aweme) || (params = currentContext.getParams("__temp_from_playlet_id")) == null || params.length() == 0) {
            return false;
        }
        Aweme aweme = (Aweme) obj;
        if (C1693080u3D.LJIIZILJ(aweme) && !Intrinsics.areEqual(params, aweme.getSeriesId())) {
            return true;
        }
        HashMap<String, String> mobParams = aweme.getMobParams();
        if (mobParams != null) {
            str2 = mobParams.get("ce_content_id");
        } else {
            str2 = null;
        }
        if (!aweme.isAd() || Intrinsics.areEqual(params, str2)) {
            return false;
        }
        return true;
    }
}
