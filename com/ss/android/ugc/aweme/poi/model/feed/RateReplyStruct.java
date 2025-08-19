package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RateReplyStruct implements Serializable {
    public Boolean isLongReply;

    @SerializedName("replier_user_info")
    public final RateReplyUserInfo replierUserInfo;

    @SerializedName("reply_id")
    public final String replyId;

    @SerializedName("text")
    public final String text;
    public String truncatedText;

    public final RateReplyStruct copy(String str, String str2, RateReplyUserInfo rateReplyUserInfo, Boolean bool, String str3) {
        return new RateReplyStruct(str, str2, rateReplyUserInfo, bool, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateReplyStruct)) {
            return false;
        }
        RateReplyStruct rateReplyStruct = (RateReplyStruct) obj;
        return Intrinsics.areEqual(this.replyId, rateReplyStruct.replyId) && Intrinsics.areEqual(this.text, rateReplyStruct.text) && Intrinsics.areEqual(this.replierUserInfo, rateReplyStruct.replierUserInfo) && Intrinsics.areEqual(this.isLongReply, rateReplyStruct.isLongReply) && Intrinsics.areEqual(this.truncatedText, rateReplyStruct.truncatedText);
    }

    public int hashCode() {
        String str = this.replyId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RateReplyUserInfo rateReplyUserInfo = this.replierUserInfo;
        int iHashCode3 = (iHashCode2 + (rateReplyUserInfo == null ? 0 : rateReplyUserInfo.hashCode())) * 31;
        Boolean bool = this.isLongReply;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.truncatedText;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateReplyStruct(replyId=");
        sb.append(this.replyId);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", replierUserInfo=");
        sb.append(this.replierUserInfo);
        sb.append(", isLongReply=");
        sb.append(this.isLongReply);
        sb.append(", truncatedText=");
        sb.append(this.truncatedText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RateReplyUserInfo getReplierUserInfo() {
        return this.replierUserInfo;
    }

    public final String getReplyId() {
        return this.replyId;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTruncatedText() {
        return this.truncatedText;
    }

    public final Boolean isLongReply() {
        return this.isLongReply;
    }

    public RateReplyStruct() {
        this("", "", null, null, null);
    }

    public final void setLongReply(Boolean bool) {
        this.isLongReply = bool;
    }

    public final void setTruncatedText(String str) {
        this.truncatedText = str;
    }

    public RateReplyStruct(String str, String str2, RateReplyUserInfo rateReplyUserInfo, Boolean bool, String str3) {
        this.replyId = str;
        this.text = str2;
        this.replierUserInfo = rateReplyUserInfo;
        this.isLongReply = bool;
        this.truncatedText = str3;
    }
}
