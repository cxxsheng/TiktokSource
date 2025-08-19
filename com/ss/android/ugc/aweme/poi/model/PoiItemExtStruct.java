package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PoiItemExtStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiItemExtStruct> CREATOR = new C445510HSg(PoiItemExtStruct.class);

    @SerializedName("anchor_comment")
    public final PoiAnchorCommentStruct anchorComment;

    @SerializedName("anchor_guide")
    public PoiAnchorGuideStruct anchorGuideStruct;

    @SerializedName("anchor_suffix")
    public PoiAnchorSuffixStruct anchorSuffixStruct;

    @SerializedName("behavior")
    public final AnchorBehavior behavior;

    @SerializedName("poi_detail_explore_url")
    public String detailExploreUrl;

    @SerializedName("anchor_info")
    public final PoiItemAnchorInfo poiItemAnchorInfo;

    @SerializedName("spu_card_extend_time")
    public final long spuCardExtendTime;

    @SerializedName("spu_card_lynx_url")
    public final String spuCardLynxUrl;

    @SerializedName("sub_type")
    public String subType;

    public final PoiItemExtStruct copy(PoiAnchorGuideStruct poiAnchorGuideStruct, PoiAnchorSuffixStruct poiAnchorSuffixStruct, String str, String str2, PoiItemAnchorInfo poiItemAnchorInfo, PoiAnchorCommentStruct poiAnchorCommentStruct, AnchorBehavior anchorBehavior, long j, String str3) {
        return new PoiItemExtStruct(poiAnchorGuideStruct, poiAnchorSuffixStruct, str, str2, poiItemAnchorInfo, poiAnchorCommentStruct, anchorBehavior, j, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiItemExtStruct)) {
            return false;
        }
        PoiItemExtStruct poiItemExtStruct = (PoiItemExtStruct) obj;
        return Intrinsics.areEqual(this.anchorGuideStruct, poiItemExtStruct.anchorGuideStruct) && Intrinsics.areEqual(this.anchorSuffixStruct, poiItemExtStruct.anchorSuffixStruct) && Intrinsics.areEqual(this.detailExploreUrl, poiItemExtStruct.detailExploreUrl) && Intrinsics.areEqual(this.subType, poiItemExtStruct.subType) && Intrinsics.areEqual(this.poiItemAnchorInfo, poiItemExtStruct.poiItemAnchorInfo) && Intrinsics.areEqual(this.anchorComment, poiItemExtStruct.anchorComment) && Intrinsics.areEqual(this.behavior, poiItemExtStruct.behavior) && this.spuCardExtendTime == poiItemExtStruct.spuCardExtendTime && Intrinsics.areEqual(this.spuCardLynxUrl, poiItemExtStruct.spuCardLynxUrl);
    }

    public int hashCode() {
        PoiAnchorGuideStruct poiAnchorGuideStruct = this.anchorGuideStruct;
        int iHashCode = (poiAnchorGuideStruct == null ? 0 : poiAnchorGuideStruct.hashCode()) * 31;
        PoiAnchorSuffixStruct poiAnchorSuffixStruct = this.anchorSuffixStruct;
        int iHashCode2 = (iHashCode + (poiAnchorSuffixStruct == null ? 0 : poiAnchorSuffixStruct.hashCode())) * 31;
        String str = this.detailExploreUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PoiItemAnchorInfo poiItemAnchorInfo = this.poiItemAnchorInfo;
        int iHashCode5 = (iHashCode4 + (poiItemAnchorInfo == null ? 0 : poiItemAnchorInfo.hashCode())) * 31;
        PoiAnchorCommentStruct poiAnchorCommentStruct = this.anchorComment;
        int iHashCode6 = (iHashCode5 + (poiAnchorCommentStruct == null ? 0 : poiAnchorCommentStruct.hashCode())) * 31;
        AnchorBehavior anchorBehavior = this.behavior;
        int iHashCode7 = anchorBehavior == null ? 0 : anchorBehavior.hashCode();
        long j = this.spuCardExtendTime;
        int i = (((iHashCode6 + iHashCode7) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.spuCardLynxUrl;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiItemExtStruct(anchorGuideStruct=");
        sb.append(this.anchorGuideStruct);
        sb.append(", anchorSuffixStruct=");
        sb.append(this.anchorSuffixStruct);
        sb.append(", detailExploreUrl=");
        sb.append(this.detailExploreUrl);
        sb.append(", subType=");
        sb.append(this.subType);
        sb.append(", poiItemAnchorInfo=");
        sb.append(this.poiItemAnchorInfo);
        sb.append(", anchorComment=");
        sb.append(this.anchorComment);
        sb.append(", behavior=");
        sb.append(this.behavior);
        sb.append(", spuCardExtendTime=");
        sb.append(this.spuCardExtendTime);
        sb.append(", spuCardLynxUrl=");
        sb.append(this.spuCardLynxUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.anchorGuideStruct, i);
        parcel.writeParcelable(this.anchorSuffixStruct, i);
        parcel.writeString(this.detailExploreUrl);
        parcel.writeString(this.subType);
        parcel.writeParcelable(this.poiItemAnchorInfo, i);
        parcel.writeParcelable(this.anchorComment, i);
        parcel.writeParcelable(this.behavior, i);
        parcel.writeLong(this.spuCardExtendTime);
        parcel.writeString(this.spuCardLynxUrl);
    }

    public final PoiAnchorCommentStruct getAnchorComment() {
        return this.anchorComment;
    }

    public final PoiAnchorGuideStruct getAnchorGuideStruct() {
        return this.anchorGuideStruct;
    }

    public final PoiAnchorSuffixStruct getAnchorSuffixStruct() {
        return this.anchorSuffixStruct;
    }

    public final AnchorBehavior getBehavior() {
        return this.behavior;
    }

    public final String getDetailExploreUrl() {
        return this.detailExploreUrl;
    }

    public final PoiItemAnchorInfo getPoiItemAnchorInfo() {
        return this.poiItemAnchorInfo;
    }

    public final long getSpuCardExtendTime() {
        return this.spuCardExtendTime;
    }

    public final String getSpuCardLynxUrl() {
        return this.spuCardLynxUrl;
    }

    public final String getSubType() {
        return this.subType;
    }

    public PoiItemExtStruct() {
        this(null, null, "", "", null, null, null, 0L, "");
    }

    public final void setAnchorGuideStruct(PoiAnchorGuideStruct poiAnchorGuideStruct) {
        this.anchorGuideStruct = poiAnchorGuideStruct;
    }

    public final void setAnchorSuffixStruct(PoiAnchorSuffixStruct poiAnchorSuffixStruct) {
        this.anchorSuffixStruct = poiAnchorSuffixStruct;
    }

    public final void setDetailExploreUrl(String str) {
        this.detailExploreUrl = str;
    }

    public final void setSubType(String str) {
        this.subType = str;
    }

    public PoiItemExtStruct(Parcel parcel) {
        this(null, null, "", "", null, null, null, 0L, "");
        this.anchorGuideStruct = (PoiAnchorGuideStruct) parcel.readParcelable(PoiAnchorGuideStruct.class.getClassLoader());
        this.anchorSuffixStruct = (PoiAnchorSuffixStruct) parcel.readParcelable(PoiAnchorSuffixStruct.class.getClassLoader());
        this.detailExploreUrl = parcel.readString();
        this.subType = parcel.readString();
        this.poiItemAnchorInfo = (PoiItemAnchorInfo) parcel.readParcelable(PoiItemAnchorInfo.class.getClassLoader());
        this.anchorComment = (PoiAnchorCommentStruct) parcel.readParcelable(PoiAnchorCommentStruct.class.getClassLoader());
        this.behavior = (AnchorBehavior) parcel.readParcelable(AnchorBehavior.class.getClassLoader());
        this.spuCardExtendTime = parcel.readLong();
        this.spuCardLynxUrl = parcel.readString();
    }

    public PoiItemExtStruct(PoiAnchorGuideStruct poiAnchorGuideStruct, PoiAnchorSuffixStruct poiAnchorSuffixStruct, String str, String str2, PoiItemAnchorInfo poiItemAnchorInfo, PoiAnchorCommentStruct poiAnchorCommentStruct, AnchorBehavior anchorBehavior, long j, String str3) {
        this.anchorGuideStruct = poiAnchorGuideStruct;
        this.anchorSuffixStruct = poiAnchorSuffixStruct;
        this.detailExploreUrl = str;
        this.subType = str2;
        this.poiItemAnchorInfo = poiItemAnchorInfo;
        this.anchorComment = poiAnchorCommentStruct;
        this.behavior = anchorBehavior;
        this.spuCardExtendTime = j;
        this.spuCardLynxUrl = str3;
    }
}
