package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelHotSpotData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditModelHotSpotData implements HotSpotData {
    public static final Parcelable.Creator<EditModelHotSpotData> CREATOR = new Parcelable.Creator<EditModelHotSpotData>() { // from class: X.0TKq
        @Override // android.os.Parcelable.Creator
        public final EditModelHotSpotData[] newArray(int i) {
            return new EditModelHotSpotData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditModelHotSpotData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditModelHotSpotData((VideoPublishEditModel) parcel.readParcelable(EditModelHotSpotData.class.getClassLoader()));
        }
    };
    public final VideoPublishEditModel editModel;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editModel, i);
    }

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getContributionHotSpot() {
        return this.editModel.contributionHotSpot;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getHotSpotSentence() {
        return this.editModel.hotSpotSentence;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getHotSpotTag() {
        return this.editModel.hotSpotTag;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getSentenceId() {
        return this.editModel.sentenceId;
    }

    public void setContributionHotSpot(String str) {
        this.editModel.contributionHotSpot = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public void setHotSpotSentence(String str) {
        this.editModel.hotSpotSentence = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public void setHotSpotTag(String str) {
        this.editModel.hotSpotTag = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public void setSentenceId(String str) {
        this.editModel.sentenceId = str;
    }

    public EditModelHotSpotData(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }
}
