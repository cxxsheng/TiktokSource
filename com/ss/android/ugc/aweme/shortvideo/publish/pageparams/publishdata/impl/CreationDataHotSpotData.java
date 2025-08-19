package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.HotSpotModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataHotSpotData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreationDataHotSpotData implements HotSpotData {
    public static final Parcelable.Creator<CreationDataHotSpotData> CREATOR = new Parcelable.Creator<CreationDataHotSpotData>() { // from class: X.0TKp
        @Override // android.os.Parcelable.Creator
        public final CreationDataHotSpotData[] newArray(int i) {
            return new CreationDataHotSpotData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreationDataHotSpotData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreationDataHotSpotData((CreationData) parcel.readParcelable(CreationDataHotSpotData.class.getClassLoader()));
        }
    };
    public final HotSpotModel contributionHotSpot$receiver;
    public final CreationData creationData;
    public final HotSpotModel hotSpotSentence$receiver;
    public final HotSpotModel hotSpotTag$receiver;
    public final HotSpotModel sentenceId$receiver;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getContributionHotSpot() {
        return this.contributionHotSpot$receiver.getContributionHotSpot();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getHotSpotSentence() {
        return this.hotSpotSentence$receiver.getHotSpotSentence();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getHotSpotTag() {
        return this.hotSpotTag$receiver.getHotSpotTag();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public String getSentenceId() {
        return this.sentenceId$receiver.getSentenceId();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public void setHotSpotSentence(String str) {
        this.hotSpotSentence$receiver.setHotSpotSentence(str);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public void setHotSpotTag(String str) {
        this.hotSpotTag$receiver.setHotSpotTag(str);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData
    public void setSentenceId(String str) {
        this.sentenceId$receiver.setSentenceId(str);
    }

    public CreationDataHotSpotData(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
        this.hotSpotTag$receiver = creationData.getHotSpotModel();
        this.hotSpotSentence$receiver = creationData.getHotSpotModel();
        this.sentenceId$receiver = creationData.getHotSpotModel();
        this.contributionHotSpot$receiver = creationData.getHotSpotModel();
    }
}
