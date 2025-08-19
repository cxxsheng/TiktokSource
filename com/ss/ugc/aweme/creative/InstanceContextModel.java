package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.InstanceContextModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class InstanceContextModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InstanceContextModel> CREATOR = new Parcelable.Creator<InstanceContextModel>() { // from class: X.0vnl
        @Override // android.os.Parcelable.Creator
        public final InstanceContextModel[] newArray(int i) {
            return new InstanceContextModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InstanceContextModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InstanceContextModel(parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("instance_id")
    public String instanceId;

    @SerializedName("sub_media_type")
    public int subMediaType;

    @SerializedName("zip_uri")
    public String zipUri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.zipUri);
        dest.writeString(this.instanceId);
        dest.writeInt(this.subMediaType);
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final int getSubMediaType() {
        return this.subMediaType;
    }

    public final String getZipUri() {
        return this.zipUri;
    }

    public InstanceContextModel() {
        this("", "", 0);
    }

    public final void setSubMediaType(int i) {
        this.subMediaType = i;
    }

    public final void setInstanceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.instanceId = str;
    }

    public final void setZipUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zipUri = str;
    }

    public InstanceContextModel(String zipUri, String instanceId, int i) {
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.zipUri = zipUri;
        this.instanceId = instanceId;
        this.subMediaType = i;
    }
}
