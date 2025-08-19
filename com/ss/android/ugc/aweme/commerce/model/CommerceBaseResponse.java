package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class CommerceBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CommerceBaseResponse> CREATOR = new C445510HSg(CommerceBaseResponse.class);

    @SerializedName("message")
    public String message;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.message);
        parcel.writeString(this.statusMsg);
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public CommerceBaseResponse() {
        this.message = "";
        this.statusMsg = "";
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public CommerceBaseResponse(Parcel parcel) {
        this.message = "";
        this.statusMsg = "";
        this.statusCode = parcel.readInt();
        this.message = parcel.readString();
        this.statusMsg = parcel.readString();
    }
}
