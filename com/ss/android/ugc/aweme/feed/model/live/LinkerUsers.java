package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class LinkerUsers implements Serializable, Parcelable {
    public static final Parcelable.Creator<LinkerUsers> CREATOR = new C445510HSg(LinkerUsers.class);

    @SerializedName("count")
    public int count;

    @SerializedName("users_info")
    public List<User> usersInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.count);
        parcel.writeTypedList(this.usersInfo);
    }

    public LinkerUsers() {
    }

    public int getCount() {
        return this.count;
    }

    public List<User> getUsersInfo() {
        return this.usersInfo;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public void setUsersInfo(List<User> list) {
        this.usersInfo = list;
    }

    public LinkerUsers(Parcel parcel) {
        this.count = parcel.readInt();
        this.usersInfo = parcel.createTypedArrayList(User.CREATOR);
    }
}
