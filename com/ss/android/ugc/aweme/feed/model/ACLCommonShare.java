package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public class ACLCommonShare implements Serializable, Parcelable {

    @SerializedName("code")
    public int code;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("toast_msg")
    public String toastMsg;
    public static final Parcelable.Creator<ACLCommonShare> CREATOR = new C445510HSg(ACLCommonShare.class);
    public static final ProtoAdapter<ACLCommonShare> ADAPTER = new ProtobufACLCommonStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
        parcel.writeInt(this.showType);
        parcel.writeString(this.toastMsg);
        parcel.writeString(this.extra);
    }

    public int getCode() {
        return this.code;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getShowType() {
        return this.showType;
    }

    public String getToastMsg() {
        return this.toastMsg;
    }

    public ACLCommonShare() {
        this.showType = 2;
        this.toastMsg = "";
        this.extra = "";
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public void setToastMsg(String str) {
        this.toastMsg = str;
    }

    public ACLCommonShare(Parcel parcel) {
        this.showType = 2;
        this.toastMsg = "";
        this.extra = "";
        this.code = parcel.readInt();
        this.showType = parcel.readInt();
        this.toastMsg = parcel.readString();
        this.extra = parcel.readString();
    }
}
