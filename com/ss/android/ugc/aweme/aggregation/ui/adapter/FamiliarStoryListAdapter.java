package com.ss.android.ugc.aweme.aggregation.ui.adapter;

import X.C1659560tB9;
import X.C1700920uFr;
import X.C21629419e5;
import X.InterfaceC1023300ccv;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC8236033n;
import X.InterfaceC8237033o;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aggregation.item.IAggregatedItemTypeConfig;
import com.ss.android.ugc.aweme.aggregation.viewholder.config.AggregatedPhotoMvItemHolderConfig;
import com.ss.android.ugc.aweme.aggregation.viewholder.config.AggregatedSlidesItemHolderConfig;
import com.ss.android.ugc.aweme.aggregation.viewholder.config.AggregatedVideoItemHolderConfig;
import com.ss.android.ugc.aweme.aggregation.viewholder.config.StoryPhotoMvViewHolderTypeConfig;
import com.ss.android.ugc.aweme.aggregation.viewholder.config.StoryPhotoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.ImageViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FamiliarStoryListAdapter extends AbstractFeedAdapter {

    /* renamed from: O, reason: collision with root package name */
    public final boolean f8538O;
    public final List<InterfaceC1023300ccv> P;
    public Aweme Q;
    public int R;
    public Function1<? super IFeedViewHolder, Unit> S;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<InterfaceC1023300ccv> LJJJJLI() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final ImageViewHolderTypeConfig LJJJJZ() {
        return new ImageViewHolderTypeConfig(new ALambdaS917S0100000_33(this, 154));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<Aweme> LJJJLIIL() {
        return this.f9768J.MG(this.Q);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(new ALambdaS917S0100000_33(this, 155));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.InterfaceC202373140i
    public final List<Aweme> getItems() {
        return this.f9768J.MG(this.Q);
    }

    public final void reset() {
        this.R = 0;
        super.setData(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<FeedTypeConfig> LJJJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AggregatedSlidesItemHolderConfig.LJFF);
        arrayList.add(AggregatedPhotoMvItemHolderConfig.LJFF);
        arrayList.add(AggregatedVideoItemHolderConfig.LJFF);
        arrayList.add(StoryPhotoMvViewHolderTypeConfig.LJFF);
        arrayList.add(StoryPhotoViewHolderTypeConfig.LJI);
        ServiceManager.get();
        Set<IAggregatedItemTypeConfig> setCom_ss_android_ugc_aweme_aggregation_item_IAggregatedItemTypeConfig = MonsterSingleTon.com_ss_android_ugc_aweme_aggregation_item_IAggregatedItemTypeConfig(false);
        if (setCom_ss_android_ugc_aweme_aggregation_item_IAggregatedItemTypeConfig != null) {
            for (IAggregatedItemTypeConfig iAggregatedItemTypeConfig : setCom_ss_android_ugc_aweme_aggregation_item_IAggregatedItemTypeConfig) {
                if ((iAggregatedItemTypeConfig instanceof FeedTypeConfig) && iAggregatedItemTypeConfig != null) {
                    arrayList.add(iAggregatedItemTypeConfig);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJJJJ(int i) {
        return getItem(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.InterfaceC202373140i
    public final Aweme getItem(int i) {
        return this.f9768J.hk(i, this.Q);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void setData(List<? extends Aweme> list) {
        this.R = this.f9768J.o90(this.Q);
        super.setData(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final FeedImageViewHolder LJJJJJL(VideoViewHolderProducerParams params) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        FeedImageViewHolder feedImageViewHolder;
        Intrinsics.checkNotNullParameter(params, "params");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC8236033n) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(params);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof FeedImageViewHolder) || (feedImageViewHolder = (FeedImageViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new FeedImageViewHolder(params);
        }
        return feedImageViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        VideoViewHolder videoViewHolder;
        Intrinsics.checkNotNullParameter(params, "params");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC8237033o) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(params);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new VideoViewHolder(params);
        }
        return videoViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        String aid;
        Intrinsics.checkNotNullParameter(any, "any");
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(any);
        int i = this.R;
        for (int i2 = 0; i2 < i; i2++) {
            Aweme item = getItem(i2);
            if (item != null && iFeedViewHolderLJJJZ != null && StringUtils.equal(item.getAid(), iFeedViewHolderLJJJZ.getOriginalAweme().getAid()) && LJJJI(iFeedViewHolderLJJJZ, item) && C1659560tB9.LIZIZ(item, this.f8538O, iFeedViewHolderLJJJZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AbstractFeedAdapter aweme.aid = ");
                sb.append(item.getAid());
                sb.append("  holder.aweme.aid = ");
                Aweme aweme = iFeedViewHolderLJJJZ.getAweme();
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                sb.append(aid);
                sb.append(" aweme.requestId = ");
                sb.append(item.getRequestId());
                C1700920uFr.LIZ(StringBuilderCache.release(sb));
                return i2;
            }
        }
        return -2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolderProducerParams LJJJIL(int i, View convertView) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        VideoViewHolderProducerParams videoViewHolderProducerParamsLJJJIL = super.LJJJIL(i, convertView);
        videoViewHolderProducerParamsLJJJIL.LJIIJJI.LIZJ = true;
        return videoViewHolderProducerParamsLJJJIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, X.C1EYU
    public final View LJJIJIIJI(int i, int i2, View view, ViewGroup parent) {
        Function1<? super IFeedViewHolder, Unit> function1;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewLJJIJIIJI = super.LJJIJIIJI(i, i2, view, parent);
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(viewLJJIJIIJI);
        if (AggregatedPlayerRefactorExperiment.LJFF() && (function1 = this.S) != null) {
            function1.invoke(iFeedViewHolderLJJJZ);
        }
        return viewLJJIJIIJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarStoryListAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay, boolean z) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        this.f8538O = z;
        this.P = new ArrayList();
    }
}
