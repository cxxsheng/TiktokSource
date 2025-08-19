package com.ss.android.ugc.luckybird.pendant.core.view.material.drag;

import X.C399650Fey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes40.dex */
public final class PendantAvoidService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(945));

    public static boolean LIZ(Aweme aweme) {
        Object objLIZ;
        AwemeRawAd awemeRawAd;
        PkgInfos pkgInfos;
        if (aweme != null) {
            objLIZ = C399650Fey.LIZ(aweme);
        } else {
            objLIZ = null;
        }
        if ((objLIZ != null && !(objLIZ instanceof AwemeRawAd)) || (awemeRawAd = (AwemeRawAd) objLIZ) == null || (pkgInfos = awemeRawAd.getPkgInfos()) == null || pkgInfos.getShowType() != 3) {
            return false;
        }
        return true;
    }
}
