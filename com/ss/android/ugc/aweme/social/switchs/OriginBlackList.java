package com.ss.android.ugc.aweme.social.switchs;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OriginBlackList {

    @SerializedName("composer_from")
    public final String composerFrom;

    @SerializedName("composer_from_allow_null")
    public final Integer composerFromAllowNull;

    @SerializedName("enter_from_allow_null")
    public final Integer enterFromAllowNull;

    @SerializedName("enter_from_list")
    public final String enterFromList;

    @SerializedName("shoot_way_allow_null")
    public final Integer shootWayAllowNull;

    @SerializedName("shoot_way_list")
    public final String shootWayList;

    public final OriginBlackList copy(String str, Integer num, String str2, Integer num2, String str3, Integer num3) {
        return new OriginBlackList(str, num, str2, num2, str3, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginBlackList)) {
            return false;
        }
        OriginBlackList originBlackList = (OriginBlackList) obj;
        return Intrinsics.areEqual(this.enterFromList, originBlackList.enterFromList) && Intrinsics.areEqual(this.enterFromAllowNull, originBlackList.enterFromAllowNull) && Intrinsics.areEqual(this.shootWayList, originBlackList.shootWayList) && Intrinsics.areEqual(this.shootWayAllowNull, originBlackList.shootWayAllowNull) && Intrinsics.areEqual(this.composerFrom, originBlackList.composerFrom) && Intrinsics.areEqual(this.composerFromAllowNull, originBlackList.composerFromAllowNull);
    }

    public int hashCode() {
        String str = this.enterFromList;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.enterFromAllowNull;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.shootWayList;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.shootWayAllowNull;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.composerFrom;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.composerFromAllowNull;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginBlackList(enterFromList=");
        sb.append(this.enterFromList);
        sb.append(", enterFromAllowNull=");
        sb.append(this.enterFromAllowNull);
        sb.append(", shootWayList=");
        sb.append(this.shootWayList);
        sb.append(", shootWayAllowNull=");
        sb.append(this.shootWayAllowNull);
        sb.append(", composerFrom=");
        sb.append(this.composerFrom);
        sb.append(", composerFromAllowNull=");
        sb.append(this.composerFromAllowNull);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComposerFrom() {
        return this.composerFrom;
    }

    public final Integer getComposerFromAllowNull() {
        return this.composerFromAllowNull;
    }

    public final Integer getEnterFromAllowNull() {
        return this.enterFromAllowNull;
    }

    public final String getEnterFromList() {
        return this.enterFromList;
    }

    public final Integer getShootWayAllowNull() {
        return this.shootWayAllowNull;
    }

    public final String getShootWayList() {
        return this.shootWayList;
    }

    public OriginBlackList() {
        this(null, 1, null, 1, null, 1);
    }

    public OriginBlackList(String str, Integer num, String str2, Integer num2, String str3, Integer num3) {
        this.enterFromList = str;
        this.enterFromAllowNull = num;
        this.shootWayList = str2;
        this.shootWayAllowNull = num2;
        this.composerFrom = str3;
        this.composerFromAllowNull = num3;
    }
}
