package com.bytedance.unisus.uniservice.cloud;

/* loaded from: classes4.dex */
public final class UnisusCloudSyncData {
    public final String data;
    public final String did;
    public final long publishTs;
    public final long receiveTs;
    public final String topic;
    public final String uid;

    public final String getData() {
        return this.data;
    }

    public final String getDid() {
        return this.did;
    }

    public final long getPublishTs() {
        return this.publishTs;
    }

    public final long getReceiveTs() {
        return this.receiveTs;
    }

    public final String getTopic() {
        return this.topic;
    }

    public final String getUid() {
        return this.uid;
    }

    public UnisusCloudSyncData(String str, String str2, String str3, String str4, long j, long j2) {
        this.did = str;
        this.uid = str2;
        this.topic = str3;
        this.data = str4;
        this.publishTs = j;
        this.receiveTs = j2;
    }
}
