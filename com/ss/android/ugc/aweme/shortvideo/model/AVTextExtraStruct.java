package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public class AVTextExtraStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<AVTextExtraStruct> CREATOR = new Parcelable.Creator<AVTextExtraStruct>() { // from class: com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStruct.1
        @Override // android.os.Parcelable.Creator
        public final AVTextExtraStruct[] newArray(int i) {
            return new AVTextExtraStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AVTextExtraStruct createFromParcel(Parcel parcel) {
            return new AVTextExtraStruct(parcel);
        }
    };

    @SerializedName("at_user_type")
    public String atUserType;

    @SerializedName("aweme_id")
    public String awemeId;
    public String cid;

    @SerializedName("end")
    public int end;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("hashtag_name")
    public String hashTagName;
    public boolean isStarAtlasTag;

    @SerializedName("sec_uid")
    public String mSecUid;

    @SerializedName("start")
    public int start;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName("type")
    public int type;

    @SerializedName("user_id")
    public String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AVTextExtraStruct() {
    }

    public String getAtUserType() {
        return this.atUserType;
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public String getCid() {
        return this.cid;
    }

    public int getEnd() {
        return this.end;
    }

    public int getFollowStatus() {
        return this.followStatus;
    }

    public String getHashTagName() {
        return this.hashTagName;
    }

    public int getStart() {
        return this.start;
    }

    public int getSubType() {
        return this.subType;
    }

    public int getType() {
        return this.type;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getmSecUid() {
        return this.mSecUid;
    }

    public boolean isStarAtlasTag() {
        return this.isStarAtlasTag;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.userId;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.type + this.subType) * 31;
        String str2 = this.atUserType;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.hashTagName;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i2 + iHashCode3;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVTextExtraStruct{isStarAtlasTag=");
        sb.append(this.isStarAtlasTag);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", atUserType='");
        sb.append(this.atUserType);
        sb.append('\'');
        sb.append(", hashTagName='");
        sb.append(this.hashTagName);
        sb.append('\'');
        sb.append(", awemeId='");
        sb.append(this.awemeId);
        sb.append('\'');
        sb.append(", subType=");
        sb.append(this.subType);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", mSecUid='");
        sb.append(this.mSecUid);
        sb.append('\'');
        sb.append(", cid='");
        sb.append(this.cid);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAtUserType(String str) {
        this.atUserType = str;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setCid(String str) {
        this.cid = str;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public void setHashTagName(String str) {
        this.hashTagName = str;
    }

    public void setStarAtlasTag(boolean z) {
        this.isStarAtlasTag = z;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setSubType(int i) {
        this.subType = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setmSecUid(String str) {
        this.mSecUid = str;
    }

    public AVTextExtraStruct(Parcel parcel) {
        this.start = parcel.readInt();
        this.end = parcel.readInt();
        this.userId = parcel.readString();
        this.type = parcel.readInt();
        this.atUserType = parcel.readString();
        this.hashTagName = parcel.readString();
        this.awemeId = parcel.readString();
        this.subType = parcel.readInt();
        this.followStatus = parcel.readInt();
        this.mSecUid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVTextExtraStruct)) {
            return false;
        }
        AVTextExtraStruct aVTextExtraStruct = (AVTextExtraStruct) obj;
        if (this.type != aVTextExtraStruct.type || this.subType != aVTextExtraStruct.subType || this.followStatus != aVTextExtraStruct.followStatus) {
            return false;
        }
        String str = this.userId;
        if (str != null) {
            if (!str.equals(aVTextExtraStruct.userId)) {
                return false;
            }
        } else if (aVTextExtraStruct.userId != null) {
            return false;
        }
        if (!TextUtils.equals(this.hashTagName, aVTextExtraStruct.hashTagName)) {
            return false;
        }
        String str2 = this.atUserType;
        String str3 = aVTextExtraStruct.atUserType;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.start);
        parcel.writeInt(this.end);
        parcel.writeString(this.userId);
        parcel.writeInt(this.type);
        parcel.writeString(this.atUserType);
        parcel.writeString(this.hashTagName);
        parcel.writeString(this.awemeId);
        parcel.writeInt(this.subType);
        parcel.writeInt(this.followStatus);
        parcel.writeString(this.mSecUid);
    }
}
