package com.ss.android.ugc.aweme.feed.search_article.tracker;

import X.C03B7;
import X.C1068800doJ;
import X.C21629519e6;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedLongArticleTrackNodeExtension implements TrackNodeExtension {
    public static volatile FeedLongArticleTrackNodeExtension a;

    public static FeedLongArticleTrackNodeExtension LJJIIJ() {
        if (a == null) {
            synchronized (FeedLongArticleTrackNodeExtension.class) {
                if (a == null) {
                    a = new FeedLongArticleTrackNodeExtension();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (!C21629519e6.LJJIJL(aweme)) {
            return;
        }
        String tabName = viewHolder.getVideoItemParams().LJJ().getTabName();
        if (tabName != null && tabName.length() != 0) {
            C1068800doJ.LIZ(params, "from_page", viewHolder.getVideoItemParams().LJJ().getTabName(), InterfaceC1992507kW.LIZ);
        }
        C1068800doJ.LIZ(params, "aweme_type", String.valueOf(aweme.getAwemeType()), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "media_type", String.valueOf(aweme.mediaType), InterfaceC1992507kW.LIZ);
    }
}
