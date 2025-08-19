package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class Popup implements Serializable, Parcelable {
    public static final Parcelable.Creator<Popup> CREATOR = new C445510HSg(Popup.class);

    @SerializedName("subtitle")
    public String dialogContent;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String dialogTitle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dialogTitle);
        parcel.writeString(this.dialogContent);
    }

    public Popup() {
    }

    public final String getDialogContent() {
        return this.dialogContent;
    }

    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    public final boolean isValid() {
        String str;
        String str2 = this.dialogTitle;
        if (str2 == null || str2.length() == 0 || (str = this.dialogContent) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setDialogContent(String str) {
        this.dialogContent = str;
    }

    public final void setDialogTitle(String str) {
        this.dialogTitle = str;
    }

    public Popup(Parcel parcel) {
        this.dialogTitle = parcel.readString();
        this.dialogContent = parcel.readString();
    }
}
