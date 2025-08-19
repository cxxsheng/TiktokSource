package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LessonListResponse implements Serializable {

    @SerializedName("anchor_id")
    public final String anchorId;

    @SerializedName("data")
    public final List<Cell> data;

    @SerializedName("next_cursor")
    public final Cursor nextCursor;

    @SerializedName("prev_cursor")
    public final Cursor prevCursor;

    @SerializedName("snapshot_id")
    public final String snapshotId;

    @SerializedName("total")
    public final Long total;

    public final LessonListResponse copy(List<Cell> list, String str, Cursor cursor, Cursor cursor2, String str2, Long l) {
        return new LessonListResponse(list, str, cursor, cursor2, str2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LessonListResponse)) {
            return false;
        }
        LessonListResponse lessonListResponse = (LessonListResponse) obj;
        return Intrinsics.areEqual(this.data, lessonListResponse.data) && Intrinsics.areEqual(this.snapshotId, lessonListResponse.snapshotId) && Intrinsics.areEqual(this.nextCursor, lessonListResponse.nextCursor) && Intrinsics.areEqual(this.prevCursor, lessonListResponse.prevCursor) && Intrinsics.areEqual(this.anchorId, lessonListResponse.anchorId) && Intrinsics.areEqual(this.total, lessonListResponse.total);
    }

    public int hashCode() {
        List<Cell> list = this.data;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.snapshotId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Cursor cursor = this.nextCursor;
        int iHashCode3 = (iHashCode2 + (cursor == null ? 0 : cursor.hashCode())) * 31;
        Cursor cursor2 = this.prevCursor;
        int iHashCode4 = (iHashCode3 + (cursor2 == null ? 0 : cursor2.hashCode())) * 31;
        String str2 = this.anchorId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.total;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LessonListResponse(data=");
        sb.append(this.data);
        sb.append(", snapshotId=");
        sb.append(this.snapshotId);
        sb.append(", nextCursor=");
        sb.append(this.nextCursor);
        sb.append(", prevCursor=");
        sb.append(this.prevCursor);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final List<Cell> getData() {
        return this.data;
    }

    public final Cursor getNextCursor() {
        return this.nextCursor;
    }

    public final Cursor getPrevCursor() {
        return this.prevCursor;
    }

    public final String getSnapshotId() {
        return this.snapshotId;
    }

    public final Long getTotal() {
        return this.total;
    }

    public LessonListResponse() {
        this(null, null, null, null, null, null);
    }

    public LessonListResponse(List<Cell> list, String str, Cursor cursor, Cursor cursor2, String str2, Long l) {
        this.data = list;
        this.snapshotId = str;
        this.nextCursor = cursor;
        this.prevCursor = cursor2;
        this.anchorId = str2;
        this.total = l;
    }
}
