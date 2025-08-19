package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackCoverModel;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackCoverModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniPackCoverModel> CREATOR = new Parcelable.Creator<InfiniPackCoverModel>() { // from class: X.0T8m
        @Override // android.os.Parcelable.Creator
        public final InfiniPackCoverModel[] newArray(int i) {
            return new InfiniPackCoverModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPackCoverModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            CoverClipParams coverClipParams = (CoverClipParams) parcel.readParcelable(InfiniPackCoverModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new InfiniPackCoverModel(coverClipParams, z, string, z2, i, string2, string3, z3, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, z4);
        }
    };

    @SuppressSaveToDraft
    public String coverTimestamp;

    @CCG(draftName = "enter_cover_edit_from_slides", owner = "fanxiafei")
    public boolean enterCoverEditFromSlides;

    @CCG(draftName = "enter_from", owner = "fanxiafei")
    public String enterFrom;

    @SuppressSaveToDraft
    public boolean isPicAdjust;

    @SuppressSaveToDraft
    public boolean isRecommendPic;

    @SuppressSaveToDraft
    public boolean isRecommendText;

    @CCG(draftName = "pick_frame_info", owner = "fanxiafei")
    public CoverClipParams pickFrameInfo;

    @SuppressSaveToDraft
    public int recommendCoverIndex;

    @SuppressSaveToDraft
    public List<String> recommendTextContent;

    @SuppressSaveToDraft
    public List<String> textListIds;

    @SuppressSaveToDraft
    public String videoCoverSource;

    public final InfiniPackCoverModel copy(CoverClipParams coverClipParams, boolean z, String str, boolean z2, int i, String coverTimestamp, String videoCoverSource, boolean z3, List<String> recommendTextContent, List<String> textListIds, boolean z4) {
        Intrinsics.checkNotNullParameter(coverTimestamp, "coverTimestamp");
        Intrinsics.checkNotNullParameter(videoCoverSource, "videoCoverSource");
        Intrinsics.checkNotNullParameter(recommendTextContent, "recommendTextContent");
        Intrinsics.checkNotNullParameter(textListIds, "textListIds");
        return new InfiniPackCoverModel(coverClipParams, z, str, z2, i, coverTimestamp, videoCoverSource, z3, recommendTextContent, textListIds, z4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPackCoverModel)) {
            return false;
        }
        InfiniPackCoverModel infiniPackCoverModel = (InfiniPackCoverModel) obj;
        return Intrinsics.areEqual(this.pickFrameInfo, infiniPackCoverModel.pickFrameInfo) && this.enterCoverEditFromSlides == infiniPackCoverModel.enterCoverEditFromSlides && Intrinsics.areEqual(this.enterFrom, infiniPackCoverModel.enterFrom) && this.isPicAdjust == infiniPackCoverModel.isPicAdjust && this.recommendCoverIndex == infiniPackCoverModel.recommendCoverIndex && Intrinsics.areEqual(this.coverTimestamp, infiniPackCoverModel.coverTimestamp) && Intrinsics.areEqual(this.videoCoverSource, infiniPackCoverModel.videoCoverSource) && this.isRecommendText == infiniPackCoverModel.isRecommendText && Intrinsics.areEqual(this.recommendTextContent, infiniPackCoverModel.recommendTextContent) && Intrinsics.areEqual(this.textListIds, infiniPackCoverModel.textListIds) && this.isRecommendPic == infiniPackCoverModel.isRecommendPic;
    }

    public int hashCode() {
        CoverClipParams coverClipParams = this.pickFrameInfo;
        int iHashCode = (((coverClipParams == null ? 0 : coverClipParams.hashCode()) * 31) + (this.enterCoverEditFromSlides ? 1231 : 1237)) * 31;
        String str = this.enterFrom;
        return ((((((((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.isPicAdjust ? 1231 : 1237)) * 31) + this.recommendCoverIndex) * 31) + this.coverTimestamp.hashCode()) * 31) + this.videoCoverSource.hashCode()) * 31) + (this.isRecommendText ? 1231 : 1237)) * 31) + this.recommendTextContent.hashCode()) * 31) + this.textListIds.hashCode()) * 31) + (this.isRecommendPic ? 1231 : 1237);
    }

    public String toString() {
        return "InfiniPackCoverModel(pickFrameInfo=" + this.pickFrameInfo + ", enterCoverEditFromSlides=" + this.enterCoverEditFromSlides + ", enterFrom=" + this.enterFrom + ", isPicAdjust=" + this.isPicAdjust + ", recommendCoverIndex=" + this.recommendCoverIndex + ", coverTimestamp=" + this.coverTimestamp + ", videoCoverSource=" + this.videoCoverSource + ", isRecommendText=" + this.isRecommendText + ", recommendTextContent=" + this.recommendTextContent + ", textListIds=" + this.textListIds + ", isRecommendPic=" + this.isRecommendPic + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.pickFrameInfo, i);
        dest.writeInt(this.enterCoverEditFromSlides ? 1 : 0);
        dest.writeString(this.enterFrom);
        dest.writeInt(this.isPicAdjust ? 1 : 0);
        dest.writeInt(this.recommendCoverIndex);
        dest.writeString(this.coverTimestamp);
        dest.writeString(this.videoCoverSource);
        dest.writeInt(this.isRecommendText ? 1 : 0);
        dest.writeStringList(this.recommendTextContent);
        dest.writeStringList(this.textListIds);
        dest.writeInt(this.isRecommendPic ? 1 : 0);
    }

    public final String getCoverTimestamp() {
        return this.coverTimestamp;
    }

    public final boolean getEnterCoverEditFromSlides() {
        return this.enterCoverEditFromSlides;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final CoverClipParams getPickFrameInfo() {
        return this.pickFrameInfo;
    }

    public final int getRecommendCoverIndex() {
        return this.recommendCoverIndex;
    }

    public final List<String> getRecommendTextContent() {
        return this.recommendTextContent;
    }

    public final List<String> getTextListIds() {
        return this.textListIds;
    }

    public final String getVideoCoverSource() {
        return this.videoCoverSource;
    }

    public final boolean isPicAdjust() {
        return this.isPicAdjust;
    }

    public final boolean isRecommendPic() {
        return this.isRecommendPic;
    }

    public final boolean isRecommendText() {
        return this.isRecommendText;
    }

    public InfiniPackCoverModel() {
        this(null, false, null, false, -1, "", "", false, new ArrayList(), new ArrayList(), false);
    }

    public final void setEnterCoverEditFromSlides(boolean z) {
        this.enterCoverEditFromSlides = z;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setPicAdjust(boolean z) {
        this.isPicAdjust = z;
    }

    public final void setPickFrameInfo(CoverClipParams coverClipParams) {
        this.pickFrameInfo = coverClipParams;
    }

    public final void setRecommendCoverIndex(int i) {
        this.recommendCoverIndex = i;
    }

    public final void setRecommendPic(boolean z) {
        this.isRecommendPic = z;
    }

    public final void setRecommendText(boolean z) {
        this.isRecommendText = z;
    }

    public final void setCoverTimestamp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverTimestamp = str;
    }

    public final void setRecommendTextContent(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recommendTextContent = list;
    }

    public final void setTextListIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textListIds = list;
    }

    public final void setVideoCoverSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoCoverSource = str;
    }

    public InfiniPackCoverModel(CoverClipParams coverClipParams, boolean z, String str, boolean z2, int i, String coverTimestamp, String videoCoverSource, boolean z3, List<String> recommendTextContent, List<String> textListIds, boolean z4) {
        Intrinsics.checkNotNullParameter(coverTimestamp, "coverTimestamp");
        Intrinsics.checkNotNullParameter(videoCoverSource, "videoCoverSource");
        Intrinsics.checkNotNullParameter(recommendTextContent, "recommendTextContent");
        Intrinsics.checkNotNullParameter(textListIds, "textListIds");
        this.pickFrameInfo = coverClipParams;
        this.enterCoverEditFromSlides = z;
        this.enterFrom = str;
        this.isPicAdjust = z2;
        this.recommendCoverIndex = i;
        this.coverTimestamp = coverTimestamp;
        this.videoCoverSource = videoCoverSource;
        this.isRecommendText = z3;
        this.recommendTextContent = recommendTextContent;
        this.textListIds = textListIds;
        this.isRecommendPic = z4;
    }
}
