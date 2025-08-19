package com.ss.android.ugc.aweme.miniluna.idl.artist;

import X.C2195161Aox;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetArtistLink implements Parcelable {
    public static final C2195161Aox CREATOR = new Parcelable.Creator<NetArtistLink>() { // from class: X.1Aox
        @Override // android.os.Parcelable.Creator
        public final NetArtistLink[] newArray(int i) {
            return new NetArtistLink[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetArtistLink createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NetArtistLink(parcel);
        }
    };

    @SerializedName("count_tracks")
    public int countTracks;

    @SerializedName("id")
    public String id;

    @SerializedName("name")
    public String name;

    @SerializedName("simple_display_name")
    public String simpleDisplayName;

    @SerializedName("state")
    public NetMyArtistState state;

    @SerializedName("url_avatar")
    public UrlInfo urlAvatar;

    @SerializedName("user_info")
    public UserBrief userInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getCountTracks() {
        return this.countTracks;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSimpleDisplayName() {
        return this.simpleDisplayName;
    }

    public final NetMyArtistState getState() {
        return this.state;
    }

    public final UrlInfo getUrlAvatar() {
        return this.urlAvatar;
    }

    public final UserBrief getUserInfo() {
        return this.userInfo;
    }

    public NetArtistLink() {
        this.id = "";
        this.name = "";
        this.urlAvatar = new UrlInfo();
        this.state = new NetMyArtistState();
        this.simpleDisplayName = "";
    }

    public final void setCountTracks(int i) {
        this.countTracks = i;
    }

    public final void setState(NetMyArtistState netMyArtistState) {
        this.state = netMyArtistState;
    }

    public final void setUserInfo(UserBrief userBrief) {
        this.userInfo = userBrief;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setSimpleDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.simpleDisplayName = str;
    }

    public final void setUrlAvatar(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.urlAvatar = urlInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetArtistLink(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.id = string == null ? "" : string;
        String string2 = parcel.readString();
        this.name = string2 == null ? "" : string2;
        UrlInfo urlInfo = (UrlInfo) parcel.readParcelable(UrlInfo.class.getClassLoader());
        this.urlAvatar = urlInfo == null ? new UrlInfo() : urlInfo;
        this.countTracks = parcel.readInt();
        this.state = (NetMyArtistState) parcel.readParcelable(NetMyArtistState.class.getClassLoader());
        this.userInfo = (UserBrief) parcel.readParcelable(UserBrief.class.getClassLoader());
        String string3 = parcel.readString();
        this.simpleDisplayName = string3 != null ? string3 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.urlAvatar, i);
        parcel.writeInt(this.countTracks);
        parcel.writeParcelable(this.state, i);
        parcel.writeParcelable(this.userInfo, i);
        parcel.writeString(this.simpleDisplayName);
    }
}
