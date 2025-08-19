package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataMobData;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CreationDataMobData implements MobData {
    public static final Parcelable.Creator<CreationDataMobData> CREATOR = new Parcelable.Creator<CreationDataMobData>() { // from class: X.0Rzd
        @Override // android.os.Parcelable.Creator
        public final CreationDataMobData[] newArray(int i) {
            return new CreationDataMobData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreationDataMobData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreationDataMobData((CreationData) parcel.readParcelable(CreationDataMobData.class.getClassLoader()));
        }
    };
    public final CreationData creationData;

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

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public String getContentSource() {
        return CreationReviewerExtKt.LJJIJLIJ(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public String getContentType() {
        return CreationReviewerExtKt.LJJIL(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public int isMultiContent() {
        return MobUtilsKt.LJJJJZ(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.creationData.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    public CreationDataMobData(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
    }
}
