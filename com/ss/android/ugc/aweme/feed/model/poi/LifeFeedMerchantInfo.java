package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LifeFeedMerchantInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedMerchantInfo> CREATOR = new C445510HSg(LifeFeedMerchantInfo.class);

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("user_id")
    public Long userId;

    public final LifeFeedMerchantInfo copy(String str, UrlModel urlModel, Long l, String str2) {
        return new LifeFeedMerchantInfo(str, urlModel, l, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedMerchantInfo)) {
            return false;
        }
        LifeFeedMerchantInfo lifeFeedMerchantInfo = (LifeFeedMerchantInfo) obj;
        return Intrinsics.areEqual(this.nickName, lifeFeedMerchantInfo.nickName) && Intrinsics.areEqual(this.avatar, lifeFeedMerchantInfo.avatar) && Intrinsics.areEqual(this.userId, lifeFeedMerchantInfo.userId) && Intrinsics.areEqual(this.secUid, lifeFeedMerchantInfo.secUid);
    }

    public int hashCode() {
        String str = this.nickName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Long l = this.userId;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.secUid;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeFeedMerchantInfo(nickName=");
        sb.append(this.nickName);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nickName);
        parcel.writeParcelable(this.avatar, i);
        if (this.userId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.userId.longValue());
        }
        parcel.writeString(this.secUid);
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public LifeFeedMerchantInfo() {
        this(null, null, null, null);
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }

    public LifeFeedMerchantInfo(Parcel parcel) {
        Long lValueOf;
        this(null, null, null, null);
        this.nickName = parcel.readString();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.userId = lValueOf;
        this.secUid = parcel.readString();
    }

    public LifeFeedMerchantInfo(String str, UrlModel urlModel, Long l, String str2) {
        this.nickName = str;
        this.avatar = urlModel;
        this.userId = l;
        this.secUid = str2;
    }
}
