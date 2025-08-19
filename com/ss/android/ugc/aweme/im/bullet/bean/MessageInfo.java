package com.ss.android.ugc.aweme.im.bullet.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MessageInfo implements Serializable {

    @SerializedName("awe_type")
    public final int aweType;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("from_uid")
    public final String fromUid;

    @SerializedName("is_sender")
    public final int isSender;

    @SerializedName("message_id")
    public final String messageId;

    @SerializedName("message_uuid")
    public final String messageUuid;

    @SerializedName("push_detail")
    public final String pushDetail;

    @SerializedName("to_uid")
    public final String toUid;

    public final MessageInfo copy(String str, String str2, int i, String str3, String str4, int i2, String str5, String str6) {
        return new MessageInfo(str, str2, i, str3, str4, i2, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageInfo)) {
            return false;
        }
        MessageInfo messageInfo = (MessageInfo) obj;
        return Intrinsics.areEqual(this.messageId, messageInfo.messageId) && Intrinsics.areEqual(this.messageUuid, messageInfo.messageUuid) && this.aweType == messageInfo.aweType && Intrinsics.areEqual(this.fromUid, messageInfo.fromUid) && Intrinsics.areEqual(this.toUid, messageInfo.toUid) && this.isSender == messageInfo.isSender && Intrinsics.areEqual(this.description, messageInfo.description) && Intrinsics.areEqual(this.pushDetail, messageInfo.pushDetail);
    }

    public int hashCode() {
        String str = this.messageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.messageUuid;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.aweType) * 31;
        String str3 = this.fromUid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.toUid;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.isSender) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pushDetail;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageInfo(messageId=");
        sb.append(this.messageId);
        sb.append(", messageUuid=");
        sb.append(this.messageUuid);
        sb.append(", aweType=");
        sb.append(this.aweType);
        sb.append(", fromUid=");
        sb.append(this.fromUid);
        sb.append(", toUid=");
        sb.append(this.toUid);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", pushDetail=");
        sb.append(this.pushDetail);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAweType() {
        return this.aweType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFromUid() {
        return this.fromUid;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getMessageUuid() {
        return this.messageUuid;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getToUid() {
        return this.toUid;
    }

    public final int isSender() {
        return this.isSender;
    }

    public MessageInfo(String str, String str2, int i, String str3, String str4, int i2, String str5, String str6) {
        this.messageId = str;
        this.messageUuid = str2;
        this.aweType = i;
        this.fromUid = str3;
        this.toUid = str4;
        this.isSender = i2;
        this.description = str5;
        this.pushDetail = str6;
    }
}
