package com.ss.android.ugc.aweme.ml.feature.event;

import X.C01VX;
import X.C03W1;
import X.C19947612uV;
import X.C19948512ue;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedPlayEventHelper {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(397));

    public static void LIZ() {
        if (!LIZ) {
            C01VX.LIZ().addGlobalPlayListener((OnUIPlayListener) LIZJ.getValue());
            LIZ = true;
        }
    }

    public static void LIZIZ(String eventKey, C19948512ue c19948512ue, String str, String str2, int i) {
        String strLJIIIZ;
        String strLJIIIZ2;
        if ((i & 2) != 0) {
            c19948512ue = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        if (c19948512ue != null && (strLJIIIZ2 = c19948512ue.LJIIIZ("group_id")) != null) {
            str = strLJIIIZ2;
        }
        C19948512ue c19948512ueLIZJ = C19947612uV.LIZJ(str);
        if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("enter_from")) != null) {
            str2 = strLJIIIZ;
        }
        c19948512ueLIZJ.LJIIJJI(str2, "enterType");
        MLCommonService.Companion.getClass();
        C03W1.LIZ.onNotifyCommonEvent(eventKey, c19948512ueLIZJ);
    }
}
