package com.ss.android.ugc.aweme.social.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.model.Permission;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Permission implements Parcelable, Serializable {
    public static final Parcelable.Creator<Permission> CREATOR = new Parcelable.Creator<Permission>() { // from class: X.0L7T
        @Override // android.os.Parcelable.Creator
        public final Permission[] newArray(int i) {
            return new Permission[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Permission createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new Permission();
        }
    };

    @SerializedName("part_see_user_list")
    public List<User> partSeeUserList;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<User> getPartSeeUserList() {
        return this.partSeeUserList;
    }

    public final int getType() {
        return this.type;
    }

    public final void setPartSeeUserList(List<User> list) {
        this.partSeeUserList = list;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
