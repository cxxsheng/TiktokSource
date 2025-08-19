package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class C2CMeta {
    public static final Companion Companion = new Companion();

    @SerializedName("confirm_end_time")
    public final long confirmEndTime;

    @SerializedName("notice_float")
    public final boolean noticeFloat;

    @SerializedName("status")
    public final int status;

    @SerializedName("userId")
    public final long userId;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.status), Long.valueOf(this.userId), Long.valueOf(this.confirmEndTime), Boolean.valueOf(this.noticeFloat)};
    }

    public final C2CMeta copy(int i, long j, long j2, boolean z) {
        return new C2CMeta(i, j, j2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2CMeta) {
            return CheckNpe.checkEqual(((C2CMeta) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("C2CMeta:%s,%s,%s,%s", getObjects());
    }

    public final long getConfirmEndTime() {
        return this.confirmEndTime;
    }

    public final boolean getNoticeFloat() {
        return this.noticeFloat;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getUserId() {
        return this.userId;
    }

    public C2CMeta() {
        this(-1, -1L, 0L, false);
    }

    public C2CMeta(int i, long j, long j2, boolean z) {
        this.status = i;
        this.userId = j;
        this.confirmEndTime = j2;
        this.noticeFloat = z;
    }
}
