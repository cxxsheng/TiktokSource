package com.bytedance.minigame.merge.appbase.address.conetextservice.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ChooseAddressEntity {
    public final String cityName;
    public final String countyName;
    public final String detailInfo;
    public final String nationalCode;
    public final String postalCode;
    public final String provinceName;
    public final String telNumber;
    public final String userName;

    public final String component1() {
        return this.userName;
    }

    public final String component2() {
        return this.postalCode;
    }

    public final String component3() {
        return this.provinceName;
    }

    public final String component4() {
        return this.cityName;
    }

    public final String component5() {
        return this.countyName;
    }

    public final String component6() {
        return this.detailInfo;
    }

    public final String component7() {
        return this.nationalCode;
    }

    public final String component8() {
        return this.telNumber;
    }

    public final ChooseAddressEntity copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new ChooseAddressEntity(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseAddressEntity)) {
            return false;
        }
        ChooseAddressEntity chooseAddressEntity = (ChooseAddressEntity) obj;
        return Intrinsics.areEqual(this.userName, chooseAddressEntity.userName) && Intrinsics.areEqual(this.postalCode, chooseAddressEntity.postalCode) && Intrinsics.areEqual(this.provinceName, chooseAddressEntity.provinceName) && Intrinsics.areEqual(this.cityName, chooseAddressEntity.cityName) && Intrinsics.areEqual(this.countyName, chooseAddressEntity.countyName) && Intrinsics.areEqual(this.detailInfo, chooseAddressEntity.detailInfo) && Intrinsics.areEqual(this.nationalCode, chooseAddressEntity.nationalCode) && Intrinsics.areEqual(this.telNumber, chooseAddressEntity.telNumber);
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.postalCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.provinceName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cityName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.countyName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.detailInfo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.nationalCode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.telNumber;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseAddressEntity(userName=");
        sb.append(this.userName);
        sb.append(", postalCode=");
        sb.append(this.postalCode);
        sb.append(", provinceName=");
        sb.append(this.provinceName);
        sb.append(", cityName=");
        sb.append(this.cityName);
        sb.append(", countyName=");
        sb.append(this.countyName);
        sb.append(", detailInfo=");
        sb.append(this.detailInfo);
        sb.append(", nationalCode=");
        sb.append(this.nationalCode);
        sb.append(", telNumber=");
        sb.append(this.telNumber);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ChooseAddressEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.userName = str;
        this.postalCode = str2;
        this.provinceName = str3;
        this.cityName = str4;
        this.countyName = str5;
        this.detailInfo = str6;
        this.nationalCode = str7;
        this.telNumber = str8;
    }
}
