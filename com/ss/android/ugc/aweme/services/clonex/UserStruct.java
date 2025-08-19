package com.ss.android.ugc.aweme.services.clonex;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UserStruct implements Parcelable {
    public static final Parcelable.Creator<UserStruct> CREATOR = new Creator();
    public final UrlModel avatarThumb;
    public final int gender;
    public final String nickname;
    public final String secUid;
    public final String uid;

    /* loaded from: classes5.dex */
    public static final class Creator implements Parcelable.Creator<UserStruct> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserStruct(parcel.readString(), parcel.readInt(), parcel.readString(), (UrlModel) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UserStruct[] newArray(int i) {
            return new UserStruct[i];
        }
    }

    public final UserStruct copy(String uid, int i, String secUid, UrlModel urlModel, String nickname) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        return new UserStruct(uid, i, secUid, urlModel, nickname);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserStruct)) {
            return false;
        }
        UserStruct userStruct = (UserStruct) obj;
        return Intrinsics.areEqual(this.uid, userStruct.uid) && this.gender == userStruct.gender && Intrinsics.areEqual(this.secUid, userStruct.secUid) && Intrinsics.areEqual(this.avatarThumb, userStruct.avatarThumb) && Intrinsics.areEqual(this.nickname, userStruct.nickname);
    }

    public int hashCode() {
        int iHashCode = ((((this.uid.hashCode() * 31) + this.gender) * 31) + this.secUid.hashCode()) * 31;
        UrlModel urlModel = this.avatarThumb;
        return ((iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.nickname.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserStruct(uid=");
        sb.append(this.uid);
        sb.append(", gender=");
        sb.append(this.gender);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", avatarThumb=");
        sb.append(this.avatarThumb);
        sb.append(", nickname=");
        sb.append(this.nickname);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.uid);
        dest.writeInt(this.gender);
        dest.writeString(this.secUid);
        dest.writeSerializable(this.avatarThumb);
        dest.writeString(this.nickname);
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public UserStruct() {
        this("");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserStruct(String uid) {
        this(uid, 0, "", null, "");
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UserStruct(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String uid = user.getUid();
        uid = uid == null ? "" : uid;
        int i = 1;
        if (user.getGender() != 2) {
            if (user.getGender() == 1) {
                i = 0;
            } else {
                i = -1;
            }
        }
        String secUid = user.getSecUid();
        secUid = secUid == null ? "" : secUid;
        UrlModel avatarThumb = user.getAvatarThumb();
        String nickname = user.getNickname();
        this(uid, i, secUid, avatarThumb, nickname != null ? nickname : "");
    }

    public UserStruct(String uid, int i, String secUid, UrlModel urlModel, String nickname) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.uid = uid;
        this.gender = i;
        this.secUid = secUid;
        this.avatarThumb = urlModel;
        this.nickname = nickname;
    }
}
