package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodePaidInfo extends FlexModelBase<IEpisodePaidInfo> implements IEpisodePaidInfo {

    @SerializedName("feed_duration")
    public long feedFreeDuration;

    @SerializedName("duration")
    public long freeDuration;

    @SerializedName("free_view_ranges")
    public List<VSFreeViewRange> freeViewRanges;

    @SerializedName("IsDelivery")
    public boolean isDelivery;

    @SerializedName("goods_infos_v2")
    public List<ItemDetail> itemsDetail;
    public VSFreeViewRange mCurrentFreeViewRange;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("video_info")
    public EpisodeVideo videoInfo;

    @SerializedName("view_right")
    public int viewRight;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public long getFeedFreeDuration() {
        return this.feedFreeDuration;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public List<VSFreeViewRange> getFreeViewRanges() {
        return this.freeViewRanges;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public List<ItemDetail> getItemsDetail() {
        return this.itemsDetail;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public int getPaidType() {
        return this.paidType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public EpisodeVideo getVideoInfo() {
        return this.videoInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public int getViewRight() {
        return this.viewRight;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public boolean isIsDelivery() {
        return this.isDelivery;
    }

    public EpisodePaidInfo() {
        super(IEpisodePaidInfo.class);
    }

    public boolean hasCurrentFreeViewRange() {
        if (this.mCurrentFreeViewRange != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo
    public long getFreeDuration() {
        VSFreeViewRange vSFreeViewRange = this.mCurrentFreeViewRange;
        if (vSFreeViewRange == null) {
            return 0L;
        }
        return vSFreeViewRange.endTime - vSFreeViewRange.startTime;
    }

    public Boolean isPaidEpisode() {
        boolean z = true;
        if (this.paidType != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isViewRight() {
        boolean z = true;
        if (this.viewRight != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public String getPaidStatus() {
        if (this.paidType == 1) {
            if (this.viewRight == 1) {
                return "paid";
            }
            return "unpaid";
        }
        return null;
    }

    public void updateCurrentFreeViewRange(long j) {
        this.mCurrentFreeViewRange = getTargetFreeViewRange(j);
    }

    public boolean canFreeViewByCurrent(long j) {
        VSFreeViewRange vSFreeViewRange = this.mCurrentFreeViewRange;
        if (vSFreeViewRange == null || vSFreeViewRange.getStartTime() > this.mCurrentFreeViewRange.getEndTime()) {
            return true;
        }
        if (j >= this.mCurrentFreeViewRange.getStartTime() && j < this.mCurrentFreeViewRange.getEndTime()) {
            return true;
        }
        return false;
    }

    public VSFreeViewRange getTargetFreeViewRange(long j) {
        if (CollectionUtils.isEmpty(this.freeViewRanges)) {
            VSFreeViewRange vSFreeViewRange = new VSFreeViewRange();
            vSFreeViewRange.startTime = 0L;
            vSFreeViewRange.endTime = this.freeDuration;
            return vSFreeViewRange;
        }
        VSFreeViewRange vSFreeViewRange2 = this.freeViewRanges.get(0);
        long startTime = 2147483647L;
        for (VSFreeViewRange vSFreeViewRange3 : this.freeViewRanges) {
            if (j >= vSFreeViewRange3.getStartTime() && j <= vSFreeViewRange3.getEndTime() && j - vSFreeViewRange3.getStartTime() < startTime) {
                startTime = j - vSFreeViewRange3.getStartTime();
                vSFreeViewRange2 = vSFreeViewRange3;
            }
        }
        return vSFreeViewRange2;
    }
}
