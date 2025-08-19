package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes29.dex */
public final class TopMessageModel implements Serializable {

    @SerializedName("has_clicked")
    public boolean hasClicked;

    @SerializedName("top_msg_id")
    public long topMessageId;

    @SerializedName("top_time")
    public long topTime;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.topMessageId), Long.valueOf(this.topTime), Boolean.valueOf(this.hasClicked)};
    }

    public final TopMessageModel copy(long j, long j2, boolean z) {
        return new TopMessageModel(j, j2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopMessageModel) {
            return CheckNpe.checkEqual(((TopMessageModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TopMessageModel:%s,%s,%s", getObjects());
    }

    public final boolean getHasClicked() {
        return this.hasClicked;
    }

    public final long getTopMessageId() {
        return this.topMessageId;
    }

    public final long getTopTime() {
        return this.topTime;
    }

    public TopMessageModel() {
        this(0L, 0L, false);
    }

    public final void setHasClicked(boolean z) {
        this.hasClicked = z;
    }

    public final void setTopMessageId(long j) {
        this.topMessageId = j;
    }

    public final void setTopTime(long j) {
        this.topTime = j;
    }

    public TopMessageModel(long j, long j2, boolean z) {
        this.topMessageId = j;
        this.topTime = j2;
        this.hasClicked = z;
    }
}
