package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLiveStruct {

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("stream_data")
    public final String streamData;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("uid")
    public final String uid;

    @SerializedName("wysiwyg_param")
    public final String wysiwygParam;

    public final ECLiveStruct copy(String str, String str2, String str3, String str4, Integer num, String str5) {
        return new ECLiveStruct(str, str2, str3, str4, num, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECLiveStruct)) {
            return false;
        }
        ECLiveStruct eCLiveStruct = (ECLiveStruct) obj;
        return Intrinsics.areEqual(this.roomId, eCLiveStruct.roomId) && Intrinsics.areEqual(this.streamData, eCLiveStruct.streamData) && Intrinsics.areEqual(this.uid, eCLiveStruct.uid) && Intrinsics.areEqual(this.title, eCLiveStruct.title) && Intrinsics.areEqual(this.status, eCLiveStruct.status) && Intrinsics.areEqual(this.wysiwygParam, eCLiveStruct.wysiwygParam);
    }

    public int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.streamData;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.wysiwygParam;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveStruct(roomId=");
        sb.append(this.roomId);
        sb.append(", streamData=");
        sb.append(this.streamData);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", wysiwygParam=");
        sb.append(this.wysiwygParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getWysiwygParam() {
        return this.wysiwygParam;
    }

    public ECLiveStruct() {
        this(null, null, null, null, null, null);
    }

    public ECLiveStruct(String str, String str2, String str3, String str4, Integer num, String str5) {
        this.roomId = str;
        this.streamData = str2;
        this.uid = str3;
        this.title = str4;
        this.status = num;
        this.wysiwygParam = str5;
    }
}
