package com.ss.android.ugc.aweme.commercialize.utils;

import X.C1033110csk;
import X.C193I;
import X.C19811412Wn;
import X.C930390aD4;
import X.InterfaceC21400418iF;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS90S1000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TrueViewPlayRecorder implements InterfaceC21400418iF {
    public static final TrueViewPlayRecorder LIZ = new TrueViewPlayRecorder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(438));

    public static Map LIZJ() {
        return (Map) LIZIZ.getValue();
    }

    public final boolean LJ(Aweme aweme) {
        if (aweme == null || (LIZLLL(this, aweme) & 1) == 0) {
            return false;
        }
        return true;
    }

    public static long LIZIZ(Aweme aweme) {
        float effectivePlayTime;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            effectivePlayTime = awemeRawAdLIZIZ.getEffectivePlayTime();
        } else {
            effectivePlayTime = 3.0f;
        }
        return MathKt__MathJVMKt.roundToLong(effectivePlayTime * 1000);
    }

    public final void LJIIIZ(Aweme aweme) {
        if (aweme != null && C193I.LJFF(aweme)) {
            LIZIZ(aweme);
            Map mapLIZJ = LIZJ();
            Intrinsics.checkNotNullExpressionValue(mapLIZJ, "<get-awemeState>(...)");
            mapLIZJ.put(aweme, 0);
        }
    }

    public final void LJIIJ(Aweme aweme) {
        Map mapLIZJ = LIZJ();
        Intrinsics.checkNotNullExpressionValue(mapLIZJ, "<get-awemeState>(...)");
        mapLIZJ.put(aweme, Integer.valueOf(LIZLLL(this, aweme) | 2));
    }

    public final boolean LJIIJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!C193I.LJFF(aweme) || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.useEffectivePlayAction()) {
            return false;
        }
        return true;
    }

    public final void LJII(String creativeId) {
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Map mapLIZJ = LIZJ();
        Intrinsics.checkNotNullExpressionValue(mapLIZJ, "<get-awemeState>(...)");
        for (Aweme aweme : SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(mapLIZJ), (TrueViewPlayRecorder$onClickOccur$1) new Function1<Map.Entry<? extends Aweme, ? extends Integer>, Aweme>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder$onClickOccur$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Aweme invoke(Map.Entry<? extends Aweme, ? extends Integer> entry) {
                Map.Entry<? extends Aweme, ? extends Integer> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getKey();
            }
        }), new ALambdaS90S1000000_39(creativeId, 7)))) {
            TrueViewPlayRecorder trueViewPlayRecorder = LIZ;
            if (trueViewPlayRecorder.LJIIJJI(aweme)) {
                Intrinsics.checkNotNull(aweme);
                trueViewPlayRecorder.LJFF(aweme, "click");
                trueViewPlayRecorder.LJIIJ(aweme);
            }
            Intrinsics.checkNotNull(aweme);
            Map mapLIZJ2 = LIZJ();
            Intrinsics.checkNotNullExpressionValue(mapLIZJ2, "<get-awemeState>(...)");
            mapLIZJ2.put(aweme, Integer.valueOf(LIZLLL(trueViewPlayRecorder, aweme) | 1));
        }
    }

    public final void LJIIIIZZ(Aweme aweme) {
        if (aweme != null && C193I.LJFF(aweme)) {
            LIZIZ(aweme);
            TrueViewPlayRecorder trueViewPlayRecorder = LIZ;
            if ((LIZLLL(trueViewPlayRecorder, aweme) & 2) == 0) {
                if (trueViewPlayRecorder.LJIIJJI(aweme)) {
                    trueViewPlayRecorder.LJFF(aweme, "play");
                } else {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        ISendTrackService.LIZ.getClass();
                        C930390aD4.LIZ().LIZ("play_valid", awemeRawAdLIZIZ.getEffectivePlayTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                    }
                }
            }
            LIZJ().remove(aweme);
        }
    }

    public static int LIZLLL(TrueViewPlayRecorder trueViewPlayRecorder, Aweme aweme) {
        if (aweme == null) {
            trueViewPlayRecorder.getClass();
            return 0;
        }
        trueViewPlayRecorder.getClass();
        Integer num = (Integer) LIZJ().get(aweme);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.InterfaceC21400418iF
    public final void LIZ(long j, Aweme aweme) {
        if (aweme != null && LJIIJJI(aweme) && j >= LIZIZ(aweme)) {
            TrueViewPlayRecorder trueViewPlayRecorder = LIZ;
            if ((LIZLLL(trueViewPlayRecorder, aweme) & 2) == 0) {
                trueViewPlayRecorder.LJFF(aweme, "play");
                trueViewPlayRecorder.LJIIJ(aweme);
            }
        }
    }

    public final void LJFF(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJIIJJI(aweme)) {
            HashMap map = new HashMap();
            map.put("trueview_play_type", str);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            C1033110csk c1033110csk = new C1033110csk();
            c1033110csk.LIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            c1033110csk.LJ = map;
            JSONObject jSONObjectLIZ = c1033110csk.LIZ();
            if (awemeRawAdLIZIZ2 != null) {
                C19811412Wn.onV1AdEvent("draw_ad", "trueview_play", jSONObjectLIZ, awemeRawAdLIZIZ2);
            }
        } else {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            C1033110csk c1033110csk2 = new C1033110csk();
            c1033110csk2.LIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            JSONObject jSONObjectLIZ2 = c1033110csk2.LIZ();
            if (awemeRawAdLIZIZ3 != null) {
                C19811412Wn.onV1AdEvent("draw_ad", "trueview_play", jSONObjectLIZ2, awemeRawAdLIZIZ3);
            }
        }
        if (!C193I.LJFF(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return;
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("play_valid", awemeRawAdLIZIZ.getEffectivePlayTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
    }

    public final void LJI(long j, Aweme aweme) {
        if (aweme != null && C193I.LJFF(aweme)) {
            long jLIZIZ = LIZIZ(aweme);
            TrueViewPlayRecorder trueViewPlayRecorder = LIZ;
            if (j >= jLIZIZ && (LIZLLL(trueViewPlayRecorder, aweme) & 2) == 0) {
                if (trueViewPlayRecorder.LJIIJJI(aweme)) {
                    trueViewPlayRecorder.LJFF(aweme, "play");
                } else {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        ISendTrackService.LIZ.getClass();
                        C930390aD4.LIZ().LIZ("play_valid", awemeRawAdLIZIZ.getEffectivePlayTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                    }
                }
            }
            LIZJ().remove(aweme);
        }
    }
}
