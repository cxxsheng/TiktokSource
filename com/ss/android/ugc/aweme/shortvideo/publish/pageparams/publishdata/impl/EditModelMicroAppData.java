package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C765410TtY;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelMicroAppData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditModelMicroAppData implements MicroAppData {
    public static final Parcelable.Creator<EditModelMicroAppData> CREATOR = new Parcelable.Creator<EditModelMicroAppData>() { // from class: X.0TIP
        @Override // android.os.Parcelable.Creator
        public final EditModelMicroAppData[] newArray(int i) {
            return new EditModelMicroAppData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditModelMicroAppData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditModelMicroAppData((VideoPublishEditModel) parcel.readParcelable(EditModelMicroAppData.class.getClassLoader()));
        }
    };
    public final VideoPublishEditModel editModel;
    public OpenPlatformMicroAppExtraInfo microAppExtraInfo;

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

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public OpenPlatformMicroAppExtraInfo getMicroAppExtraInfo() {
        return this.microAppExtraInfo;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public String getMicroAppId() {
        return this.editModel.microAppId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public MicroAppModel getMicroAppModel() {
        return this.editModel.microAppModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public AVMusic getMiniAppShareBgm() {
        return this.editModel.miniAppShareBgm;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public int getMiniAppShareBgmStatusCode() {
        return this.editModel.miniAppShareBgmStatusCode;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMicroAppExtraInfo(OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMicroAppId(String str) {
        this.editModel.microAppId = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMicroAppModel(MicroAppModel microAppModel) {
        this.editModel.microAppModel = microAppModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMiniAppShareBgm(AVMusic aVMusic) {
        this.editModel.miniAppShareBgm = aVMusic;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMiniAppShareBgmStatusCode(int i) {
        this.editModel.miniAppShareBgmStatusCode = i;
    }

    public EditModelMicroAppData(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
        OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfoLIZ = editModel.microAppExtraInfo;
        if (openPlatformMicroAppExtraInfoLIZ == null) {
            C765410TtY c765410TtY = OpenPlatformMicroAppExtraInfo.Companion;
            MicroAppModel microAppModel = editModel.microAppModel;
            c765410TtY.getClass();
            openPlatformMicroAppExtraInfoLIZ = C765410TtY.LIZ(null, microAppModel);
        }
        this.microAppExtraInfo = openPlatformMicroAppExtraInfoLIZ;
    }
}
