package com.ss.android.ugc.aweme.feed.adapter;

import X.C0LWL;
import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ForwardFeedPagerAdapter extends AbstractFeedAdapter {

    /* renamed from: O, reason: collision with root package name */
    public final ArrayList<Aweme> f9776O;
    public final boolean P;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<Aweme> LJJJLIIL() {
        return this.f9776O;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final boolean LJJLIIIJJIZ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS391S0000000_33.get$arr$(96));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<FeedTypeConfig> LJJJ() {
        List<FeedTypeConfig> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(DongCheDiVideoViewHolderTypeConfig.LJFF, LJJJLL());
        listMutableListOf.addAll(LJJJJIZL());
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new ForwardFeedVideoViewHolder(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJJJI(int i) {
        if (i >= 0 && i < getCount()) {
            this.f9776O.remove(i);
            super.LJJJJI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJJJZI(int i) {
        Aweme aweme;
        if (i >= 0 && i < getCount()) {
            aweme = this.f9776O.get(i);
        } else {
            aweme = null;
        }
        if (this.P && C21629519e6.LJJLIIIJLJLI(aweme)) {
            return this.f9768J.sw(aweme);
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJL(int i) {
        Aweme aweme;
        if (i >= 0 && i < getCount()) {
            aweme = this.f9776O.get(i);
        } else {
            aweme = null;
        }
        if (this.P && C21629519e6.LJJLIIIJLJLI(aweme)) {
            return aweme;
        }
        return LJJJJZI(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(any);
        int count = getCount();
        for (int i = 0; i < count; i++) {
            Aweme awemeLJJL = LJJL(i);
            if (iFeedViewHolderLJJJZ != null && awemeLJJL != null && AbstractFeedAdapter.LJJLIIIJJI(iFeedViewHolderLJJJZ, awemeLJJL)) {
                return i;
            }
        }
        return -2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYU
    public final int getItemViewType(int i) {
        Aweme item = getItem(i);
        if (item != null && item.isForwardAweme() && item.getForwardItem() != null) {
            Aweme forwardItem = item.getForwardItem();
            Intrinsics.checkNotNull(forwardItem);
            if (forwardItem.getAwemeType() == 2) {
                return 1;
            }
            return 0;
        }
        return super.getItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void setData(List<? extends Aweme> list) {
        List listFilterNotNull;
        this.f9776O.clear();
        ArrayList<Aweme> arrayList = this.f9776O;
        ArrayList arrayList2 = null;
        if (list != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        } else {
            listFilterNotNull = null;
        }
        C0LWL.LIZ(arrayList, listFilterNotNull);
        if (this.x) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            ArrayList<Aweme> arrayList3 = this.f9776O;
            boolean z = this.y;
            feedRecallHelper.getClass();
            FeedRecallHelper.LIZJ(arrayList3, z);
        }
        if (list != null) {
            arrayList2 = new ArrayList();
            for (Aweme aweme : list) {
                if (aweme != null) {
                    if (aweme.isForwardAweme()) {
                        Aweme forwardItem = aweme.getForwardItem();
                        if (forwardItem != null) {
                            arrayList2.add(forwardItem);
                        }
                    } else {
                        arrayList2.add(aweme);
                    }
                }
            }
        }
        super.setData(arrayList2);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final int LJJLIIJ(int i, boolean z) {
        if (!this.x) {
            return 0;
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        ArrayList<Aweme> arrayList = this.f9776O;
        boolean z2 = this.y;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJI(i, arrayList, z, z2);
        return super.LJJLIIJ(i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        this.f9776O = new ArrayList<>();
        this.P = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(baseFeedPageParams.LIZIZ());
    }
}
