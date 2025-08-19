package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PrepareMergeMsgCardContentRequest {

    @SerializedName("generated_content")
    public final String generatedContent;

    @SerializedName("msg_id_list")
    public final List<Long> msgIdList;

    @SerializedName("origin_conv_short_id")
    public final long originConvid;

    public final PrepareMergeMsgCardContentRequest copy(long j, List<Long> list, String str) {
        return new PrepareMergeMsgCardContentRequest(j, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrepareMergeMsgCardContentRequest)) {
            return false;
        }
        PrepareMergeMsgCardContentRequest prepareMergeMsgCardContentRequest = (PrepareMergeMsgCardContentRequest) obj;
        return this.originConvid == prepareMergeMsgCardContentRequest.originConvid && Intrinsics.areEqual(this.msgIdList, prepareMergeMsgCardContentRequest.msgIdList) && Intrinsics.areEqual(this.generatedContent, prepareMergeMsgCardContentRequest.generatedContent);
    }

    public int hashCode() {
        long j = this.originConvid;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<Long> list = this.msgIdList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.generatedContent;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrepareMergeMsgCardContentRequest(originConvid=");
        sb.append(this.originConvid);
        sb.append(", msgIdList=");
        sb.append(this.msgIdList);
        sb.append(", generatedContent=");
        sb.append(this.generatedContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGeneratedContent() {
        return this.generatedContent;
    }

    public final List<Long> getMsgIdList() {
        return this.msgIdList;
    }

    public final long getOriginConvid() {
        return this.originConvid;
    }

    public PrepareMergeMsgCardContentRequest() {
        this(0L, null, null);
    }

    public PrepareMergeMsgCardContentRequest(long j, List<Long> list, String str) {
        this.originConvid = j;
        this.msgIdList = list;
        this.generatedContent = str;
    }
}
