package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NearbyUgcDetailFeedParam extends DetailFeedParam {
    public List<Aweme> awemeList;
    public int initCursor;
    public int nearbySceneType;
    public NearbyUgcDetailBizType bizType = NearbyUgcDetailBizType.UGC_HOT_RANK;
    public int nearbyPageSize = 20;
    public String extraParams = "";
    public String trackerData = "";

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final NearbyUgcDetailBizType getBizType() {
        return this.bizType;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final int getInitCursor() {
        return this.initCursor;
    }

    public final int getNearbyPageSize() {
        return this.nearbyPageSize;
    }

    public final int getNearbySceneType() {
        return this.nearbySceneType;
    }

    public final String getTrackerData() {
        return this.trackerData;
    }

    public final NearbyUgcDetailReqScene getReqScene() {
        NearbyUgcDetailBizType nearbyUgcDetailBizType = this.bizType;
        if (nearbyUgcDetailBizType != NearbyUgcDetailBizType.UGC_HOT_RANK && nearbyUgcDetailBizType != NearbyUgcDetailBizType.UGC_HOT_DEPLOY) {
            return NearbyUgcDetailReqScene.COMMON;
        }
        return NearbyUgcDetailReqScene.CIRCLE;
    }

    public final boolean showBottomCommentView() {
        NearbyUgcDetailBizType nearbyUgcDetailBizType = this.bizType;
        if (nearbyUgcDetailBizType != NearbyUgcDetailBizType.UGC_HOT_RANK && nearbyUgcDetailBizType != NearbyUgcDetailBizType.UGC_HOT_DEPLOY) {
            return true;
        }
        return false;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setInitCursor(int i) {
        this.initCursor = i;
    }

    public final void setNearbyPageSize(int i) {
        this.nearbyPageSize = i;
    }

    public final void setNearbySceneType(int i) {
        this.nearbySceneType = i;
    }

    public final void setBizType(NearbyUgcDetailBizType nearbyUgcDetailBizType) {
        Intrinsics.checkNotNullParameter(nearbyUgcDetailBizType, "<set-?>");
        this.bizType = nearbyUgcDetailBizType;
    }

    public final void setExtraParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraParams = str;
    }

    public final void setTrackerData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trackerData = str;
    }
}
