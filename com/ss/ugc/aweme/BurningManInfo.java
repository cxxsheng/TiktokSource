package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BurningManInfo extends ImSocialBaseData {

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("level")
    public Integer level;

    @SerializedName("name")
    public String name;

    @SerializedName("spark_num")
    public Integer sparkNum;

    @SerializedName("status")
    public boolean status;

    public final BurningManInfo copy(boolean z, String str, String str2, Integer num, Integer num2) {
        return new BurningManInfo(z, str, str2, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurningManInfo)) {
            return false;
        }
        BurningManInfo burningManInfo = (BurningManInfo) obj;
        return this.status == burningManInfo.status && Intrinsics.areEqual(this.avatarUrl, burningManInfo.avatarUrl) && Intrinsics.areEqual(this.name, burningManInfo.name) && Intrinsics.areEqual(this.level, burningManInfo.level) && Intrinsics.areEqual(this.sparkNum, burningManInfo.sparkNum);
    }

    public int hashCode() {
        int i = (this.status ? 1231 : 1237) * 31;
        String str = this.avatarUrl;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.level;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sparkNum;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BurningManInfo(status=");
        sb.append(this.status);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", level=");
        sb.append(this.level);
        sb.append(", sparkNum=");
        sb.append(this.sparkNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSparkNum() {
        return this.sparkNum;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public BurningManInfo() {
        this(false, null, null, -1, -1);
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setLevel(Integer num) {
        this.level = num;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSparkNum(Integer num) {
        this.sparkNum = num;
    }

    public final void setStatus(boolean z) {
        this.status = z;
    }

    public BurningManInfo(boolean z, String str, String str2, Integer num, Integer num2) {
        this.status = z;
        this.avatarUrl = str;
        this.name = str2;
        this.level = num;
        this.sparkNum = num2;
    }
}
