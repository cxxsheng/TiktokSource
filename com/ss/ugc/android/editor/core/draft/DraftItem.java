package com.ss.ugc.android.editor.core.draft;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DraftItem {
    public long createTime;
    public String draftData;
    public long draftSize;
    public long duration;
    public String icon;
    public long updateTime;
    public String uuid;

    private Object[] getObjects() {
        return new Object[]{this.draftData, Long.valueOf(this.duration), this.icon, Long.valueOf(this.createTime), Long.valueOf(this.updateTime), this.uuid, Long.valueOf(this.draftSize)};
    }

    public final DraftItem copy(String draftData, long j, String icon, long j2, long j3, String uuid, long j4) {
        Intrinsics.checkNotNullParameter(draftData, "draftData");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new DraftItem(draftData, j, icon, j2, j3, uuid, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DraftItem) {
            return CheckNpe.checkEqual(((DraftItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DraftItem:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final String getDraftData() {
        return this.draftData;
    }

    public final long getDraftSize() {
        return this.draftSize;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setDraftSize(long j) {
        this.draftSize = j;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setDraftData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.draftData = str;
    }

    public final void setIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.icon = str;
    }

    public final void setUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public DraftItem(String draftData, long j, String icon, long j2, long j3, String uuid, long j4) {
        Intrinsics.checkNotNullParameter(draftData, "draftData");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.draftData = draftData;
        this.duration = j;
        this.icon = icon;
        this.createTime = j2;
        this.updateTime = j3;
        this.uuid = uuid;
        this.draftSize = j4;
    }
}
