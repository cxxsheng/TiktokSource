package com.ss.android.ugc.aweme.account.model;

import X.C799420VHl;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommonUserInfo implements Parcelable {
    public final String avatarUrl;
    public final String secUid;
    public final String userName;
    public static final C799420VHl Companion = new C799420VHl();
    public static final Parcelable.Creator<CommonUserInfo> CREATOR = new Parcelable.Creator<CommonUserInfo>() { // from class: X.0VHm
        @Override // android.os.Parcelable.Creator
        public final CommonUserInfo[] newArray(int i) {
            return new CommonUserInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommonUserInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CommonUserInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @JvmStatic
    public static final CommonUserInfo from(User user) {
        Companion.getClass();
        return C799420VHl.LIZ(user);
    }

    private Object[] getObjects() {
        return new Object[]{this.userName, this.avatarUrl, this.secUid};
    }

    public final CommonUserInfo copy(String userName, String avatarUrl, String secUid) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return new CommonUserInfo(userName, avatarUrl, secUid);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonUserInfo) {
            return CheckNpe.checkEqual(((CommonUserInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonUserInfo:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.userName);
        dest.writeString(this.avatarUrl);
        dest.writeString(this.secUid);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUserName() {
        return this.userName;
    }

    public CommonUserInfo() {
        this("", "", "");
    }

    @JvmStatic
    public static final CommonUserInfo defaultCommonUserInfo() {
        Companion.getClass();
        return new CommonUserInfo("", "", "");
    }

    public final boolean validate() {
        if (this.userName.length() > 0 && this.avatarUrl.length() > 0 && this.secUid.length() > 0) {
            return true;
        }
        return false;
    }

    public CommonUserInfo(String userName, String avatarUrl, String secUid) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.userName = userName;
        this.avatarUrl = avatarUrl;
        this.secUid = secUid;
    }
}
