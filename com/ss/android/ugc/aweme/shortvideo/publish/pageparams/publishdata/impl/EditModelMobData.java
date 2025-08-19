package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelMobData;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditModelMobData implements MobData {
    public static final Parcelable.Creator<EditModelMobData> CREATOR = new Parcelable.Creator<EditModelMobData>() { // from class: X.0Rze
        @Override // android.os.Parcelable.Creator
        public final EditModelMobData[] newArray(int i) {
            return new EditModelMobData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditModelMobData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditModelMobData((VideoPublishEditModel) parcel.readParcelable(EditModelMobData.class.getClassLoader()));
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

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public String getContentSource() {
        return VideoPublishEditModelExtKt.LJIJJ(this.editModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public String getContentType() {
        return VideoPublishEditModelExtKt.LJIL(this.editModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public int isMultiContent() {
        return MobUtilsKt.LJJJJLL(this.editModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData
    public EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.editModel.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    public EditModelMobData(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }
}
