package com.bytedance.android.shopping.anchorv3.utils;

import O.O;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OpenAppBackLogParams implements Serializable {
    public final String adExtraData;
    public final String authorId;
    public final String commodityId;
    public final String commodityType;
    public final String creativeId;
    public final String groupId;
    public final String groupIdExtra;
    public final String logExtra;
    public final String productId;
    public final String sourcePage;
    public final long startTime;

    public final OpenAppBackLogParams copy(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        return new OpenAppBackLogParams(j, str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenAppBackLogParams)) {
            return false;
        }
        OpenAppBackLogParams openAppBackLogParams = (OpenAppBackLogParams) obj;
        return this.startTime == openAppBackLogParams.startTime && Intrinsics.areEqual(this.creativeId, openAppBackLogParams.creativeId) && Intrinsics.areEqual(this.logExtra, openAppBackLogParams.logExtra) && Intrinsics.areEqual(this.adExtraData, openAppBackLogParams.adExtraData) && Intrinsics.areEqual(this.groupIdExtra, openAppBackLogParams.groupIdExtra) && Intrinsics.areEqual(this.sourcePage, openAppBackLogParams.sourcePage) && Intrinsics.areEqual(this.authorId, openAppBackLogParams.authorId) && Intrinsics.areEqual(this.groupId, openAppBackLogParams.groupId) && Intrinsics.areEqual(this.commodityId, openAppBackLogParams.commodityId) && Intrinsics.areEqual(this.productId, openAppBackLogParams.productId) && Intrinsics.areEqual(this.commodityType, openAppBackLogParams.commodityType);
    }

    public int hashCode() {
        long j = this.startTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.creativeId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.logExtra;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.adExtraData;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.groupIdExtra;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourcePage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.authorId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.groupId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.commodityId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.productId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.commodityType;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return O.C("OpenAppBackLogParams(startTime=", Long.valueOf(this.startTime), ", creativeId=", this.creativeId, ", logExtra=", this.logExtra, ", adExtraData=", this.adExtraData, ", groupIdExtra=", this.groupIdExtra, ", sourcePage=", this.sourcePage, ", authorId=", this.authorId, ", groupId=", this.groupId, ", commodityId=", this.commodityId, ", productId=", this.productId, ", commodityType=", this.commodityType, ')');
    }

    public final String getAdExtraData() {
        return this.adExtraData;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCommodityId() {
        return this.commodityId;
    }

    public final String getCommodityType() {
        return this.commodityType;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupIdExtra() {
        return this.groupIdExtra;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public OpenAppBackLogParams(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.startTime = j;
        this.creativeId = str;
        this.logExtra = str2;
        this.adExtraData = str3;
        this.groupIdExtra = str4;
        this.sourcePage = str5;
        this.authorId = str6;
        this.groupId = str7;
        this.commodityId = str8;
        this.productId = str9;
        this.commodityType = str10;
    }
}
