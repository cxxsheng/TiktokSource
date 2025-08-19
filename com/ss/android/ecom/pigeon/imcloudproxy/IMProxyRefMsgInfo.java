package com.ss.android.ecom.pigeon.imcloudproxy;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMProxyRefMsgInfo {
    public String hint;
    public long referencedMessageId;
    public IMProxyMessageStatus referencedMessageStatus = IMProxyMessageStatus.AVAILABLE;
    public long referencedMessageType;
    public long rootMessageId;

    public final long LIZ() {
        return this.rootMessageId;
    }

    public final String getHint() {
        return this.hint;
    }

    public final long getReferencedMessageId() {
        return this.referencedMessageId;
    }

    public final IMProxyMessageStatus getReferencedMessageStatus() {
        return this.referencedMessageStatus;
    }

    public final long getReferencedMessageType() {
        return this.referencedMessageType;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setReferencedMessageId(long j) {
        this.referencedMessageId = j;
    }

    public final void setReferencedMessageType(long j) {
        this.referencedMessageType = j;
    }

    public final void setRootMessageId(long j) {
        this.rootMessageId = j;
    }

    public final void setReferencedMessageStatus(IMProxyMessageStatus iMProxyMessageStatus) {
        Intrinsics.checkNotNullParameter(iMProxyMessageStatus, "<set-?>");
        this.referencedMessageStatus = iMProxyMessageStatus;
    }
}
