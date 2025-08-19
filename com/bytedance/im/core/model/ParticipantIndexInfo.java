package com.bytedance.im.core.model;

/* loaded from: classes37.dex */
public class ParticipantIndexInfo implements Cloneable {
    public String a;
    public long b;
    public long d;
    public long c = Long.MIN_VALUE;
    public long e = -1;

    public String getConversationId() {
        return this.a;
    }

    public long getMinIndex() {
        return this.c;
    }

    public long getReadIndex() {
        return this.d;
    }

    public long getReadOrder() {
        return this.e;
    }

    public long getUid() {
        return this.b;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ParticipantIndexInfo m590clone() {
        ParticipantIndexInfo participantIndexInfo = new ParticipantIndexInfo();
        participantIndexInfo.setConversationId(this.a);
        participantIndexInfo.setUid(this.b);
        participantIndexInfo.setMinIndex(this.c);
        participantIndexInfo.setReadIndex(this.d);
        participantIndexInfo.setReadOrder(this.e);
        return participantIndexInfo;
    }

    public void setConversationId(String str) {
        this.a = str;
    }

    public void setUid(long j) {
        this.b = j;
    }

    public ParticipantIndexInfo setMinIndex(long j) {
        if (this.c < j) {
            this.c = j;
        }
        return this;
    }

    public ParticipantIndexInfo setReadIndex(long j) {
        if (this.d < j) {
            this.d = j;
        }
        return this;
    }

    public ParticipantIndexInfo setReadOrder(long j) {
        if (this.e < j) {
            this.e = j;
        }
        return this;
    }

    public ParticipantIndexInfo updateIndexInfo(ParticipantIndexInfo participantIndexInfo) {
        if (participantIndexInfo != null) {
            setConversationId(participantIndexInfo.getConversationId());
            setUid(participantIndexInfo.getUid());
            setMinIndex(participantIndexInfo.getMinIndex());
            setReadIndex(participantIndexInfo.getReadIndex());
            setReadOrder(participantIndexInfo.getReadOrder());
        }
        return this;
    }
}
