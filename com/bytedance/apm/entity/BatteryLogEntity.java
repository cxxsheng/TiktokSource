package com.bytedance.apm.entity;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class BatteryLogEntity {
    public long accumulation;
    public boolean deleteFlag;
    public boolean front;
    public long id;
    public boolean mainProcess;
    public String processName;
    public String scene;
    public String source;
    public String startUuid;
    public boolean status;
    public long time;
    public String type;
    public long versionId;

    public BatteryLogEntity() {
    }

    public long getAccumulation() {
        return this.accumulation;
    }

    public long getId() {
        return this.id;
    }

    public String getProcessName() {
        return this.processName;
    }

    public String getScene() {
        return this.scene;
    }

    public String getSource() {
        return this.source;
    }

    public String getStartUuid() {
        return this.startUuid;
    }

    public long getTime() {
        return this.time;
    }

    public String getType() {
        return this.type;
    }

    public long getVersionId() {
        return this.versionId;
    }

    public boolean isDeleteFlag() {
        return this.deleteFlag;
    }

    public boolean isFront() {
        return this.front;
    }

    public boolean isMainProcess() {
        return this.mainProcess;
    }

    public boolean isOn() {
        return this.status;
    }

    public boolean isStatus() {
        return this.status;
    }

    public boolean isBack() {
        return !this.front;
    }

    public boolean isOff() {
        return !this.status;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatteryLogEntity{id=");
        sb.append(this.id);
        sb.append(", front=");
        sb.append(this.front);
        sb.append(", time=");
        sb.append(this.time);
        sb.append(", type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", scene='");
        sb.append(this.scene);
        sb.append('\'');
        sb.append(", accumulation=");
        sb.append(this.accumulation);
        sb.append(", source='");
        sb.append(this.source);
        sb.append('\'');
        sb.append(", versionId=");
        sb.append(this.versionId);
        sb.append(", processName='");
        sb.append(this.processName);
        sb.append('\'');
        sb.append(", mainProcess=");
        sb.append(this.mainProcess);
        sb.append(", startUuid='");
        sb.append(this.startUuid);
        sb.append('\'');
        sb.append(", deleteFlag=");
        sb.append(this.deleteFlag);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAccumulation(long j) {
        this.accumulation = j;
    }

    public void setDeleteFlag(boolean z) {
        this.deleteFlag = z;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setMainProcess(boolean z) {
        this.mainProcess = z;
    }

    public void setProcessName(String str) {
        this.processName = str;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setStartUuid(String str) {
        this.startUuid = str;
    }

    public void setVersionId(long j) {
        this.versionId = j;
    }

    public BatteryLogEntity(boolean z, long j, String str) {
        this.front = z;
        this.time = j;
        this.type = str;
    }

    public BatteryLogEntity(boolean z, long j, String str, long j2) {
        this.front = z;
        this.time = j;
        this.type = str;
        this.accumulation = j2;
    }

    public BatteryLogEntity(boolean z, long j, String str, boolean z2) {
        this.front = z;
        this.time = j;
        this.type = str;
        this.status = z2;
    }

    public BatteryLogEntity(boolean z, long j, String str, boolean z2, String str2) {
        this.front = z;
        this.time = j;
        this.type = str;
        this.status = z2;
        this.scene = str2;
    }

    public BatteryLogEntity(boolean z, long j, String str, boolean z2, String str2, long j2) {
        this.front = z;
        this.time = j;
        this.type = str;
        this.status = z2;
        this.scene = str2;
        this.accumulation = j2;
    }

    public BatteryLogEntity(boolean z, long j, String str, boolean z2, String str2, long j2, String str3) {
        this.front = z;
        this.time = j;
        this.type = str;
        this.status = z2;
        this.scene = str2;
        this.accumulation = j2;
        this.source = str3;
    }
}
