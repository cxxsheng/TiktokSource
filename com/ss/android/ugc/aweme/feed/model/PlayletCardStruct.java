package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.playlet.model.RelatedItemTagInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PlayletCardStruct implements Serializable {

    @SerializedName("aweme_list")
    public final List<Aweme> awemeList;

    @SerializedName("card_type")
    public int cardType;

    @SerializedName("series_info")
    public SeriesStructV2 info;

    @SerializedName("more_relate_info")
    public final MoreRelatedInfo moreRelateInfo;

    @SerializedName("related_item_tag_infos")
    public List<RelatedItemTagInfo> relatedItemTagInfos;

    public final PlayletCardStruct copy(SeriesStructV2 seriesStructV2, List<? extends Aweme> list, MoreRelatedInfo moreRelatedInfo, List<RelatedItemTagInfo> list2, int i) {
        return new PlayletCardStruct(seriesStructV2, list, moreRelatedInfo, list2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayletCardStruct)) {
            return false;
        }
        PlayletCardStruct playletCardStruct = (PlayletCardStruct) obj;
        return Intrinsics.areEqual(this.info, playletCardStruct.info) && Intrinsics.areEqual(this.awemeList, playletCardStruct.awemeList) && Intrinsics.areEqual(this.moreRelateInfo, playletCardStruct.moreRelateInfo) && Intrinsics.areEqual(this.relatedItemTagInfos, playletCardStruct.relatedItemTagInfos) && this.cardType == playletCardStruct.cardType;
    }

    public int hashCode() {
        SeriesStructV2 seriesStructV2 = this.info;
        int iHashCode = (seriesStructV2 == null ? 0 : seriesStructV2.hashCode()) * 31;
        List<Aweme> list = this.awemeList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        MoreRelatedInfo moreRelatedInfo = this.moreRelateInfo;
        int iHashCode3 = (iHashCode2 + (moreRelatedInfo == null ? 0 : moreRelatedInfo.hashCode())) * 31;
        List<RelatedItemTagInfo> list2 = this.relatedItemTagInfos;
        return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.cardType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletCardStruct(info=");
        sb.append(this.info);
        sb.append(", awemeList=");
        sb.append(this.awemeList);
        sb.append(", moreRelateInfo=");
        sb.append(this.moreRelateInfo);
        sb.append(", relatedItemTagInfos=");
        sb.append(this.relatedItemTagInfos);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final SeriesStructV2 getInfo() {
        return this.info;
    }

    public final MoreRelatedInfo getMoreRelateInfo() {
        return this.moreRelateInfo;
    }

    public final List<RelatedItemTagInfo> getRelatedItemTagInfos() {
        return this.relatedItemTagInfos;
    }

    public PlayletCardStruct() {
        this(null, new ArrayList(), null, null, 0);
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setInfo(SeriesStructV2 seriesStructV2) {
        this.info = seriesStructV2;
    }

    public final void setRelatedItemTagInfos(List<RelatedItemTagInfo> list) {
        this.relatedItemTagInfos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayletCardStruct(SeriesStructV2 seriesStructV2, List<? extends Aweme> list, MoreRelatedInfo moreRelatedInfo, List<RelatedItemTagInfo> list2, int i) {
        this.info = seriesStructV2;
        this.awemeList = list;
        this.moreRelateInfo = moreRelatedInfo;
        this.relatedItemTagInfos = list2;
        this.cardType = i;
    }
}
