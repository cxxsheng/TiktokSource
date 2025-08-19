package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class AwemeACLShare implements Serializable, Parcelable {

    @SerializedName("download_general")
    public ACLCommonShare downloadGeneral;

    @SerializedName("download_mask_panel")
    public ACLCommonShare downloadMaskPanel;

    @SerializedName("download_share_panel")
    public ACLCommonShare downloadSharePanel;
    public static final Parcelable.Creator<AwemeACLShare> CREATOR = new C445510HSg(AwemeACLShare.class);
    public static final ProtoAdapter<AwemeACLShare> ADAPTER = new ProtobufAwemeACLStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.downloadGeneral, i);
        parcel.writeParcelable(this.downloadMaskPanel, i);
        parcel.writeParcelable(this.downloadSharePanel, i);
    }

    public AwemeACLShare() {
    }

    public ACLCommonShare getDownloadGeneral() {
        return this.downloadGeneral;
    }

    public ACLCommonShare getDownloadMaskPanel() {
        return this.downloadMaskPanel;
    }

    public ACLCommonShare getDownloadSharePanel() {
        return this.downloadSharePanel;
    }

    public void setDownloadGeneral(ACLCommonShare aCLCommonShare) {
        this.downloadGeneral = aCLCommonShare;
    }

    public void setDownloadMaskPanel(ACLCommonShare aCLCommonShare) {
        this.downloadMaskPanel = aCLCommonShare;
    }

    public void setDownloadSharePanel(ACLCommonShare aCLCommonShare) {
        this.downloadSharePanel = aCLCommonShare;
    }

    public AwemeACLShare(Parcel parcel) {
        this.downloadGeneral = (ACLCommonShare) parcel.readParcelable(ACLCommonShare.class.getClassLoader());
        this.downloadMaskPanel = (ACLCommonShare) parcel.readParcelable(ACLCommonShare.class.getClassLoader());
        this.downloadSharePanel = (ACLCommonShare) parcel.readParcelable(ACLCommonShare.class.getClassLoader());
    }
}
