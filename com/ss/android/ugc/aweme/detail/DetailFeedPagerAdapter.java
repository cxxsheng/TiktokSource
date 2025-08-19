package com.ss.android.ugc.aweme.detail;

import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC1659530tB6;
import X.InterfaceC2238708j8;
import X.InterfaceC928600aAB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedImageViewHolder;
import com.ss.android.ugc.aweme.detail.ui.DetailFeedVideoViewHolder;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.DongCheDiVideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigProvider;
import com.ss.android.ugc.aweme.feed.adapter.ImageViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.MentionFeedEmptyConfig;
import com.ss.android.ugc.aweme.feed.adapter.OftenWatchEmptyFakeViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.RecommendUserCardViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveDetailAdPreviewConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTreasureBoxConfig;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class DetailFeedPagerAdapter extends AbstractFeedAdapter {

    /* renamed from: O, reason: collision with root package name */
    public final boolean f9305O;

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final boolean LJJLIIIJJIZ() {
        return this.f9305O;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final ImageViewHolderTypeConfig LJJJJZ() {
        return new ImageViewHolderTypeConfig(AFLambdaS391S0000000_33.get$arr$(89));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public VideoViewHolderTypeConfig LJJJLZIJ() {
        return new VideoViewHolderTypeConfig(AFLambdaS367S0000000_13.get$arr$(54));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public List<FeedTypeConfig> LJJJ() {
        List<FeedTypeConfig> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(DongCheDiVideoViewHolderTypeConfig.LJFF, RecommendUserCardViewHolderTypeConfig.LJFF, LJJJLL(), OftenWatchEmptyFakeViewHolderTypeConfig.LJFF, MentionFeedEmptyConfig.LJFF);
        listMutableListOf.addAll(LJJJJIZL());
        Set services = ServiceManager.get().getServices(FeedTypeConfigProvider.class);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        while (it.hasNext()) {
            List<FeedTypeConfig> configs = ((FeedTypeConfigProvider) it.next()).getConfigs();
            if (configs != null) {
                listMutableListOf.addAll(configs);
            }
        }
        if (LiveOuterService.LLLLLLIL().LJJJJI() != null) {
            LiveViewHolderTypeConfig liveViewHolderTypeConfig = LiveViewHolderTypeConfig.LJFF;
            if ((liveViewHolderTypeConfig instanceof FeedTypeConfig) && liveViewHolderTypeConfig != null) {
                listMutableListOf.add(liveViewHolderTypeConfig);
            }
            LiveDetailAdPreviewConfig liveDetailAdPreviewConfig = LiveDetailAdPreviewConfig.LJFF;
            if ((liveDetailAdPreviewConfig instanceof FeedTypeConfig) && liveDetailAdPreviewConfig != null) {
                listMutableListOf.add(liveDetailAdPreviewConfig);
            }
            LiveFeedTreasureBoxConfig liveFeedTreasureBoxConfig = LiveFeedTreasureBoxConfig.LJFF;
            if ((liveFeedTreasureBoxConfig instanceof FeedTypeConfig) && liveFeedTreasureBoxConfig != null) {
                listMutableListOf.add(liveFeedTreasureBoxConfig);
            }
        }
        Object objLJIIZILJ = MomentService.INSTANCE.LJIIZILJ();
        if ((objLJIIZILJ instanceof FeedTypeConfig) && objLJIIZILJ != null) {
            listMutableListOf.add(objLJIIZILJ);
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final void LJJLIIIJLLLLLLLZ() {
        String str;
        SearchExtraStruct searchExtraStruct;
        String slideGuidePicture;
        Iterator<Aweme> it = this.r.LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            Aweme next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = next;
            if (C21629519e6.LJJIJLIJ(aweme)) {
                try {
                    FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                    String slideGuidePicture2 = null;
                    if (feedEventCardInfo != null && (str = feedEventCardInfo.feData) != null) {
                        JSONObject jSONObject = new JSONObject(str);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("client_control");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONObjectOptJSONObject.put("position", i);
                        if (i2 < this.r.LIZ.size() && (searchExtraStruct = this.r.LIZ.get(i2).getSearchExtraStruct()) != null && (slideGuidePicture = searchExtraStruct.getSlideGuidePicture()) != null && slideGuidePicture.length() > 0 && jSONObjectOptJSONObject.optInt("forbid_guide_pic") != 1) {
                            SearchExtraStruct searchExtraStruct2 = this.r.LIZ.get(i2).getSearchExtraStruct();
                            if (searchExtraStruct2 != null) {
                                slideGuidePicture2 = searchExtraStruct2.getSlideGuidePicture();
                            }
                            jSONObjectOptJSONObject.put("next_guide_picture", slideGuidePicture2);
                        } else {
                            jSONObjectOptJSONObject.put("forbid_guide_pic", 1);
                        }
                        jSONObject.put("client_control", jSONObjectOptJSONObject);
                        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
                        if (feedEventCardInfo2 != null) {
                            feedEventCardInfo2.feData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.DetailFeedPagerAdapter", "prepareBeforeDataSet", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            i = i2;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final FeedImageViewHolder LJJJJJL(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new DetailFeedImageViewHolder(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter
    public final VideoViewHolder LJJJJL(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new DetailFeedVideoViewHolder(params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailFeedPagerAdapter(Context context, LayoutInflater inflater, InterfaceC2238708j8<C21629419e5> listener, InterfaceC1659530tB6 feedContext, Fragment fragment, View.OnTouchListener tapTouchListener, BaseFeedPageParams baseFeedPageParams, InterfaceC928600aAB iHandlePlay) {
        super(context, inflater, listener, feedContext, fragment, tapTouchListener, baseFeedPageParams, iHandlePlay);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tapTouchListener, "tapTouchListener");
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "baseFeedPageParams");
        Intrinsics.checkNotNullParameter(iHandlePlay, "iHandlePlay");
        this.f9305O = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIIIZZ(baseFeedPageParams.LIZIZ());
    }
}
