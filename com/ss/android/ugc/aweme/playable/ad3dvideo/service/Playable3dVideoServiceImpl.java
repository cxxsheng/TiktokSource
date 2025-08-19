package com.ss.android.ugc.aweme.playable.ad3dvideo.service;

import X.C21410818jv;
import X.C21411018jx;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class Playable3dVideoServiceImpl implements IPlayable3dVideoService {
    public static volatile Playable3dVideoServiceImpl LIZ;

    public static Playable3dVideoServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (Playable3dVideoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new Playable3dVideoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playable.ad3dvideo.service.IPlayable3dVideoService
    public final void LIZ(List<String> list, String str, AwemeRawAd awemeRawAd) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        C21411018jx.LIZJ = awemeRawAd.getDirectPlayableType();
        C21411018jx.LIZIZ = awemeRawAd.pricingType;
        String logExtra = awemeRawAd.getLogExtra();
        if (logExtra == null) {
            logExtra = "";
        }
        C21411018jx.LJ = logExtra;
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        C21411018jx.LIZLLL = jLongValue;
        C21410818jv.LJ(list, MapsKt__MapsJVMKt.mapOf(new Pair("GROUP_ID", str)));
    }
}
