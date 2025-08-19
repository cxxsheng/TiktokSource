package com.ss.android.ugc.aweme.feed.model.feedback;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackCategoryTag;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public final class DoubleColumnFeedbackPanelModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<DoubleColumnFeedbackPanelModel> CREATOR = new C445510HSg(DoubleColumnFeedbackPanelModel.class);

    @SerializedName("filter_words_category_details")
    public List<AdFeedbackCategoryTag> adFeedbackCategoryTags;

    @SerializedName("new_filter_words")
    public List<? extends AdFeedbackTag> adNewFeedbackTags;

    @SerializedName("report_filter_words")
    public List<AdFeedbackCategoryTag> reportCategoryTags;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.adNewFeedbackTags);
        parcel.writeTypedList(this.adFeedbackCategoryTags);
        parcel.writeTypedList(this.reportCategoryTags);
    }

    public DoubleColumnFeedbackPanelModel() {
    }

    public final List<AdFeedbackCategoryTag> getAdFeedbackCategoryTags() {
        return this.adFeedbackCategoryTags;
    }

    public final List<AdFeedbackTag> getAdNewFeedbackTags() {
        return this.adNewFeedbackTags;
    }

    public final List<AdFeedbackCategoryTag> getReportCategoryTags() {
        return this.reportCategoryTags;
    }

    public final void setAdFeedbackCategoryTags(List<AdFeedbackCategoryTag> list) {
        this.adFeedbackCategoryTags = list;
    }

    public final void setAdNewFeedbackTags(List<? extends AdFeedbackTag> list) {
        this.adNewFeedbackTags = list;
    }

    public final void setReportCategoryTags(List<AdFeedbackCategoryTag> list) {
        this.reportCategoryTags = list;
    }

    public DoubleColumnFeedbackPanelModel(Parcel parcel) {
        this.adNewFeedbackTags = parcel.createTypedArrayList(AdFeedbackTag.CREATOR);
        Parcelable.Creator<AdFeedbackCategoryTag> creator = AdFeedbackCategoryTag.CREATOR;
        this.adFeedbackCategoryTags = parcel.createTypedArrayList(creator);
        this.reportCategoryTags = parcel.createTypedArrayList(creator);
    }
}
