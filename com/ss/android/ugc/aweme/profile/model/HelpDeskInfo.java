package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class HelpDeskInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<HelpDeskInfo> CREATOR = new C445510HSg(HelpDeskInfo.class);

    @SerializedName("helpdesk_jump_url")
    public String helpDeskJumpUrl;

    @SerializedName("text_black")
    public String textBlack;

    @SerializedName("text_grey")
    public String textGrey;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.textBlack);
        parcel.writeString(this.textGrey);
        parcel.writeString(this.helpDeskJumpUrl);
    }

    public HelpDeskInfo() {
    }

    public String getHelpDeskJumpUrl() {
        return this.helpDeskJumpUrl;
    }

    public String getTextBlack() {
        return this.textBlack;
    }

    public String getTextGrey() {
        return this.textGrey;
    }

    public HelpDeskInfo(Parcel parcel) {
        this.textBlack = parcel.readString();
        this.textGrey = parcel.readString();
        this.helpDeskJumpUrl = parcel.readString();
    }
}
