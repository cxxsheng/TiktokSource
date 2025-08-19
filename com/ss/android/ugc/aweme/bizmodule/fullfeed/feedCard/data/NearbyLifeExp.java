package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyPoiCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyLifeExp implements Serializable {

    @SerializedName("exp_type")
    public final int expType;

    @SerializedName("life_card_list")
    public final List<NearbyLifeCardStruct> lifeCardList;

    @SerializedName("reject_life_card_info")
    public final NearbyPoiCardMobHelper.CardRejectedInfo rejectLifeCardInfo;

    @SerializedName("req_id")
    public final String reqId;

    public final NearbyLifeExp copy(int i, List<NearbyLifeCardStruct> list, String str, NearbyPoiCardMobHelper.CardRejectedInfo cardRejectedInfo) {
        return new NearbyLifeExp(i, list, str, cardRejectedInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLifeExp)) {
            return false;
        }
        NearbyLifeExp nearbyLifeExp = (NearbyLifeExp) obj;
        return this.expType == nearbyLifeExp.expType && Intrinsics.areEqual(this.lifeCardList, nearbyLifeExp.lifeCardList) && Intrinsics.areEqual(this.reqId, nearbyLifeExp.reqId) && Intrinsics.areEqual(this.rejectLifeCardInfo, nearbyLifeExp.rejectLifeCardInfo);
    }

    public int hashCode() {
        int i = this.expType * 31;
        List<NearbyLifeCardStruct> list = this.lifeCardList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.reqId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NearbyPoiCardMobHelper.CardRejectedInfo cardRejectedInfo = this.rejectLifeCardInfo;
        return iHashCode2 + (cardRejectedInfo != null ? cardRejectedInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLifeExp(expType=");
        sb.append(this.expType);
        sb.append(", lifeCardList=");
        sb.append(this.lifeCardList);
        sb.append(", reqId=");
        sb.append(this.reqId);
        sb.append(", rejectLifeCardInfo=");
        sb.append(this.rejectLifeCardInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getExpType() {
        return this.expType;
    }

    public final List<NearbyLifeCardStruct> getLifeCardList() {
        return this.lifeCardList;
    }

    public final NearbyPoiCardMobHelper.CardRejectedInfo getRejectLifeCardInfo() {
        return this.rejectLifeCardInfo;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public NearbyLifeExp() {
        this(NearbyLifeCardExpType.LIFECARD_EXP_RELATED_AWEME.getType(), null, null, null);
    }

    public NearbyLifeExp(int i, List<NearbyLifeCardStruct> list, String str, NearbyPoiCardMobHelper.CardRejectedInfo cardRejectedInfo) {
        this.expType = i;
        this.lifeCardList = list;
        this.reqId = str;
        this.rejectLifeCardInfo = cardRejectedInfo;
    }
}
