package com.ss.ugc.aweme.commerce;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.ugc.aweme.commerce.MicroApp;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class MicroApp implements Parcelable, Serializable {
    public static final Parcelable.Creator<MicroApp> CREATOR = new Parcelable.Creator<MicroApp>() { // from class: X.0TOr
        @Override // android.os.Parcelable.Creator
        public final MicroApp[] newArray(int i) {
            return new MicroApp[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MicroApp createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MicroApp(parcel.readString(), (MicroAppModel) parcel.readSerializable(), (OpenPlatformMicroAppExtraInfo) parcel.readSerializable());
        }
    };

    @SerializedName("micro_app_extra_info")
    public OpenPlatformMicroAppExtraInfo microAppExtraInfo;

    @SerializedName("micro_app_id")
    public String microAppId;

    @SerializedName("micro_app_model")
    public MicroAppModel microAppModel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.microAppId);
        dest.writeSerializable(this.microAppModel);
        dest.writeSerializable(this.microAppExtraInfo);
    }

    public final OpenPlatformMicroAppExtraInfo getMicroAppExtraInfo() {
        return this.microAppExtraInfo;
    }

    public final String getMicroAppId() {
        return this.microAppId;
    }

    public final MicroAppModel getMicroAppModel() {
        return this.microAppModel;
    }

    public MicroApp() {
        this(null, null, null);
    }

    public final void setMicroAppExtraInfo(OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
    }

    public final void setMicroAppId(String str) {
        this.microAppId = str;
    }

    public final void setMicroAppModel(MicroAppModel microAppModel) {
        this.microAppModel = microAppModel;
    }

    public MicroApp(String str, MicroAppModel microAppModel, OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo) {
        this.microAppId = str;
        this.microAppModel = microAppModel;
        this.microAppExtraInfo = openPlatformMicroAppExtraInfo;
    }
}
