package com.ss.android.ugc.aweme.miniluna.idl.artist;

import X.C1760730voK;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.artist.ArtistBrief;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ArtistBrief implements Parcelable {
    public static final C1760730voK CREATOR = new Parcelable.Creator<ArtistBrief>() { // from class: X.0voK
        @Override // android.os.Parcelable.Creator
        public final ArtistBrief[] newArray(int i) {
            return new ArtistBrief[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ArtistBrief createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ArtistBrief(parcel);
        }
    };

    @SerializedName("id")
    public String id;

    @SerializedName("my_artist_state")
    public NetMyArtistState myArtistState;

    @SerializedName("name")
    public String name;

    @SerializedName("url_avatar")
    public UrlInfo urlAvatar;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getId() {
        return this.id;
    }

    public final NetMyArtistState getMyArtistState() {
        return this.myArtistState;
    }

    public final String getName() {
        return this.name;
    }

    public final UrlInfo getUrlAvatar() {
        return this.urlAvatar;
    }

    public ArtistBrief() {
        this.id = "";
        this.name = "";
        this.urlAvatar = new UrlInfo();
        this.myArtistState = new NetMyArtistState();
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setMyArtistState(NetMyArtistState netMyArtistState) {
        Intrinsics.checkNotNullParameter(netMyArtistState, "<set-?>");
        this.myArtistState = netMyArtistState;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setUrlAvatar(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.urlAvatar = urlInfo;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArtistBrief(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.id = string == null ? "" : string;
        String string2 = parcel.readString();
        this.name = string2 != null ? string2 : "";
        UrlInfo urlInfo = (UrlInfo) parcel.readParcelable(UrlInfo.class.getClassLoader());
        this.urlAvatar = urlInfo == null ? new UrlInfo() : urlInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.urlAvatar, i);
    }
}
