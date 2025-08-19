package com.ss.android.ugc.aweme.search.caption;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public class LinkMatch implements Serializable, Parcelable {

    @SerializedName("caption_anchor")
    public CaptionAnchor captionAnchor;

    @SerializedName("caption_info")
    public CaptionInfo captionInfo;
    public transient boolean consumed;

    @SerializedName("match_info")
    public List<MatchInfo> matchInfoList;

    @SerializedName("query_limit")
    public int queryLimit;

    @SerializedName("total_limit")
    public int totalLimit;
    public static final Parcelable.Creator<LinkMatch> CREATOR = new C445510HSg(LinkMatch.class);
    public static final ProtoAdapter<LinkMatch> ADAPTER = new ProtobufLinkMatchStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.totalLimit);
        parcel.writeInt(this.queryLimit);
        parcel.writeTypedList(this.matchInfoList);
        parcel.writeParcelable(this.captionInfo, i);
        parcel.writeParcelable(this.captionAnchor, i);
    }

    public LinkMatch() {
    }

    public CaptionAnchor getCaptionAnchor() {
        return this.captionAnchor;
    }

    public CaptionInfo getCaptionInfo() {
        return this.captionInfo;
    }

    public List<MatchInfo> getMatchInfoList() {
        return this.matchInfoList;
    }

    public int getQueryLimit() {
        return this.queryLimit;
    }

    public int getTotalLimit() {
        return this.totalLimit;
    }

    public void setCaptionAnchor(CaptionAnchor captionAnchor) {
        this.captionAnchor = captionAnchor;
    }

    public void setCaptionInfo(CaptionInfo captionInfo) {
        this.captionInfo = captionInfo;
    }

    public void setMatchInfoList(List<MatchInfo> list) {
        this.matchInfoList = list;
    }

    public void setQueryLimit(int i) {
        this.queryLimit = i;
    }

    public void setTotalLimit(int i) {
        this.totalLimit = i;
    }

    public LinkMatch(Parcel parcel) {
        this.totalLimit = parcel.readInt();
        this.queryLimit = parcel.readInt();
        this.matchInfoList = parcel.createTypedArrayList(MatchInfo.CREATOR);
        this.captionInfo = (CaptionInfo) parcel.readParcelable(CaptionInfo.class.getClassLoader());
        this.captionAnchor = (CaptionAnchor) parcel.readParcelable(CaptionAnchor.class.getClassLoader());
    }
}
