package com.ss.android.ugc.aweme.playlet.pocket;

import X.C21629419e5;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SeriesVideoFeedAdapter extends AbstractFeedAdapter {
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<FeedTypeConfig> LJJJ() {
        return new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(351));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        return super.getItemPosition(any);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesVideoFeedAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
    }
}
