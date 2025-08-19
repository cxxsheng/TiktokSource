package com.ss.android.ugc.aweme.playlet.cinema.repository.transformer;

import X.C1700390uF0;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCardScene;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TripleColumnPlayletCoverCardTransformer implements ICardTransformer {
    public static volatile TripleColumnPlayletCoverCardTransformer LIZ;

    public static TripleColumnPlayletCoverCardTransformer LIZJ() {
        if (LIZ == null) {
            synchronized (TripleColumnPlayletCoverCardTransformer.class) {
                if (LIZ == null) {
                    LIZ = new TripleColumnPlayletCoverCardTransformer();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.cinema.repository.transformer.ICardTransformer
    public final C1700390uF0 LIZIZ(PlayletCinemaCardFeedStruct source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new C1700390uF0(source, source.aweme);
    }

    @Override // com.ss.android.ugc.aweme.playlet.cinema.repository.transformer.ICardTransformer
    public final boolean LIZ(PlayletCinemaCardFeedStruct source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.cardScene != PlayletCardScene.SeriesOnly.getValue() && source.cardScene != PlayletCardScene.SeriesWithAweme.getValue()) {
            return false;
        }
        return true;
    }
}
