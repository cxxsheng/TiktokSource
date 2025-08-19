package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes11.dex */
public class SocialModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SocialModel> CREATOR = new Parcelable.Creator<SocialModel>() { // from class: com.ss.android.ugc.aweme.shortvideo.model.SocialModel.1
        @Override // android.os.Parcelable.Creator
        public final SocialModel[] newArray(int i) {
            return new SocialModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SocialModel createFromParcel(Parcel parcel) {
            return new SocialModel(parcel);
        }
    };

    @SerializedName("friends")
    public List<String> friends;

    @SerializedName("rec_users")
    public List<String> recUsers;

    @SerializedName("recommend")
    public int recommend;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SocialModel() {
    }

    public String getFriends() {
        List<String> list = this.friends;
        if (list != null && !list.isEmpty()) {
            return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.friends);
        }
        return null;
    }

    public String getRecUsers() {
        List<String> list = this.recUsers;
        if (list != null && !list.isEmpty()) {
            return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.recUsers);
        }
        return null;
    }

    public SocialModel(Parcel parcel) {
        this.recommend = parcel.readInt();
        this.friends = parcel.createStringArrayList();
        this.recUsers = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.recommend);
        parcel.writeStringList(this.friends);
        parcel.writeStringList(this.recUsers);
    }
}
