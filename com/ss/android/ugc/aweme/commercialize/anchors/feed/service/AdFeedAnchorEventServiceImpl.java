package com.ss.android.ugc.aweme.commercialize.anchors.feed.service;

import X.C1075290dym;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.anchors.api.IAdFeedAnchorEventService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFeedAnchorEventServiceImpl implements IAdFeedAnchorEventService {
    public static volatile AdFeedAnchorEventServiceImpl LIZ;

    public static AdFeedAnchorEventServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (AdFeedAnchorEventServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdFeedAnchorEventServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdFeedAnchorEventService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdFeedAnchorEventService.class, false);
        if (serviceFromMap != null) {
            return (IAdFeedAnchorEventService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdFeedAnchorEventService
    public final void LJ(int i, HashMap<String, String> map, Aweme aweme, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1075290dym.LIZ(i, map, aweme, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdFeedAnchorEventService
    public final void LIZIZ(int i, long j, Object videoItemParams, CommonAnchorBasicInfoStruct anchorInfo) {
        VideoItemParams videoItemParams2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        if (!(videoItemParams instanceof VideoItemParams) || (videoItemParams2 = (VideoItemParams) videoItemParams) == null || !videoItemParams2.getAweme().isAd()) {
            return;
        }
        C1075290dym.LJI(i, j, (VideoItemParams) videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdFeedAnchorEventService
    public final void LIZLLL(int i, long j, Object videoItemParams, CommonAnchorBasicInfoStruct anchorInfo) {
        VideoItemParams videoItemParams2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        if (!(videoItemParams instanceof VideoItemParams) || (videoItemParams2 = (VideoItemParams) videoItemParams) == null || !videoItemParams2.getAweme().isAd()) {
            return;
        }
        C1075290dym.LJFF(i, j, (VideoItemParams) videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdFeedAnchorEventService
    public final void LIZ(int i, Object videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, String refer) {
        VideoItemParams videoItemParams2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(refer, "refer");
        if (!(videoItemParams instanceof VideoItemParams) || (videoItemParams2 = (VideoItemParams) videoItemParams) == null || !videoItemParams2.getAweme().isAd()) {
            return;
        }
        VideoItemParams videoItemParams3 = (VideoItemParams) videoItemParams;
        Intrinsics.checkNotNullParameter(videoItemParams3, "videoItemParams");
        C1075290dym.LJ(i, "anchor_ad_entrance_show", videoItemParams3, anchorInfo, "anchor", "feed_anchor_ad", null);
        C1075290dym.LJ(i, "othershow", videoItemParams3, anchorInfo, "anchor", refer, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.anchors.api.IAdFeedAnchorEventService
    public final void LIZJ(Object videoItemParams, View anchorView, CommonAnchorBasicInfoStruct anchorInfo, boolean z, long j, long j2) {
        VideoItemParams videoItemParams2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        if (!(videoItemParams instanceof VideoItemParams) || (videoItemParams2 = (VideoItemParams) videoItemParams) == null || !videoItemParams2.getAweme().isAd()) {
            return;
        }
        C1075290dym.LIZLLL(videoItemParams2, anchorView, anchorInfo, z, j, j2);
    }
}
