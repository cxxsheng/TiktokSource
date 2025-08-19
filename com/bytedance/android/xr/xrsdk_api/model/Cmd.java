package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Cmd {

    @SerializedName("call_id")
    public long call_id;

    @SerializedName("type")
    public int cmd_type;

    @SerializedName("data")
    public CmdData data;

    @SerializedName("sequence_id")
    public long sequence_id;

    public final Cmd copy(long j, int i, CmdData cmdData, long j2) {
        return new Cmd(j, i, cmdData, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cmd)) {
            return false;
        }
        Cmd cmd = (Cmd) obj;
        return this.call_id == cmd.call_id && this.cmd_type == cmd.cmd_type && Intrinsics.areEqual(this.data, cmd.data) && this.sequence_id == cmd.sequence_id;
    }

    public int hashCode() {
        long j = this.call_id;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.cmd_type) * 31;
        CmdData cmdData = this.data;
        int iHashCode = cmdData == null ? 0 : cmdData.hashCode();
        long j2 = this.sequence_id;
        return ((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd(call_id=");
        sb.append(this.call_id);
        sb.append(", cmd_type=");
        sb.append(this.cmd_type);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", sequence_id=");
        sb.append(this.sequence_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCall_id() {
        return this.call_id;
    }

    public final int getCmd_type() {
        return this.cmd_type;
    }

    public final CmdData getData() {
        return this.data;
    }

    public final long getSequence_id() {
        return this.sequence_id;
    }

    public Cmd() {
        this(0L, CmdType.NotUsedCmd.getValue(), null, 0L);
    }

    public final void setCall_id(long j) {
        this.call_id = j;
    }

    public final void setCmd_type(int i) {
        this.cmd_type = i;
    }

    public final void setData(CmdData cmdData) {
        this.data = cmdData;
    }

    public final void setSequence_id(long j) {
        this.sequence_id = j;
    }

    public Cmd(long j, int i, CmdData cmdData, long j2) {
        this.call_id = j;
        this.cmd_type = i;
        this.data = cmdData;
        this.sequence_id = j2;
    }
}
