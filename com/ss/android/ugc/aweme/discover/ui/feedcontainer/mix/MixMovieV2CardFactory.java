package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

/* loaded from: classes12.dex */
public final class MixMovieV2CardFactory extends MixMovieCardFactory {
    public static volatile MixMovieV2CardFactory LIZJ;

    public static MixMovieV2CardFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (MixMovieV2CardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new MixMovieV2CardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixMovieCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "7609088";
    }
}
