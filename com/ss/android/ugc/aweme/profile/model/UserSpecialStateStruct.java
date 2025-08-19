package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class UserSpecialStateStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserSpecialStateStruct> CREATOR = new C445510HSg(UserSpecialStateStruct.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("special_state")
    public int specialState;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.specialState);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
    }

    public UserSpecialStateStruct() {
    }

    public UserSpecialStateStruct(Parcel parcel) {
        this.specialState = parcel.readInt();
        this.title = parcel.readString();
        this.content = parcel.readString();
    }
}
