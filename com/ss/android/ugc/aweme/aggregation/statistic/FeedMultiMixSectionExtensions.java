package com.ss.android.ugc.aweme.aggregation.statistic;

import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedMultiMixSectionExtensions implements TrackNodeExtension {
    public static volatile FeedMultiMixSectionExtensions a;

    public static FeedMultiMixSectionExtensions LJJIIJ() {
        if (a == null) {
            synchronized (FeedMultiMixSectionExtensions.class) {
                if (a == null) {
                    a = new FeedMultiMixSectionExtensions();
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
        String eventType;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Aweme wrappedOriginalAweme = viewHolder.getWrappedOriginalAweme();
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        StoryGroupStruct storyGroup = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (familiarFeedService.isFeedMixAggregatedEnabled(eventType, viewHolder.getWrappedOriginalAweme()) && viewHolder.getVideoItemParams() != null) {
            if (wrappedOriginalAweme != null) {
                storyGroup = wrappedOriginalAweme.getStoryGroup();
            }
            if (storyGroup instanceof MixGroupStruct) {
                MixGroupStruct mixGroupStruct = (MixGroupStruct) storyGroup;
                if (!TextUtils.equals(aweme.getAid(), mixGroupStruct.getRecommendAwemeId())) {
                    C1068800doJ.LIZ(params, "compilation_id", wrappedOriginalAweme.getMixId(), InterfaceC1992507kW.LIZ);
                    C1068800doJ.LIZ(params, "feed_group_id", mixGroupStruct.getRecommendAwemeId(), InterfaceC1992507kW.LIZ);
                    C1068800doJ.LIZ(params, "compilation_play_scene", "compilation_play_out", InterfaceC1992507kW.LIZ);
                    C1068800doJ.LIZ(params, "feed_author_id", wrappedOriginalAweme.getAuthorUid(), InterfaceC1992507kW.LIZ);
                    IFamiliarStoryService familiarStoryService = familiarFeedService.getFamiliarStoryService();
                    Fragment fragment = viewHolder.getVideoItemParams().fragment;
                    Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
                    Fragment fragment2 = viewHolder.getVideoItemParams().fragment;
                    Intrinsics.checkNotNullExpressionValue(fragment2, "getFragment(...)");
                    String eventType2 = viewHolder.getVideoItemParams().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                    String strZh1 = familiarStoryService.LJIIL(fragment, fragment2, eventType2).Zh1(wrappedOriginalAweme.getAid(), aweme.getAid());
                    if (!TextUtils.isEmpty(strZh1)) {
                        C1068800doJ.LIZ(params, "compilation_play_method", strZh1, InterfaceC1992507kW.LIZ);
                    }
                }
            }
        }
    }
}
