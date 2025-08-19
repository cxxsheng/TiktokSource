package com.ss.android.ugc.aweme.services.clonex;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChosenUser {
    public final String avatarUrl;
    public final Integer gender;
    public final String naviId;
    public final String nickname;
    public final String uid;

    public final ChosenUser copy(Integer num, String uid, String str, String str2, String naviId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(naviId, "naviId");
        return new ChosenUser(num, uid, str, str2, naviId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChosenUser)) {
            return false;
        }
        ChosenUser chosenUser = (ChosenUser) obj;
        return Intrinsics.areEqual(this.gender, chosenUser.gender) && Intrinsics.areEqual(this.uid, chosenUser.uid) && Intrinsics.areEqual(this.nickname, chosenUser.nickname) && Intrinsics.areEqual(this.avatarUrl, chosenUser.avatarUrl) && Intrinsics.areEqual(this.naviId, chosenUser.naviId);
    }

    public int hashCode() {
        Integer num = this.gender;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.uid.hashCode()) * 31;
        String str = this.nickname;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatarUrl;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.naviId.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChosenUser(gender=");
        sb.append(this.gender);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", nickname=");
        sb.append(this.nickname);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", naviId=");
        sb.append(this.naviId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final String getNaviId() {
        return this.naviId;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUid() {
        return this.uid;
    }

    public ChosenUser(Integer num, String uid, String str, String str2, String naviId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(naviId, "naviId");
        this.gender = num;
        this.uid = uid;
        this.nickname = str;
        this.avatarUrl = str2;
        this.naviId = naviId;
    }
}
