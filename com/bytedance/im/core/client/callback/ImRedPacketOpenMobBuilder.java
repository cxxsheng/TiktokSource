package com.bytedance.im.core.client.callback;

/* loaded from: classes42.dex */
public final class ImRedPacketOpenMobBuilder {
    public long duration;
    public String failedStage;
    public int messageType;
    public long nlpCost;
    public long openCost;
    public long sendCost;
    public String success;
    public long uploadCost;
    public String userCancel;

    public final long getDuration() {
        return this.duration;
    }

    public final String getFailedStage() {
        return this.failedStage;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    public final long getNlpCost() {
        return this.nlpCost;
    }

    public final long getOpenCost() {
        return this.openCost;
    }

    public final long getSendCost() {
        return this.sendCost;
    }

    public final String getSuccess() {
        return this.success;
    }

    public final long getUploadCost() {
        return this.uploadCost;
    }

    public final String getUserCancel() {
        return this.userCancel;
    }

    public final ImRedPacketOpenMobBuilder setDuration(long j) {
        this.duration = j;
        return this;
    }

    /* renamed from: setFailedStage, reason: collision with other method in class */
    public final void m580setFailedStage(String str) {
        this.failedStage = str;
    }

    /* renamed from: setMessageType, reason: collision with other method in class */
    public final void m581setMessageType(int i) {
        this.messageType = i;
    }

    /* renamed from: setNlpCost, reason: collision with other method in class */
    public final void m582setNlpCost(long j) {
        this.nlpCost = j;
    }

    /* renamed from: setOpenCost, reason: collision with other method in class */
    public final void m583setOpenCost(long j) {
        this.openCost = j;
    }

    /* renamed from: setSendCost, reason: collision with other method in class */
    public final void m584setSendCost(long j) {
        this.sendCost = j;
    }

    /* renamed from: setSuccess, reason: collision with other method in class */
    public final void m585setSuccess(String str) {
        this.success = str;
    }

    /* renamed from: setUploadCost, reason: collision with other method in class */
    public final void m586setUploadCost(long j) {
        this.uploadCost = j;
    }

    public final ImRedPacketOpenMobBuilder setUserCancel(String str) {
        this.userCancel = str;
        return this;
    }

    /* renamed from: setDuration, reason: collision with other method in class */
    public final void m579setDuration(long j) {
        this.duration = j;
    }

    public final ImRedPacketOpenMobBuilder setFailedStage(String str) {
        this.failedStage = str;
        return this;
    }

    public final ImRedPacketOpenMobBuilder setMessageType(int i) {
        this.messageType = i;
        return this;
    }

    public final ImRedPacketOpenMobBuilder setNlpCost(long j) {
        this.nlpCost = j;
        return this;
    }

    public final ImRedPacketOpenMobBuilder setOpenCost(long j) {
        this.openCost = j;
        return this;
    }

    public final ImRedPacketOpenMobBuilder setSendCost(long j) {
        this.sendCost = j;
        return this;
    }

    public final ImRedPacketOpenMobBuilder setSuccess(String str) {
        this.success = str;
        return this;
    }

    public final ImRedPacketOpenMobBuilder setUploadCost(long j) {
        this.uploadCost = j;
        return this;
    }

    /* renamed from: setUserCancel, reason: collision with other method in class */
    public final void m587setUserCancel(String str) {
        this.userCancel = str;
    }
}
