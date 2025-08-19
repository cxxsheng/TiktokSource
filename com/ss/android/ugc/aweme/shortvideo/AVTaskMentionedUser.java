package com.ss.android.ugc.aweme.shortvideo;

import X.C0AHZ;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.AVTaskMentionedUser;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AVTaskMentionedUser implements Parcelable, Serializable {
    public static final C0AHZ CREATOR = new Parcelable.Creator<AVTaskMentionedUser>() { // from class: X.0AHZ
        @Override // android.os.Parcelable.Creator
        public final AVTaskMentionedUser[] newArray(int i) {
            return new AVTaskMentionedUser[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AVTaskMentionedUser createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AVTaskMentionedUser(parcel);
        }
    };

    @SerializedName("nickname")
    public final String nickname;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("uid")
    public final String userId;

    public final AVTaskMentionedUser copy(String str, String str2, String str3) {
        return new AVTaskMentionedUser(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVTaskMentionedUser)) {
            return false;
        }
        AVTaskMentionedUser aVTaskMentionedUser = (AVTaskMentionedUser) obj;
        return Intrinsics.areEqual(this.userId, aVTaskMentionedUser.userId) && Intrinsics.areEqual(this.secUid, aVTaskMentionedUser.secUid) && Intrinsics.areEqual(this.nickname, aVTaskMentionedUser.nickname);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickname;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVTaskMentionedUser(userId=");
        sb.append(this.userId);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", nickname=");
        sb.append(this.nickname);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUserId() {
        return this.userId;
    }

    public AVTaskMentionedUser() {
        this("", "", null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AVTaskMentionedUser(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.userId);
        parcel.writeString(this.secUid);
        parcel.writeString(this.nickname);
    }

    public AVTaskMentionedUser(String str, String str2, String str3) {
        this.userId = str;
        this.secUid = str2;
        this.nickname = str3;
    }
}
