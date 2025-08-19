package com.ss.android.ugc.aweme.feed.adapter;

import X.C0LWL;
import X.C21629419e5;
import X.C21629519e6;
import X.C2401111IsM;
import X.C399550Feo;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC8236033n;
import X.InterfaceC8237033o;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.ForwardAdapterPositionFixEnable;
import com.ss.android.ugc.aweme.experiment.LivePrePullStreamAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.FeedItemsInsertExp;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveDetailAdPreviewConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTreasureBoxConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ForwardSupportedFullFeedPagerAdapter extends AbstractFeedAdapter {

    /* renamed from: O, reason: collision with root package name */
    public final FeedArrayList<Aweme> f9777O;
    public final boolean P;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final List<Aweme> LJJJLIIL() {
        return this.f9777O;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final boolean LJJLIIIJJIZ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final ImageViewHolderTypeConfig LJJJJZ() {
        return new ImageViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(186));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS353S0000000_1.get$arr$(187));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJLIIIJLLLLLLLZ() {
        Set<String> set = LivePrePullStreamAB.LIZ;
        String strLIZIZ = this.o.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEventType(...)");
        ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(this, 268);
        if (Intrinsics.areEqual(strLIZIZ, "homepage_hot") && (((Number) LivePrePullStreamAB.LIZIZ.getValue()).intValue() & 1) == 1) {
            LivePrePullStreamAB.LIZ(strLIZIZ, aLambdaS864S0100000_33);
        } else if (Intrinsics.areEqual(strLIZIZ, "homepage_follow") && (((Number) LivePrePullStreamAB.LIZIZ.getValue()).intValue() & 2) == 2) {
            LivePrePullStreamAB.LIZ(strLIZIZ, aLambdaS864S0100000_33);
        }
        LiveOuterService.LLLLLLIL().LLFF(getItem(0), this.o.LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public List<FeedTypeConfig> LJJJ() {
        List<FeedTypeConfig> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(RecommendUserCardViewHolderTypeConfig.LJFF, LJJJLL(), DefaultProductCardViewHolderTypeConfig.LJFF, RecommendStickerCardViewHolderTypeConfig.LJFF);
        LiveDetailAdPreviewConfig liveDetailAdPreviewConfig = null;
        if (LiveOuterService.LLLLLLIL().LJJJJI() != null) {
            LiveViewHolderTypeConfig liveViewHolderTypeConfig = LiveViewHolderTypeConfig.LJFF;
            if ((liveViewHolderTypeConfig instanceof FeedTypeConfig) && liveViewHolderTypeConfig != null) {
                listMutableListOf.add(liveViewHolderTypeConfig);
            }
            LiveFeedTreasureBoxConfig liveFeedTreasureBoxConfig = LiveFeedTreasureBoxConfig.LJFF;
            if ((liveFeedTreasureBoxConfig instanceof FeedTypeConfig) && liveFeedTreasureBoxConfig != null) {
                listMutableListOf.add(liveFeedTreasureBoxConfig);
            }
        }
        listMutableListOf.addAll(LJJJJIZL());
        if (LiveOuterService.LLLLLLIL().LJJJJI() != null) {
            liveDetailAdPreviewConfig = LiveDetailAdPreviewConfig.LJFF;
        }
        if ((liveDetailAdPreviewConfig instanceof FeedTypeConfig) && liveDetailAdPreviewConfig != null) {
            listMutableListOf.add(liveDetailAdPreviewConfig);
        }
        List<Object> listLJJZZIII = C2401111IsM.LIZIZ.LJJZZIII(this.o.LIZIZ());
        if (true ^ listLJJZZIII.isEmpty()) {
            for (Object obj : listLJJZZIII) {
                if ((obj instanceof FeedTypeConfig) && obj != null) {
                    listMutableListOf.add(obj);
                }
            }
        }
        return listMutableListOf;
    }

    public static Aweme LJJLJ(Aweme aweme) {
        if (aweme.isForwardAweme() && aweme.getForwardItem() != null) {
            C399550Feo.LIZ(aweme);
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJJJI(int i) {
        if (i >= 0 && i < getCount()) {
            this.f9777O.remove(i);
            super.LJJJJI(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJJJZI(int i) {
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this.f9777O, i);
        if (this.P && C21629519e6.LJJLIIIJLJLI(aweme)) {
            return this.f9768J.sw(aweme);
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final Aweme LJJL(int i) {
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this.f9777O, i);
        if (this.P && C21629519e6.LJJLIIIJLJLI(aweme)) {
            return aweme;
        }
        return LJJJJZI(i);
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
    public VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter, androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        IFeedViewHolder iFeedViewHolderLJJJZ = LJJJZ(any);
        int count = getCount();
        if (((Boolean) ForwardAdapterPositionFixEnable.LIZ.getValue()).booleanValue()) {
            for (int i = count - 1; -1 < i; i--) {
                Aweme awemeLJJL = LJJL(i);
                if (awemeLJJL != null && iFeedViewHolderLJJJZ != null && AbstractFeedAdapter.LJJLIIIJJI(iFeedViewHolderLJJJZ, awemeLJJL) && LJJJI(iFeedViewHolderLJJJZ, awemeLJJL)) {
                    return i;
                }
            }
            return -2;
        }
        for (int i2 = 0; i2 < count; i2++) {
            Aweme awemeLJJL2 = LJJL(i2);
            if (awemeLJJL2 != null && iFeedViewHolderLJJJZ != null && AbstractFeedAdapter.LJJLIIIJJI(iFeedViewHolderLJJJZ, awemeLJJL2) && LJJJI(iFeedViewHolderLJJJZ, awemeLJJL2)) {
                return i2;
            }
        }
        return -2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public void setData(List<? extends Aweme> list) {
        List listFilterNotNull;
        this.f9777O.clear();
        FeedArrayList<Aweme> feedArrayList = this.f9777O;
        ArrayList arrayList = null;
        if (list != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        } else {
            listFilterNotNull = null;
        }
        C0LWL.LIZ(feedArrayList, listFilterNotNull);
        if (this.x) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            FeedArrayList<Aweme> feedArrayList2 = this.f9777O;
            boolean z = this.y;
            feedRecallHelper.getClass();
            FeedRecallHelper.LIZJ(feedArrayList2, z);
        }
        if (list != null) {
            arrayList = new ArrayList();
            for (Aweme aweme : list) {
                if (aweme != null) {
                    LJJLJ(aweme);
                    arrayList.add(aweme);
                }
            }
        }
        super.setData(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final int LJJLIIJ(int i, boolean z) {
        if (!this.x) {
            return 0;
        }
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        FeedArrayList<Aweme> feedArrayList = this.f9777O;
        boolean z2 = this.y;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJI(i, feedArrayList, z, z2);
        return super.LJJLIIJ(i, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJLIIIIJ(int i, Aweme aweme) {
        if (aweme == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ForwardSupportedFullFeedPagerAdapter insert position:");
            sb.append(i);
            sb.append(", count:");
            sb.append(getCount());
            sb.append(", aweme is null");
            Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        if (i >= 0 && i <= this.f9777O.size()) {
            this.f9777O.add(i, aweme);
            LJJLJ(aweme);
            super.LJJLIIIIJ(i, aweme);
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("position out of range");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ForwardSupportedFullFeedPagerAdapter insert position:");
        sb2.append(i);
        sb2.append(", count:");
        sb2.append(this.f9777O.size());
        sb2.append(",  index of range");
        Ensure.ensureNotReachHere(illegalArgumentException, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJLI(int i, int i2, List list) {
        if (list != null && !list.isEmpty() && i >= 0 && i < list.size() && i <= getCount()) {
            if (((Boolean) FeedItemsInsertExp.LIZ.getValue()).booleanValue()) {
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    int i5 = i + i4;
                    Aweme aweme = (Aweme) list.get(i5);
                    if (aweme != null) {
                        FeedArrayList<Aweme> feedArrayList = this.f9777O;
                        if ((feedArrayList instanceof Collection) && feedArrayList.isEmpty()) {
                            int i6 = i5 - i3;
                            this.f9777O.add(i6, aweme);
                            FeedArrayList<Aweme> feedArrayList2 = this.r.LIZ;
                            LJJLJ(aweme);
                            feedArrayList2.add(i6, aweme);
                        } else {
                            Iterator<Aweme> it = feedArrayList.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                                    i3++;
                                    break;
                                }
                            }
                            int i62 = i5 - i3;
                            this.f9777O.add(i62, aweme);
                            FeedArrayList<Aweme> feedArrayList22 = this.r.LIZ;
                            LJJLJ(aweme);
                            feedArrayList22.add(i62, aweme);
                        }
                    }
                }
                return;
            }
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = i + i7;
                Aweme aweme2 = (Aweme) list.get(i8);
                if (aweme2 != null) {
                    FeedArrayList<Aweme> feedArrayList3 = this.f9777O;
                    if ((feedArrayList3 instanceof Collection) && feedArrayList3.isEmpty()) {
                        this.f9777O.add(i8, aweme2);
                        FeedArrayList<Aweme> feedArrayList4 = this.r.LIZ;
                        LJJLJ(aweme2);
                        feedArrayList4.add(i8, aweme2);
                    } else {
                        Iterator<Aweme> it2 = feedArrayList3.iterator();
                        while (it2.hasNext()) {
                            if (Intrinsics.areEqual(it2.next().getAid(), aweme2.getAid())) {
                                break;
                            }
                        }
                        this.f9777O.add(i8, aweme2);
                        FeedArrayList<Aweme> feedArrayList42 = this.r.LIZ;
                        LJJLJ(aweme2);
                        feedArrayList42.add(i8, aweme2);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardSupportedFullFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        this.f9777O = new FeedArrayList<>();
        this.P = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJFF(baseFeedPageParams.LIZIZ());
    }
}
