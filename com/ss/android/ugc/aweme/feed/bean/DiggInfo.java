package com.ss.android.ugc.aweme.feed.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiggInfo implements Serializable {

    @SerializedName("nickname")
    public final String nickname;

    @SerializedName("remark_name")
    public final String remarkName;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("user_id")
    public final String uid;

    public final DiggInfo copy(String str, String str2, String str3, String str4) {
        return new DiggInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiggInfo)) {
            return false;
        }
        DiggInfo diggInfo = (DiggInfo) obj;
        return Intrinsics.areEqual(this.uid, diggInfo.uid) && Intrinsics.areEqual(this.nickname, diggInfo.nickname) && Intrinsics.areEqual(this.remarkName, diggInfo.remarkName) && Intrinsics.areEqual(this.secUid, diggInfo.secUid);
    }

    public int hashCode() {
        String str = this.uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.remarkName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secUid;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggInfo(uid=");
        sb.append(this.uid);
        sb.append(", nickname=");
        sb.append(this.nickname);
        sb.append(", remarkName=");
        sb.append(this.remarkName);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getRemarkName() {
        return this.remarkName;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }

    public DiggInfo() {
        this(null, null, null, null);
    }

    public DiggInfo(String str, String str2, String str3, String str4) {
        this.uid = str;
        this.nickname = str2;
        this.remarkName = str3;
        this.secUid = str4;
    }
}
