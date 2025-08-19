package com.bytedance.android.xr.interaction.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ReplyMessage implements Serializable {

    @SerializedName("check_panel_result")
    public Boolean checkPanelResult;

    @SerializedName("fail_reason")
    public Integer failReason;

    @SerializedName("need_download")
    public Boolean needDownload;

    public final ReplyMessage copy(Integer num, Boolean bool, Boolean bool2) {
        return new ReplyMessage(num, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplyMessage)) {
            return false;
        }
        ReplyMessage replyMessage = (ReplyMessage) obj;
        return Intrinsics.areEqual(this.failReason, replyMessage.failReason) && Intrinsics.areEqual(this.needDownload, replyMessage.needDownload) && Intrinsics.areEqual(this.checkPanelResult, replyMessage.checkPanelResult);
    }

    public int hashCode() {
        Integer num = this.failReason;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.needDownload;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.checkPanelResult;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyMessage(failReason=");
        sb.append(this.failReason);
        sb.append(", needDownload=");
        sb.append(this.needDownload);
        sb.append(", checkPanelResult=");
        sb.append(this.checkPanelResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getCheckPanelResult() {
        return this.checkPanelResult;
    }

    public final Integer getFailReason() {
        return this.failReason;
    }

    public final Boolean getNeedDownload() {
        return this.needDownload;
    }

    public ReplyMessage() {
        this(0, Boolean.FALSE, Boolean.FALSE);
    }

    public final void setCheckPanelResult(Boolean bool) {
        this.checkPanelResult = bool;
    }

    public final void setFailReason(Integer num) {
        this.failReason = num;
    }

    public final void setNeedDownload(Boolean bool) {
        this.needDownload = bool;
    }

    public ReplyMessage(Integer num, Boolean bool, Boolean bool2) {
        this.failReason = num;
        this.needDownload = bool;
        this.checkPanelResult = bool2;
    }
}
