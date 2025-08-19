package com.ss.android.ugc.aweme.photo.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.photo.publish.UserStatusInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class UserStatusInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<UserStatusInfo> CREATOR = new Parcelable.Creator<UserStatusInfo>() { // from class: X.0zyK
        @Override // android.os.Parcelable.Creator
        public final UserStatusInfo[] newArray(int i) {
            return new UserStatusInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UserStatusInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserStatusInfo(parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("user_list")
    public String userList;

    @SerializedName("user_status")
    public int userStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.userStatus);
        dest.writeString(this.userList);
    }

    public final String getUserList() {
        return this.userList;
    }

    public final int getUserStatus() {
        return this.userStatus;
    }

    public UserStatusInfo() {
        this(0, null);
    }

    public final void setUserList(String str) {
        this.userList = str;
    }

    public final void setUserStatus(int i) {
        this.userStatus = i;
    }

    public UserStatusInfo(int i, String str) {
        this.userStatus = i;
        this.userList = str;
    }
}
