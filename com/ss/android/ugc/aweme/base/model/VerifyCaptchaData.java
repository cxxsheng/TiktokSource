package com.ss.android.ugc.aweme.base.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes14.dex */
public class VerifyCaptchaData implements Serializable, Parcelable {
    public static final Parcelable.Creator<VerifyCaptchaData> CREATOR = new C445510HSg(VerifyCaptchaData.class);

    @SerializedName("captcha")
    public String captcha;

    @SerializedName("desc_url")
    public String desc_url;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("error_code")
    public int error_code;

    @SerializedName("verify_center_decision_conf")
    public String verify_center_decision_conf;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.captcha);
        parcel.writeString(this.desc_url);
        parcel.writeString(this.description);
        parcel.writeInt(this.error_code);
        parcel.writeString(this.verify_center_decision_conf);
    }

    public VerifyCaptchaData() {
    }

    public VerifyCaptchaData(Parcel parcel) {
        this.captcha = parcel.readString();
        this.desc_url = parcel.readString();
        this.description = parcel.readString();
        this.error_code = parcel.readInt();
        this.verify_center_decision_conf = parcel.readString();
    }
}
