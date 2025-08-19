package com.bytedance.caijing.sdk.infra.base.api.bytesync;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ByteSyncData {
    public long cursor;
    public byte[] data = new byte[0];
    public String did;
    public String msgId;
    public long publishTimeStamp;
    public long receiveTimeStamp;
    public String topic;
    public String uid;

    public final long getCursor() {
        return this.cursor;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final String getDid() {
        return this.did;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public final long getPublishTimeStamp() {
        return this.publishTimeStamp;
    }

    public final long getReceiveTimeStamp() {
        return this.receiveTimeStamp;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setDid(String str) {
        this.did = str;
    }

    public final void setMsgId(String str) {
        this.msgId = str;
    }

    public final void setPublishTimeStamp(long j) {
        this.publishTimeStamp = j;
    }

    public final void setReceiveTimeStamp(long j) {
        this.receiveTimeStamp = j;
    }

    public final void setTopic(String str) {
        this.topic = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setData(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.data = bArr;
    }
}
