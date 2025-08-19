package com.ss.android.ugc.aweme.playlet.commonfeed;

import android.util.LruCache;
import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletReCreationContinuePlayService implements IContinuePlayService {
    public static final LruCache<String, Long> LIZ = new LruCache<>(50);
    public static volatile PlayletReCreationContinuePlayService LIZIZ;

    public static PlayletReCreationContinuePlayService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PlayletReCreationContinuePlayService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PlayletReCreationContinuePlayService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final void LIZ(Aweme aweme, String str) {
    }

    @Override // com.ss.android.ugc.aweme.continueplay.IContinuePlayService
    public final long LIZIZ(Aweme aweme, String str, String str2) {
        if (aweme == null || !aweme.isSeriesAweme() || !Intrinsics.areEqual(str2, "textureAvailable")) {
            return -1L;
        }
        Long l = LIZ.get(aweme.getAid());
        if (l == null || l.longValue() - PageSessionHandleDelay.DEFAULT < 0) {
            return -1L;
        }
        return l.longValue() - PageSessionHandleDelay.DEFAULT;
    }
}
