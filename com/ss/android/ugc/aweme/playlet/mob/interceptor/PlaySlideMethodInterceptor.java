package com.ss.android.ugc.aweme.playlet.mob.interceptor;

import X.C1695330u6q;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlaySlideMethodInterceptor implements IMobInterceptor {
    public static volatile PlaySlideMethodInterceptor LIZ;

    public static PlaySlideMethodInterceptor LJ() {
        if (LIZ == null) {
            synchronized (PlaySlideMethodInterceptor.class) {
                if (LIZ == null) {
                    LIZ = new PlaySlideMethodInterceptor();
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
        C1695330u6q c1695330u6q;
        String str2;
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        Intrinsics.checkNotNullParameter(tempMap, "tempMap");
        new HashMap();
        if (obj instanceof Aweme) {
            Aweme aweme = (Aweme) obj;
            String playSlideMethod = aweme.getPlaySlideMethod();
            if (playSlideMethod != null && playSlideMethod.length() != 0 && !Intrinsics.areEqual(aweme.getPlaySlideMethod(), str)) {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("play_video_method", aweme.getPlaySlideMethod()));
            }
            return null;
        }
        if ((obj instanceof C1695330u6q) && (str2 = (c1695330u6q = (C1695330u6q) obj).LJIILIIL) != null && str2.length() != 0 && !Intrinsics.areEqual(c1695330u6q.LJIILIIL, str)) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("play_video_method", c1695330u6q.LJIILIIL));
        }
        return null;
    }
}
