package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import X.C0N4K;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECUserStruct {

    @SerializedName("avatar")
    public final Object avatar;

    @SerializedName("id")
    public final String id;

    @SerializedName("is_followed")
    public final Boolean isFollowed;

    @SerializedName("is_live")
    public final Boolean isLive;

    @SerializedName("name")
    public final String name;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("sec_id")
    public final String secId;

    public final ECUserStruct copy(String str, String str2, Object obj, Boolean bool, Boolean bool2, String str3, String str4) {
        return new ECUserStruct(str, str2, obj, bool, bool2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECUserStruct)) {
            return false;
        }
        ECUserStruct eCUserStruct = (ECUserStruct) obj;
        return Intrinsics.areEqual(this.id, eCUserStruct.id) && Intrinsics.areEqual(this.name, eCUserStruct.name) && Intrinsics.areEqual(this.avatar, eCUserStruct.avatar) && Intrinsics.areEqual(this.isFollowed, eCUserStruct.isFollowed) && Intrinsics.areEqual(this.isLive, eCUserStruct.isLive) && Intrinsics.areEqual(this.roomId, eCUserStruct.roomId) && Intrinsics.areEqual(this.secId, eCUserStruct.secId);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.avatar;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Boolean bool = this.isFollowed;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isLive;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.roomId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secId;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECUserStruct(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", isFollowed=");
        sb.append(this.isFollowed);
        sb.append(", isLive=");
        sb.append(this.isLive);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", secId=");
        sb.append(this.secId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object getAvatar() {
        return this.avatar;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSecId() {
        return this.secId;
    }

    public final Boolean isFollowed() {
        return this.isFollowed;
    }

    public final Boolean isLive() {
        return this.isLive;
    }

    public final String getAvatarUrl() {
        return C0N4K.LIZ(this.avatar);
    }

    public ECUserStruct() {
        this(null, null, null, null, null, null, null);
    }

    public ECUserStruct(String str, String str2, Object obj, Boolean bool, Boolean bool2, String str3, String str4) {
        this.id = str;
        this.name = str2;
        this.avatar = obj;
        this.isFollowed = bool;
        this.isLive = bool2;
        this.roomId = str3;
        this.secId = str4;
    }
}
