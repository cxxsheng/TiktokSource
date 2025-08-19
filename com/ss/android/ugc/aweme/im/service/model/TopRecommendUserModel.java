package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1850940y9p;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IMColorEmotionItem;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TopRecommendUserModel implements Parcelable, InterfaceC1850940y9p {
    public static final Parcelable.Creator<TopRecommendUserModel> CREATOR = new Parcelable.Creator<TopRecommendUserModel>() { // from class: X.0y93
        @Override // android.os.Parcelable.Creator
        public final TopRecommendUserModel[] newArray(int i) {
            return new TopRecommendUserModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TopRecommendUserModel createFromParcel(Parcel parcel) {
            boolean z;
            IMColorEmotionItem iMColorEmotionItemCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            if (parcel.readInt() == 0) {
                iMColorEmotionItemCreateFromParcel = null;
            } else {
                iMColorEmotionItemCreateFromParcel = IMColorEmotionItem.CREATOR.createFromParcel(parcel);
            }
            return new TopRecommendUserModel(string, string2, string3, string4, z, z2, iMColorEmotionItemCreateFromParcel, (UserVirtualCharacterStruct) parcel.readSerializable(), (UserVirtualEmotionStruct) parcel.readSerializable());
        }
    };

    @SerializedName("color_emotion")
    public IMColorEmotionItem colorEmotion;

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("is_active")
    public boolean isActive;

    @SerializedName("is_wish")
    public boolean isBirthday;

    @SerializedName("name")
    public String name;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("url")
    public String url;

    @SerializedName("virtual_avatar")
    public UserVirtualCharacterStruct virtualAvatar;

    @SerializedName("virtual_emotion")
    public UserVirtualEmotionStruct virtualEmotion;

    public final TopRecommendUserModel copy(String str, String str2, String str3, String str4, boolean z, boolean z2, IMColorEmotionItem iMColorEmotionItem, UserVirtualCharacterStruct userVirtualCharacterStruct, UserVirtualEmotionStruct userVirtualEmotionStruct) {
        return new TopRecommendUserModel(str, str2, str3, str4, z, z2, iMColorEmotionItem, userVirtualCharacterStruct, userVirtualEmotionStruct);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopRecommendUserModel)) {
            return false;
        }
        TopRecommendUserModel topRecommendUserModel = (TopRecommendUserModel) obj;
        return Intrinsics.areEqual(this.url, topRecommendUserModel.url) && Intrinsics.areEqual(this.name, topRecommendUserModel.name) && Intrinsics.areEqual(this.secUid, topRecommendUserModel.secUid) && Intrinsics.areEqual(this.conversationId, topRecommendUserModel.conversationId) && this.isActive == topRecommendUserModel.isActive && this.isBirthday == topRecommendUserModel.isBirthday && Intrinsics.areEqual(this.colorEmotion, topRecommendUserModel.colorEmotion) && Intrinsics.areEqual(this.virtualAvatar, topRecommendUserModel.virtualAvatar) && Intrinsics.areEqual(this.virtualEmotion, topRecommendUserModel.virtualEmotion);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.secUid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.conversationId;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isActive ? 1231 : 1237)) * 31) + (this.isBirthday ? 1231 : 1237)) * 31;
        IMColorEmotionItem iMColorEmotionItem = this.colorEmotion;
        int iHashCode5 = (iHashCode4 + (iMColorEmotionItem == null ? 0 : iMColorEmotionItem.hashCode())) * 31;
        UserVirtualCharacterStruct userVirtualCharacterStruct = this.virtualAvatar;
        int iHashCode6 = (iHashCode5 + (userVirtualCharacterStruct == null ? 0 : userVirtualCharacterStruct.hashCode())) * 31;
        UserVirtualEmotionStruct userVirtualEmotionStruct = this.virtualEmotion;
        return iHashCode6 + (userVirtualEmotionStruct != null ? userVirtualEmotionStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopRecommendUserModel(url=");
        sb.append(this.url);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", isActive=");
        sb.append(this.isActive);
        sb.append(", isBirthday=");
        sb.append(this.isBirthday);
        sb.append(", colorEmotion=");
        sb.append(this.colorEmotion);
        sb.append(", virtualAvatar=");
        sb.append(this.virtualAvatar);
        sb.append(", virtualEmotion=");
        sb.append(this.virtualEmotion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.url);
        dest.writeString(this.name);
        dest.writeString(this.secUid);
        dest.writeString(this.conversationId);
        dest.writeInt(this.isActive ? 1 : 0);
        dest.writeInt(this.isBirthday ? 1 : 0);
        IMColorEmotionItem iMColorEmotionItem = this.colorEmotion;
        if (iMColorEmotionItem == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            iMColorEmotionItem.writeToParcel(dest, i);
        }
        dest.writeSerializable(this.virtualAvatar);
        dest.writeSerializable(this.virtualEmotion);
    }

    public final IMColorEmotionItem getColorEmotion() {
        return this.colorEmotion;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUrl() {
        return this.url;
    }

    public final UserVirtualCharacterStruct getVirtualAvatar() {
        return this.virtualAvatar;
    }

    public final UserVirtualEmotionStruct getVirtualEmotion() {
        return this.virtualEmotion;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isBirthday() {
        return this.isBirthday;
    }

    public TopRecommendUserModel() {
        this(null, null, "", null, false, false, null, null, null);
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final void setBirthday(boolean z) {
        this.isBirthday = z;
    }

    public final void setColorEmotion(IMColorEmotionItem iMColorEmotionItem) {
        this.colorEmotion = iMColorEmotionItem;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setVirtualAvatar(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        this.virtualAvatar = userVirtualCharacterStruct;
    }

    public final void setVirtualEmotion(UserVirtualEmotionStruct userVirtualEmotionStruct) {
        this.virtualEmotion = userVirtualEmotionStruct;
    }

    public TopRecommendUserModel(String str, String str2, String str3, String str4, boolean z, boolean z2, IMColorEmotionItem iMColorEmotionItem, UserVirtualCharacterStruct userVirtualCharacterStruct, UserVirtualEmotionStruct userVirtualEmotionStruct) {
        this.url = str;
        this.name = str2;
        this.secUid = str3;
        this.conversationId = str4;
        this.isActive = z;
        this.isBirthday = z2;
        this.colorEmotion = iMColorEmotionItem;
        this.virtualAvatar = userVirtualCharacterStruct;
        this.virtualEmotion = userVirtualEmotionStruct;
    }
}
