package com.bytedance.android.xr.interaction.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class Reply implements Serializable {

    @SerializedName("data")
    public String data;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("reply_result")
    public int replyResult;

    @SerializedName("reply_sequence_id")
    public long replySequenceId;

    @SerializedName("room_id")
    public long roomId;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.roomId), Long.valueOf(this.replySequenceId), Integer.valueOf(this.replyResult), Long.valueOf(this.fromUserId), this.data};
    }

    public final Reply copy(long j, long j2, int i, long j3, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new Reply(j, j2, i, j3, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Reply) {
            return CheckNpe.checkEqual(((Reply) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Reply:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getData() {
        return this.data;
    }

    public final long getFromUserId() {
        return this.fromUserId;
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

    public Reply() {
        this(0L, 0L, 0, 0L, "");
    }

    public final void setFromUserId(long j) {
        this.fromUserId = j;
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

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.data = str;
    }

    public Reply(long j, long j2, int i, long j3, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.roomId = j;
        this.replySequenceId = j2;
        this.replyResult = i;
        this.fromUserId = j3;
        this.data = data;
    }
}
