package com.bytedance.android.xr.interaction.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ReplyRequest implements Serializable {

    @SerializedName("data")
    public String data;

    @SerializedName("reply_result")
    public int replyResult;

    @SerializedName("reply_sequence_id")
    public long replySequenceId;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("sequence_id")
    public long sequenceId;

    @SerializedName("to_user_id")
    public long toUserId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId), Long.valueOf(this.sequenceId), Long.valueOf(this.replySequenceId), Integer.valueOf(this.replyResult), Long.valueOf(this.toUserId), this.data};
    }

    public final ReplyRequest copy(long j, long j2, long j3, int i, long j4, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new ReplyRequest(j, j2, j3, i, j4, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReplyRequest) {
            return CheckNpe.checkEqual(((ReplyRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReplyRequest:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getData() {
        return this.data;
    }

    public final int getReplyResult() {
        return this.replyResult;
    }

    public final long getReplySequenceId() {
        return this.replySequenceId;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getSequenceId() {
        return this.sequenceId;
    }

    public final long getToUserId() {
        return this.toUserId;
    }

    public ReplyRequest() {
        this(0L, 0L, 0L, 0, 0L, "");
    }

    public final void setReplyResult(int i) {
        this.replyResult = i;
    }

    public final void setReplySequenceId(long j) {
        this.replySequenceId = j;
    }

    public final void setRoomId(long j) {
        this.roomId = j;
    }

    public final void setSequenceId(long j) {
        this.sequenceId = j;
    }

    public final void setToUserId(long j) {
        this.toUserId = j;
    }

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.data = str;
    }

    public ReplyRequest(long j, long j2, long j3, int i, long j4, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.roomId = j;
        this.sequenceId = j2;
        this.replySequenceId = j3;
        this.replyResult = i;
        this.toUserId = j4;
        this.data = data;
    }
}
