package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreatorModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoCreatorModel> CREATOR = new Parcelable.Creator<CoCreatorModel>() { // from class: X.0Gnm
        @Override // android.os.Parcelable.Creator
        public final CoCreatorModel[] newArray(int i) {
            return new CoCreatorModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoCreatorModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoCreatorModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("role_id")
    public int roleId;

    @SerializedName("role_name")
    public String roleName;

    @SerializedName("user_avatar_json")
    public String userAvatarJson;

    @SerializedName("user_id")
    public String userId;

    public final CoCreatorModel copy(String userId, String nickName, String str, int i, String roleName) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        return new CoCreatorModel(userId, nickName, str, i, roleName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoCreatorModel)) {
            return false;
        }
        CoCreatorModel coCreatorModel = (CoCreatorModel) obj;
        return Intrinsics.areEqual(this.userId, coCreatorModel.userId) && Intrinsics.areEqual(this.nickName, coCreatorModel.nickName) && Intrinsics.areEqual(this.userAvatarJson, coCreatorModel.userAvatarJson) && this.roleId == coCreatorModel.roleId && Intrinsics.areEqual(this.roleName, coCreatorModel.roleName);
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.nickName.hashCode()) * 31;
        String str = this.userAvatarJson;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.roleId) * 31) + this.roleName.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoCreatorModel(userId=");
        sb.append(this.userId);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", userAvatarJson=");
        sb.append(this.userAvatarJson);
        sb.append(", roleId=");
        sb.append(this.roleId);
        sb.append(", roleName=");
        sb.append(this.roleName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.userId);
        dest.writeString(this.nickName);
        dest.writeString(this.userAvatarJson);
        dest.writeInt(this.roleId);
        dest.writeString(this.roleName);
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final int getRoleId() {
        return this.roleId;
    }

    public final String getRoleName() {
        return this.roleName;
    }

    public final String getUserAvatarJson() {
        return this.userAvatarJson;
    }

    public final String getUserId() {
        return this.userId;
    }

    public CoCreatorModel() {
        this("", "", null, 0, "");
    }

    public final void setRoleId(int i) {
        this.roleId = i;
    }

    public final void setUserAvatarJson(String str) {
        this.userAvatarJson = str;
    }

    public final void setNickName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setRoleName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roleName = str;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    public CoCreatorModel(String userId, String nickName, String str, int i, String roleName) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(roleName, "roleName");
        this.userId = userId;
        this.nickName = nickName;
        this.userAvatarJson = str;
        this.roleId = i;
        this.roleName = roleName;
    }
}
