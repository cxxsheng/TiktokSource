package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

/* loaded from: classes12.dex */
public final class MixCartoonCardFactory extends MixMovieCardFactory {
    public static volatile MixCartoonCardFactory LIZJ;

    public static MixCartoonCardFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (MixCartoonCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new MixCartoonCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixMovieCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "5100032";
    }
}
