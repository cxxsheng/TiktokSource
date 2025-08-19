package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.PermissionType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Permission implements Parcelable, Serializable {
    public static final Parcelable.Creator<Permission> CREATOR = new Parcelable.Creator<Permission>() { // from class: X.0KVy
        @Override // android.os.Parcelable.Creator
        public final Permission[] newArray(int i) {
            return new Permission[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Permission createFromParcel(Parcel parcel) {
            PermissionType permissionTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                permissionTypeValueOf = null;
            } else {
                permissionTypeValueOf = PermissionType.valueOf(parcel.readString());
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(Permission.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(Permission.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new Permission(permissionTypeValueOf, arrayList, arrayList2, boolValueOf);
        }
    };

    @SerializedName("allow_recommend")
    public Boolean allowRecommend;

    @SerializedName("exclude_user_list")
    public List<User> excludeUserList;

    @SerializedName("part_see_user_list")
    public List<User> partSeeUserList;

    @SerializedName("type")
    public PermissionType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        PermissionType permissionType = this.type;
        if (permissionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(permissionType.name());
        }
        List<User> list = this.excludeUserList;
        dest.writeInt(list.size());
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        List<User> list2 = this.partSeeUserList;
        dest.writeInt(list2.size());
        Iterator<User> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        Boolean bool = this.allowRecommend;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAllowRecommend() {
        return this.allowRecommend;
    }

    public final List<User> getExcludeUserList() {
        return this.excludeUserList;
    }

    public final List<User> getPartSeeUserList() {
        return this.partSeeUserList;
    }

    public final PermissionType getType() {
        return this.type;
    }

    public Permission() {
        this(PermissionType.Public, new ArrayList(), new ArrayList(), null);
    }

    public final void setAllowRecommend(Boolean bool) {
        this.allowRecommend = bool;
    }

    public final void setType(PermissionType permissionType) {
        this.type = permissionType;
    }

    public final void setExcludeUserList(List<User> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.excludeUserList = list;
    }

    public final void setPartSeeUserList(List<User> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partSeeUserList = list;
    }

    public Permission(PermissionType permissionType, List<User> excludeUserList, List<User> partSeeUserList, Boolean bool) {
        Intrinsics.checkNotNullParameter(excludeUserList, "excludeUserList");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        this.type = permissionType;
        this.excludeUserList = excludeUserList;
        this.partSeeUserList = partSeeUserList;
        this.allowRecommend = bool;
    }
}
