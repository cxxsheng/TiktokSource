package com.ss.android.ugc.aweme.im.sdk.share.model;

import X.AnonymousClass0848;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SendMsgFailCheckMsg {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final AnonymousClass0848 statusMsg;

    public final SendMsgFailCheckMsg copy(int i, AnonymousClass0848 anonymousClass0848) {
        return new SendMsgFailCheckMsg(i, anonymousClass0848);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendMsgFailCheckMsg)) {
            return false;
        }
        SendMsgFailCheckMsg sendMsgFailCheckMsg = (SendMsgFailCheckMsg) obj;
        return this.statusCode == sendMsgFailCheckMsg.statusCode && Intrinsics.areEqual(this.statusMsg, sendMsgFailCheckMsg.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        AnonymousClass0848 anonymousClass0848 = this.statusMsg;
        return i + (anonymousClass0848 == null ? 0 : anonymousClass0848.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMsgFailCheckMsg(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final AnonymousClass0848 getStatusMsg() {
        return this.statusMsg;
    }

    public SendMsgFailCheckMsg() {
        this(0, null);
    }

    public SendMsgFailCheckMsg(int i, AnonymousClass0848 anonymousClass0848) {
        this.statusCode = i;
        this.statusMsg = anonymousClass0848;
    }
}
