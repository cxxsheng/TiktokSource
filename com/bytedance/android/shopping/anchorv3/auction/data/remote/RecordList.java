package com.bytedance.android.shopping.anchorv3.auction.data.remote;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RecordList implements Serializable {

    @SerializedName("price")
    public final long price;

    @SerializedName("record_time")
    public final String recordTime;

    @SerializedName("text_status")
    public final String textStatus;

    @SerializedName("user_avatar")
    public final String userAvatar;

    @SerializedName("user_name")
    public final String userName;

    public final RecordList copy(String str, String str2, long j, String str3, String str4) {
        return new RecordList(str, str2, j, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordList)) {
            return false;
        }
        RecordList recordList = (RecordList) obj;
        return Intrinsics.areEqual(this.userName, recordList.userName) && Intrinsics.areEqual(this.userAvatar, recordList.userAvatar) && this.price == recordList.price && Intrinsics.areEqual(this.recordTime, recordList.recordTime) && Intrinsics.areEqual(this.textStatus, recordList.textStatus);
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userAvatar;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.price;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.recordTime;
        int iHashCode3 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textStatus;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordList(userName=");
        sb.append(this.userName);
        sb.append(", userAvatar=");
        sb.append(this.userAvatar);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", recordTime=");
        sb.append(this.recordTime);
        sb.append(", textStatus=");
        sb.append(this.textStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getRecordTime() {
        return this.recordTime;
    }

    public final String getTextStatus() {
        return this.textStatus;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public RecordList(String str, String str2, long j, String str3, String str4) {
        this.userName = str;
        this.userAvatar = str2;
        this.price = j;
        this.recordTime = str3;
        this.textStatus = str4;
    }
}
