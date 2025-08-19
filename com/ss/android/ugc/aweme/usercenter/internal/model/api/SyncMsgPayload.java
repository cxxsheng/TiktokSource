package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SyncMsgPayload implements Serializable {

    @SerializedName("cmd_datas")
    public final CmdData cmdDatas;

    @SerializedName("row_datas")
    public final MixRowData rowDatas;

    @SerializedName("table_msg_id")
    public final String tableMsgId;

    @SerializedName("table_name")
    public final String tableName;

    public final SyncMsgPayload copy(String str, String str2, MixRowData mixRowData, CmdData cmdData) {
        return new SyncMsgPayload(str, str2, mixRowData, cmdData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncMsgPayload)) {
            return false;
        }
        SyncMsgPayload syncMsgPayload = (SyncMsgPayload) obj;
        return Intrinsics.areEqual(this.tableName, syncMsgPayload.tableName) && Intrinsics.areEqual(this.tableMsgId, syncMsgPayload.tableMsgId) && Intrinsics.areEqual(this.rowDatas, syncMsgPayload.rowDatas) && Intrinsics.areEqual(this.cmdDatas, syncMsgPayload.cmdDatas);
    }

    public int hashCode() {
        String str = this.tableName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tableMsgId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        MixRowData mixRowData = this.rowDatas;
        int iHashCode3 = (iHashCode2 + (mixRowData == null ? 0 : mixRowData.hashCode())) * 31;
        CmdData cmdData = this.cmdDatas;
        return iHashCode3 + (cmdData != null ? cmdData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncMsgPayload(tableName=");
        sb.append(this.tableName);
        sb.append(", tableMsgId=");
        sb.append(this.tableMsgId);
        sb.append(", rowDatas=");
        sb.append(this.rowDatas);
        sb.append(", cmdDatas=");
        sb.append(this.cmdDatas);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CmdData getCmdDatas() {
        return this.cmdDatas;
    }

    public final MixRowData getRowDatas() {
        return this.rowDatas;
    }

    public final String getTableMsgId() {
        return this.tableMsgId;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public SyncMsgPayload() {
        this(null, null, null, null);
    }

    public SyncMsgPayload(String str, String str2, MixRowData mixRowData, CmdData cmdData) {
        this.tableName = str;
        this.tableMsgId = str2;
        this.rowDatas = mixRowData;
        this.cmdDatas = cmdData;
    }
}
