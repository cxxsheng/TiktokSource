package com.ss.android.ugc.aweme.miniluna.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MiniLunaFrontierMessage {

    @SerializedName("max_version_name")
    public final String maxVersionName;

    @SerializedName("message")
    public final String message;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final String messageType;

    @SerializedName("min_version_name")
    public final String minVersionName;

    @SerializedName("time_stamp")
    public final long timeStamp;

    @SerializedName("user_id")
    public final String userId;

    public final MiniLunaFrontierMessage copy(String str, long j, String str2, String str3, String str4, String str5) {
        return new MiniLunaFrontierMessage(str, j, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniLunaFrontierMessage)) {
            return false;
        }
        MiniLunaFrontierMessage miniLunaFrontierMessage = (MiniLunaFrontierMessage) obj;
        return Intrinsics.areEqual(this.userId, miniLunaFrontierMessage.userId) && this.timeStamp == miniLunaFrontierMessage.timeStamp && Intrinsics.areEqual(this.minVersionName, miniLunaFrontierMessage.minVersionName) && Intrinsics.areEqual(this.maxVersionName, miniLunaFrontierMessage.maxVersionName) && Intrinsics.areEqual(this.messageType, miniLunaFrontierMessage.messageType) && Intrinsics.areEqual(this.message, miniLunaFrontierMessage.message);
    }

    public int hashCode() {
        String str = this.userId;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.timeStamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.minVersionName;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maxVersionName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.messageType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.message;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaFrontierMessage(userId=");
        sb.append(this.userId);
        sb.append(", timeStamp=");
        sb.append(this.timeStamp);
        sb.append(", minVersionName=");
        sb.append(this.minVersionName);
        sb.append(", maxVersionName=");
        sb.append(this.maxVersionName);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMaxVersionName() {
        return this.maxVersionName;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMessageType() {
        return this.messageType;
    }

    public final String getMinVersionName() {
        return this.minVersionName;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getUserId() {
        return this.userId;
    }

    public MiniLunaFrontierMessage(String str, long j, String str2, String str3, String str4, String str5) {
        this.userId = str;
        this.timeStamp = j;
        this.minVersionName = str2;
        this.maxVersionName = str3;
        this.messageType = str4;
        this.message = str5;
    }
}
