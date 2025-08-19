package com.ss.android.ugc.aweme.playlet.push;

import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletCustomPushContinuePlayService implements IContinuePlayService {
    public static Pair<String, Long> LIZ;
    public static volatile PlayletCustomPushContinuePlayService LIZIZ;

    public static PlayletCustomPushContinuePlayService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PlayletCustomPushContinuePlayService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayletCustomPushContinuePlayService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
        LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        if (aweme == null || !aweme.isSeriesAweme() || !Intrinsics.areEqual(str2, "textureAvailable")) {
            return -1L;
        }
        String aid = aweme.getAid();
        Pair<String, Long> pair = LIZ;
        if (pair == null || !Intrinsics.areEqual(pair.getFirst(), aid)) {
            return -1L;
        }
        return pair.getSecond().longValue();
    }
}
