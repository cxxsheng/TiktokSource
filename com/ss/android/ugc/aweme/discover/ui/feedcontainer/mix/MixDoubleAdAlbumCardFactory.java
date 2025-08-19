package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC870180Xy9;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.commercialize.SearchStaggerAdAlbumViewHolder;

/* loaded from: classes15.dex */
public final class MixDoubleAdAlbumCardFactory extends AbstractC870180Xy9 {
    public static volatile MixDoubleAdAlbumCardFactory LIZLLL;

    public static MixDoubleAdAlbumCardFactory LIZIZ() {
        if (LIZLLL == null) {
            synchronized (MixDoubleAdAlbumCardFactory.class) {
                if (LIZLLL == null) {
                    LIZLLL = new MixDoubleAdAlbumCardFactory();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.AbstractC870180Xy9
    public final boolean LIZ() {
        return false;
    }

    public MixDoubleAdAlbumCardFactory() {
        super("997632", SearchStaggerAdAlbumViewHolder.x1);
    }
}
