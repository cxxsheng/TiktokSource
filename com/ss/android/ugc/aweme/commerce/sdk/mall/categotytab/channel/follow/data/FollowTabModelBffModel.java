package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FollowTabModelBffModel {

    @SerializedName("biz_info")
    public final BffBizInfo bizInfo;

    @SerializedName("feed")
    public ECHybridListDTO feed;

    @SerializedName("feed_digest")
    public final FollowFeedDigest feedDigest;

    @SerializedName("skylight_card")
    public SkylightCard skylightCard;

    public final FollowTabModelBffModel copy(ECHybridListDTO eCHybridListDTO, FollowFeedDigest followFeedDigest, BffBizInfo bffBizInfo, SkylightCard skylightCard) {
        return new FollowTabModelBffModel(eCHybridListDTO, followFeedDigest, bffBizInfo, skylightCard);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowTabModelBffModel)) {
            return false;
        }
        FollowTabModelBffModel followTabModelBffModel = (FollowTabModelBffModel) obj;
        return Intrinsics.areEqual(this.feed, followTabModelBffModel.feed) && Intrinsics.areEqual(this.feedDigest, followTabModelBffModel.feedDigest) && Intrinsics.areEqual(this.bizInfo, followTabModelBffModel.bizInfo) && Intrinsics.areEqual(this.skylightCard, followTabModelBffModel.skylightCard);
    }

    public int hashCode() {
        ECHybridListDTO eCHybridListDTO = this.feed;
        int iHashCode = (eCHybridListDTO == null ? 0 : eCHybridListDTO.hashCode()) * 31;
        FollowFeedDigest followFeedDigest = this.feedDigest;
        int iHashCode2 = (iHashCode + (followFeedDigest == null ? 0 : followFeedDigest.hashCode())) * 31;
        BffBizInfo bffBizInfo = this.bizInfo;
        int iHashCode3 = (iHashCode2 + (bffBizInfo == null ? 0 : bffBizInfo.hashCode())) * 31;
        SkylightCard skylightCard = this.skylightCard;
        return iHashCode3 + (skylightCard != null ? skylightCard.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTabModelBffModel(feed=");
        sb.append(this.feed);
        sb.append(", feedDigest=");
        sb.append(this.feedDigest);
        sb.append(", bizInfo=");
        sb.append(this.bizInfo);
        sb.append(", skylightCard=");
        sb.append(this.skylightCard);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BffBizInfo getBizInfo() {
        return this.bizInfo;
    }

    public final ECHybridListDTO getFeed() {
        return this.feed;
    }

    public final FollowFeedDigest getFeedDigest() {
        return this.feedDigest;
    }

    public final SkylightCard getSkylightCard() {
        return this.skylightCard;
    }

    public FollowTabModelBffModel() {
        this(null, null, null, null);
    }

    public final void setFeed(ECHybridListDTO eCHybridListDTO) {
        this.feed = eCHybridListDTO;
    }

    public final void setSkylightCard(SkylightCard skylightCard) {
        this.skylightCard = skylightCard;
    }

    public FollowTabModelBffModel(ECHybridListDTO eCHybridListDTO, FollowFeedDigest followFeedDigest, BffBizInfo bffBizInfo, SkylightCard skylightCard) {
        this.feed = eCHybridListDTO;
        this.feedDigest = followFeedDigest;
        this.bizInfo = bffBizInfo;
        this.skylightCard = skylightCard;
    }
}
