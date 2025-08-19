package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.InterfaceC1697150u9m;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RelatedPlayletAwemeInterceptor implements IMobInterceptor {
    public static volatile RelatedPlayletAwemeInterceptor LIZ;

    public static RelatedPlayletAwemeInterceptor LJ() {
        if (LIZ == null) {
            synchronized (RelatedPlayletAwemeInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new RelatedPlayletAwemeInterceptor();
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

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final boolean LIZLLL(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor
    public final Map<String, Object> LIZ(InterfaceC1697150u9m currentContext, String currentKey, String str, Object obj, Map<String, String> tempMap) {
        String extraParams;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        if ((obj instanceof Aweme) && (extraParams = currentContext.getExtraParams("related_outer_id")) != null && Intrinsics.areEqual(extraParams, ((Aweme) obj).getAid())) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_outer", ProfileManager.VERSION));
        }
        return null;
    }
}
