package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NoteForecast implements Serializable {

    @SerializedName("notice_offset")
    public final long noticeOffset;

    @SerializedName("num_notes")
    public final long numNotes;

    @SerializedName("num_users")
    public final long numUsers;

    @SerializedName("offset")
    public final long offset;

    @SerializedName("segment_offset")
    public final ServiceRange segmentOffset;

    public final NoteForecast copy(long j, long j2, long j3, long j4, ServiceRange serviceRange) {
        return new NoteForecast(j, j2, j3, j4, serviceRange);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteForecast)) {
            return false;
        }
        NoteForecast noteForecast = (NoteForecast) obj;
        return this.offset == noteForecast.offset && this.noticeOffset == noteForecast.noticeOffset && this.numNotes == noteForecast.numNotes && this.numUsers == noteForecast.numUsers && Intrinsics.areEqual(this.segmentOffset, noteForecast.segmentOffset);
    }

    public int hashCode() {
        long j = this.offset;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.noticeOffset;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.numNotes;
        long j4 = this.numUsers;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        ServiceRange serviceRange = this.segmentOffset;
        return i3 + (serviceRange == null ? 0 : serviceRange.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteForecast(offset=");
        sb.append(this.offset);
        sb.append(", noticeOffset=");
        sb.append(this.noticeOffset);
        sb.append(", numNotes=");
        sb.append(this.numNotes);
        sb.append(", numUsers=");
        sb.append(this.numUsers);
        sb.append(", segmentOffset=");
        sb.append(this.segmentOffset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getNoticeOffset() {
        return this.noticeOffset;
    }

    public final long getNumNotes() {
        return this.numNotes;
    }

    public final long getNumUsers() {
        return this.numUsers;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final ServiceRange getSegmentOffset() {
        return this.segmentOffset;
    }

    public NoteForecast() {
        this(0L, 0L, 0L, 0L, null);
    }

    public NoteForecast(long j, long j2, long j3, long j4, ServiceRange serviceRange) {
        this.offset = j;
        this.noticeOffset = j2;
        this.numNotes = j3;
        this.numUsers = j4;
        this.segmentOffset = serviceRange;
    }
}
