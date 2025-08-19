package com.ss.android.ugc.aweme.services.clonex;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ProfileAnchorInfo implements Parcelable {
    public static final Parcelable.Creator<ProfileAnchorInfo> CREATOR = new Creator();
    public String anchorId;
    public String anchorTag;
    public String anchorTitle;
    public Integer anchorType;
    public String content;
    public String iconUrl;
    public String openUrl;
    public Integer source;

    public static final class Creator implements Parcelable.Creator<ProfileAnchorInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProfileAnchorInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProfileAnchorInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProfileAnchorInfo[] newArray(int i) {
            return new ProfileAnchorInfo[i];
        }
    }

    public final ProfileAnchorInfo copy(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, String str6) {
        return new ProfileAnchorInfo(str, str2, num, str3, str4, str5, num2, str6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileAnchorInfo)) {
            return false;
        }
        ProfileAnchorInfo profileAnchorInfo = (ProfileAnchorInfo) obj;
        return Intrinsics.areEqual(this.anchorId, profileAnchorInfo.anchorId) && Intrinsics.areEqual(this.anchorTitle, profileAnchorInfo.anchorTitle) && Intrinsics.areEqual(this.anchorType, profileAnchorInfo.anchorType) && Intrinsics.areEqual(this.anchorTag, profileAnchorInfo.anchorTag) && Intrinsics.areEqual(this.iconUrl, profileAnchorInfo.iconUrl) && Intrinsics.areEqual(this.openUrl, profileAnchorInfo.openUrl) && Intrinsics.areEqual(this.source, profileAnchorInfo.source) && Intrinsics.areEqual(this.content, profileAnchorInfo.content);
    }

    public int hashCode() {
        String str = this.anchorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.anchorTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.anchorType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.anchorTag;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.openUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.source;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.content;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileAnchorInfo(anchorId=");
        sb.append(this.anchorId);
        sb.append(", anchorTitle=");
        sb.append(this.anchorTitle);
        sb.append(", anchorType=");
        sb.append(this.anchorType);
        sb.append(", anchorTag=");
        sb.append(this.anchorTag);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.anchorId);
        dest.writeString(this.anchorTitle);
        Integer num = this.anchorType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.anchorTag);
        dest.writeString(this.iconUrl);
        dest.writeString(this.openUrl);
        Integer num2 = this.source;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.content);
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorTag() {
        return this.anchorTag;
    }

    public final String getAnchorTitle() {
        return this.anchorTitle;
    }

    public final Integer getAnchorType() {
        return this.anchorType;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final Integer getSource() {
        return this.source;
    }

    public ProfileAnchorInfo() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setAnchorTag(String str) {
        this.anchorTag = str;
    }

    public final void setAnchorTitle(String str) {
        this.anchorTitle = str;
    }

    public final void setAnchorType(Integer num) {
        this.anchorType = num;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setSource(Integer num) {
        this.source = num;
    }

    public ProfileAnchorInfo(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, String str6) {
        this.anchorId = str;
        this.anchorTitle = str2;
        this.anchorType = num;
        this.anchorTag = str3;
        this.iconUrl = str4;
        this.openUrl = str5;
        this.source = num2;
        this.content = str6;
    }
}
