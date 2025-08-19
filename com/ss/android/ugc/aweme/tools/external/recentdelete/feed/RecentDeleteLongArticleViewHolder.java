package com.ss.android.ugc.aweme.tools.external.recentdelete.feed;

import X.C036H;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.search_article.FeedLongArticleViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class RecentDeleteLongArticleViewHolder extends FeedLongArticleViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentDeleteLongArticleViewHolder(final VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        C036H.LIZ(this, params);
        final ViewGroup viewGroup = (ViewGroup) LJJJJZI(R.id.p12);
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.036B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C036H.LIZIZ(params, viewGroup, true, true);
                }
            }, 500L);
        }
    }
}
