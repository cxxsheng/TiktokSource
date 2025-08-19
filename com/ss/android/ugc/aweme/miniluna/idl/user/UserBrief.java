package com.ss.android.ugc.aweme.miniluna.idl.user;

import X.C2195951AqE;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.user.UserBrief;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UserBrief implements Parcelable {
    public static final C2195951AqE CREATOR = new Parcelable.Creator<UserBrief>() { // from class: X.1AqE
        @Override // android.os.Parcelable.Creator
        public final UserBrief[] newArray(int i) {
            return new UserBrief[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UserBrief createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UserBrief(parcel);
        }
    };

    @SerializedName("artist_id")
    public String artistId;

    @SerializedName("display_locations")
    public List<String> displayLocations;

    @SerializedName("douyin_id")
    public String douyinId;

    @SerializedName("id")
    public String id;

    @SerializedName("masters")
    public final ArrayList<MasterInfo> masters;

    @SerializedName("medium_avatar_url")
    public UrlInfo mediumAvatarUrl;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public Boolean secret;

    @SerializedName("signature")
    public String signature;

    @SerializedName("thumb_avatar_url")
    public UrlInfo thumbAvatarUrl;

    @SerializedName("my_user_state")
    public NetMyUserState userState;

    @SerializedName("verification")
    public NetUserVerification verification;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getArtistId() {
        return this.artistId;
    }

    public final List<String> getDisplayLocations() {
        return this.displayLocations;
    }

    public final String getDouyinId() {
        return this.douyinId;
    }

    public final String getId() {
        return this.id;
    }

    public final ArrayList<MasterInfo> getMasters() {
        return this.masters;
    }

    public final UrlInfo getMediumAvatarUrl() {
        return this.mediumAvatarUrl;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Boolean getSecret() {
        return this.secret;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final UrlInfo getThumbAvatarUrl() {
        return this.thumbAvatarUrl;
    }

    public final NetMyUserState getUserState() {
        return this.userState;
    }

    public final NetUserVerification getVerification() {
        return this.verification;
    }

    public UserBrief() {
        this.id = "";
        this.nickname = "";
        this.douyinId = "";
        this.mediumAvatarUrl = new UrlInfo();
        this.thumbAvatarUrl = new UrlInfo();
        this.masters = new ArrayList<>();
        this.userState = new NetMyUserState();
        this.verification = new NetUserVerification();
        this.secret = Boolean.FALSE;
    }

    public final void setArtistId(String str) {
        this.artistId = str;
    }

    public final void setDisplayLocations(List<String> list) {
        this.displayLocations = list;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setSecret(Boolean bool) {
        this.secret = bool;
    }

    public final void setSignature(String str) {
        this.signature = str;
    }

    public final void setDouyinId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.douyinId = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setMediumAvatarUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.mediumAvatarUrl = urlInfo;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setThumbAvatarUrl(UrlInfo urlInfo) {
        Intrinsics.checkNotNullParameter(urlInfo, "<set-?>");
        this.thumbAvatarUrl = urlInfo;
    }

    public final void setUserState(NetMyUserState netMyUserState) {
        Intrinsics.checkNotNullParameter(netMyUserState, "<set-?>");
        this.userState = netMyUserState;
    }

    public final void setVerification(NetUserVerification netUserVerification) {
        Intrinsics.checkNotNullParameter(netUserVerification, "<set-?>");
        this.verification = netUserVerification;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserBrief(Parcel parcel) {
        Boolean bool;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.id = string == null ? "" : string;
        String string2 = parcel.readString();
        this.nickname = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.douyinId = string3 == null ? "" : string3;
        UrlInfo urlInfo = (UrlInfo) parcel.readParcelable(UrlInfo.class.getClassLoader());
        this.mediumAvatarUrl = urlInfo == null ? new UrlInfo() : urlInfo;
        UrlInfo urlInfo2 = (UrlInfo) parcel.readParcelable(UrlInfo.class.getClassLoader());
        this.thumbAvatarUrl = urlInfo2 == null ? new UrlInfo() : urlInfo2;
        this.displayLocations = parcel.createStringArrayList();
        this.artistId = parcel.readString();
        Object value = parcel.readValue(Boolean.TYPE.getClassLoader());
        if (value instanceof Boolean) {
            bool = (Boolean) value;
        } else {
            bool = null;
        }
        this.secret = bool;
        String string4 = parcel.readString();
        this.signature = string4 != null ? string4 : "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.nickname);
        parcel.writeString(this.douyinId);
        parcel.writeParcelable(this.mediumAvatarUrl, i);
        parcel.writeParcelable(this.thumbAvatarUrl, i);
        parcel.writeStringList(this.displayLocations);
        parcel.writeString(this.artistId);
        parcel.writeValue(this.secret);
        parcel.writeValue(this.signature);
    }
}
