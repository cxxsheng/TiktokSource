package com.ss.android.ugc.aweme.longvideoplus.service;

import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedEnterPageBackContinueService implements IContinuePlayService {
    public static Pair<String, Long> LIZ;
    public static volatile FeedEnterPageBackContinueService LIZIZ;

    public static FeedEnterPageBackContinueService LIZJ() {
        if (LIZIZ == null) {
            synchronized (FeedEnterPageBackContinueService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedEnterPageBackContinueService();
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
        String aid;
        Pair<String, Long> pair;
        if (aweme == null || !aweme.isCopyRightLongVideo() || (aid = aweme.getAid()) == null || (pair = LIZ) == null || !Intrinsics.areEqual(pair.getFirst(), aid)) {
            return -1L;
        }
        return pair.getSecond().longValue();
    }
}
