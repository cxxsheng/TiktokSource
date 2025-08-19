package com.bytedance.iesgurd.sync;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class SyncMsgModel {

    @SerializedName("data")
    public final SyncDataModel data;

    @SerializedName("msg_type")
    public final int msgType;

    @SerializedName("sync_task_id")
    public final int syncTaskId;

    @SerializedName("timestamp")
    public final long timestamp;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.msgType), Integer.valueOf(this.syncTaskId), Long.valueOf(this.timestamp), this.data};
    }

    public final SyncMsgModel copy(int i, int i2, long j, SyncDataModel syncDataModel) {
        return new SyncMsgModel(i, i2, j, syncDataModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SyncMsgModel) {
            return CheckNpe.checkEqual(((SyncMsgModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SyncMsgModel:%s,%s,%s,%s", getObjects());
    }

    public final SyncDataModel getData() {
        return this.data;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public final int getSyncTaskId() {
        return this.syncTaskId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public SyncMsgModel(int i, int i2, long j, SyncDataModel syncDataModel) {
        this.msgType = i;
        this.syncTaskId = i2;
        this.timestamp = j;
        this.data = syncDataModel;
    }
}
