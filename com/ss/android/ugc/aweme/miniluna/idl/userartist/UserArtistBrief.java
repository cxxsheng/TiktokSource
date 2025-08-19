package com.ss.android.ugc.aweme.miniluna.idl.userartist;

import X.C1920720zyN;
import X.C2198351Au6;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.artist.ArtistBrief;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import com.ss.android.ugc.aweme.miniluna.idl.userartist.UserArtistBrief;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UserArtistBrief implements Parcelable {
    public static final C1920720zyN CREATOR = new Parcelable.Creator<UserArtistBrief>() { // from class: X.0zyN
        @Override // android.os.Parcelable.Creator
        public final UserArtistBrief[] newArray(int i) {
            return new UserArtistBrief[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UserArtistBrief createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserArtistBrief(parcel);
        }
    };

    @SerializedName("artist_brief")
    public ArtistBrief artistBrief;

    @SerializedName("fallback")
    public Boolean fallback;

    @SerializedName("user_artist_type")
    public int userArtistType;

    @SerializedName("user_brief")
    public UserBrief userBrief;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final ArtistBrief getArtistBrief() {
        return this.artistBrief;
    }

    public final Boolean getFallback() {
        return this.fallback;
    }

    public final int getUserArtistType() {
        return this.userArtistType;
    }

    public final UserBrief getUserBrief() {
        return this.userBrief;
    }

    public UserArtistBrief() {
        this.userArtistType = UserArtistType.USER.getType();
    }

    public final boolean isArtist() {
        UserArtistType userArtistType;
        C2198351Au6 c2198351Au6 = UserArtistType.Companion;
        int i = this.userArtistType;
        c2198351Au6.getClass();
        UserArtistType[] userArtistTypeArrValues = UserArtistType.values();
        int length = userArtistTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                userArtistType = userArtistTypeArrValues[i2];
                if (userArtistType.getType() == i) {
                    break;
                }
                i2++;
            } else {
                userArtistType = UserArtistType.USER;
                break;
            }
        }
        return userArtistType.isArtist();
    }

    public final void setArtistBrief(ArtistBrief artistBrief) {
        this.artistBrief = artistBrief;
    }

    public final void setFallback(Boolean bool) {
        this.fallback = bool;
    }

    public final void setUserArtistType(int i) {
        this.userArtistType = i;
    }

    public final void setUserBrief(UserBrief userBrief) {
        this.userBrief = userBrief;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserArtistBrief(Parcel parcel) {
        Boolean bool;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.userArtistType = parcel.readInt();
        this.userBrief = (UserBrief) parcel.readParcelable(UserBrief.class.getClassLoader());
        this.artistBrief = (ArtistBrief) parcel.readParcelable(ArtistBrief.class.getClassLoader());
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        if (value instanceof Boolean) {
            bool = (Boolean) value;
        } else {
            bool = null;
        }
        this.fallback = bool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.userArtistType);
        parcel.writeParcelable(this.userBrief, i);
        parcel.writeParcelable(this.artistBrief, i);
        parcel.writeValue(this.fallback);
    }
}
