package com.ss.android.ugc.aweme.account.model;

import X.C0VHI;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.model.ThirdPartyUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ThirdPartyUserInfo implements Parcelable {
    public final String avatarUrl;
    public final String userName;
    public static final C0VHI Companion = new C0VHI();
    public static final Parcelable.Creator<ThirdPartyUserInfo> CREATOR = new Parcelable.Creator<ThirdPartyUserInfo>() { // from class: X.0VHH
        @Override // android.os.Parcelable.Creator
        public final ThirdPartyUserInfo[] newArray(int i) {
            return new ThirdPartyUserInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ThirdPartyUserInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ThirdPartyUserInfo(parcel.readString(), parcel.readString());
        }
    };

    @JvmStatic
    public static final ThirdPartyUserInfo from(User user) {
        Companion.getClass();
        return C0VHI.LIZ(user);
    }

    private Object[] getObjects() {
        return new Object[]{this.userName, this.avatarUrl};
    }

    public final ThirdPartyUserInfo copy(String userName, String avatarUrl) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        return new ThirdPartyUserInfo(userName, avatarUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ThirdPartyUserInfo) {
            return CheckNpe.checkEqual(((ThirdPartyUserInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ThirdPartyUserInfo:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.userName);
        dest.writeString(this.avatarUrl);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getUserName() {
        return this.userName;
    }

    public ThirdPartyUserInfo() {
        this("", "");
    }

    public ThirdPartyUserInfo(String userName, String avatarUrl) {
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        this.userName = userName;
        this.avatarUrl = avatarUrl;
    }
}
