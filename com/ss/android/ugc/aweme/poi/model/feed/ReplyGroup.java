package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ReplyGroup implements Serializable {

    @SerializedName("reply_cnt_num")
    public Long replyCntNum;

    @SerializedName("outside_reply_list")
    public final List<RateReplyStruct> replyList;

    @SerializedName("reply_list_schema")
    public final String replyListScheme;

    public final ReplyGroup copy(Long l, String str, List<RateReplyStruct> list) {
        return new ReplyGroup(l, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplyGroup)) {
            return false;
        }
        ReplyGroup replyGroup = (ReplyGroup) obj;
        return Intrinsics.areEqual(this.replyCntNum, replyGroup.replyCntNum) && Intrinsics.areEqual(this.replyListScheme, replyGroup.replyListScheme) && Intrinsics.areEqual(this.replyList, replyGroup.replyList);
    }

    public int hashCode() {
        Long l = this.replyCntNum;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.replyListScheme;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<RateReplyStruct> list = this.replyList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyGroup(replyCntNum=");
        sb.append(this.replyCntNum);
        sb.append(", replyListScheme=");
        sb.append(this.replyListScheme);
        sb.append(", replyList=");
        sb.append(this.replyList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getReplyCntNum() {
        return this.replyCntNum;
    }

    public final List<RateReplyStruct> getReplyList() {
        return this.replyList;
    }

    public final String getReplyListScheme() {
        return this.replyListScheme;
    }

    public ReplyGroup() {
        this(0L, "", null);
    }

    public final void setReplyCntNum(Long l) {
        this.replyCntNum = l;
    }

    public ReplyGroup(Long l, String str, List<RateReplyStruct> list) {
        this.replyCntNum = l;
        this.replyListScheme = str;
        this.replyList = list;
    }
}
