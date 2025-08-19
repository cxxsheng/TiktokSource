package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C765410TtY;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniMiniAppModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataMicroAppData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreationDataMicroAppData implements MicroAppData {
    public static final Parcelable.Creator<CreationDataMicroAppData> CREATOR = new Parcelable.Creator<CreationDataMicroAppData>() { // from class: X.0TJl
        @Override // android.os.Parcelable.Creator
        public final CreationDataMicroAppData[] newArray(int i) {
            return new CreationDataMicroAppData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreationDataMicroAppData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreationDataMicroAppData((CreationData) parcel.readParcelable(CreationDataMicroAppData.class.getClassLoader()));
        }
    };
    public final CreationData creationData;
    public OpenPlatformMicroAppExtraInfo microAppExtraInfo;
    public String microAppId;
    public final InfiniMiniAppModel microAppModel$receiver;
    public final InfiniMiniAppModel miniAppShareBgm$receiver;
    public final InfiniMiniAppModel miniAppShareBgmStatusCode$receiver;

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

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public OpenPlatformMicroAppExtraInfo getMicroAppExtraInfo() {
        return this.microAppExtraInfo;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public String getMicroAppId() {
        return this.microAppId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public MicroAppModel getMicroAppModel() {
        return this.microAppModel$receiver.getMicroAppModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public AVMusic getMiniAppShareBgm() {
        return this.miniAppShareBgm$receiver.getMiniAppShareBgm();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public int getMiniAppShareBgmStatusCode() {
        return this.miniAppShareBgmStatusCode$receiver.getMiniAppShareBgmStatusCode();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMicroAppExtraInfo(OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMicroAppId(String str) {
        this.microAppId = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMicroAppModel(MicroAppModel microAppModel) {
        this.microAppModel$receiver.setMicroAppModel(microAppModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMiniAppShareBgm(AVMusic aVMusic) {
        this.miniAppShareBgm$receiver.setMiniAppShareBgm(aVMusic);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData
    public void setMiniAppShareBgmStatusCode(int i) {
        this.miniAppShareBgmStatusCode$receiver.setMiniAppShareBgmStatusCode(i);
    }

    public CreationDataMicroAppData(CreationData creationData) {
        String appId;
        OpenPlatformMicroAppExtraInfo microAppExtraInfo;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
        MicroAppModel microAppModel = creationData.getMiniAppModel().getMicroAppModel();
        if (microAppModel != null) {
            appId = microAppModel.getAppId();
        } else {
            appId = null;
        }
        this.microAppId = appId;
        this.microAppModel$receiver = creationData.getMiniAppModel();
        if (creationData.getMiniAppModel().getMicroAppExtraInfo() == null) {
            C765410TtY c765410TtY = OpenPlatformMicroAppExtraInfo.Companion;
            MicroAppModel microAppModel2 = creationData.getMiniAppModel().getMicroAppModel();
            c765410TtY.getClass();
            microAppExtraInfo = C765410TtY.LIZ(null, microAppModel2);
        } else {
            microAppExtraInfo = creationData.getMiniAppModel().getMicroAppExtraInfo();
        }
        this.microAppExtraInfo = microAppExtraInfo;
        this.miniAppShareBgm$receiver = creationData.getMiniAppModel();
        this.miniAppShareBgmStatusCode$receiver = creationData.getMiniAppModel();
    }
}
