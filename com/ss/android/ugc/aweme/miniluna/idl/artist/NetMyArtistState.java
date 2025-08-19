package com.ss.android.ugc.aweme.miniluna.idl.artist;

import X.C1760720voJ;
import X.C1760740voL;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetMyArtistState;
import com.ss.android.ugc.aweme.miniluna.idl.base.FollowStatus;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NetMyArtistState implements Parcelable {
    public static final C1760720voJ CREATOR = new Parcelable.Creator<NetMyArtistState>() { // from class: X.0voJ
        @Override // android.os.Parcelable.Creator
        public final NetMyArtistState[] newArray(int i) {
            return new NetMyArtistState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetMyArtistState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NetMyArtistState(parcel);
        }
    };

    @SerializedName("blocked_by_me")
    public Boolean blockedByMe;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("is_collected")
    public Boolean isCollected;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Boolean getBlockedByMe() {
        return this.blockedByMe;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final Boolean isCollected() {
        return this.isCollected;
    }

    public NetMyArtistState() {
        this.followStatus = FollowStatus.NONE.getValue();
    }

    public final void setBlockedByMe(Boolean bool) {
        this.blockedByMe = bool;
    }

    public final void setCollected(Boolean bool) {
        this.isCollected = bool;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetMyArtistState(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.isCollected = Boolean.valueOf(C1760740voL.LIZ(parcel));
        this.followStatus = parcel.readInt();
        this.blockedByMe = Boolean.valueOf(C1760740voL.LIZ(parcel));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        C1760740voL.LIZIZ(parcel, this.isCollected);
        parcel.writeInt(this.followStatus);
        C1760740voL.LIZIZ(parcel, this.blockedByMe);
    }
}
